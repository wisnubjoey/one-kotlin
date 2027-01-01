package com.bjoey.app.network

import android.util.Log
import com.bjoey.app.data.CachedFloorPlan3D
import com.bjoey.app.data.FloorPlan3DCacheManager
import com.bjoey.app.data.ServerConfigManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class FloorPlanSyncResult(
    val isSuccess: Boolean,
    val summary: String,
    val detail: String,
    val cached: CachedFloorPlan3D? = null,
    val statusCode: Int? = null
)

/**
 * Fetches and validates the active 3D Floor Plan HTML scene from Next.js,
 * preserving any existing local cache whenever validation or network calls fail.
 */
class FloorPlanSyncManager(
    private val serverConfigManager: ServerConfigManager,
    private val cacheManager: FloorPlan3DCacheManager
) {
    private val httpClient: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()

    suspend fun syncActiveFloorPlan(): FloorPlanSyncResult = withContext(Dispatchers.IO) {
        val baseUrl = serverConfigManager.getBaseUrl().trimEnd('/')
        val endpoint = "$baseUrl${ServerConfigManager.ACTIVE_FLOOR_PLAN_PATH}"

        val request = Request.Builder()
            .url(endpoint)
            .addHeader("x-api-key", API_KEY)
            .addHeader("Accept", "application/json")
            .get()
            .build()

        try {
            httpClient.newCall(request).execute().use { response ->
                val responseBody = response.body?.string().orEmpty().trim()

                if (!response.isSuccessful) {
                    val serverMessage = extractMessage(responseBody)
                    val summary = serverMessage ?: "Gagal sync: HTTP ${response.code} ${response.message}"
                    val detail = "HTTP ${response.code} dari $endpoint"
                    Log.e(TAG, "$summary ($detail)")
                    return@withContext FloorPlanSyncResult(
                        isSuccess = false,
                        summary = summary,
                        detail = detail,
                        statusCode = response.code
                    )
                }

                val json = JSONObject(responseBody)
                if (!json.optBoolean("success", false)) {
                    val serverMessage = if (json.isNull("message")) null else json.optString("message", "").trim().ifBlank { null }
                    val summary = serverMessage ?: "Server menolak permintaan sync floor plan."
                    Log.e(TAG, "$summary (Endpoint: $endpoint)")
                    return@withContext FloorPlanSyncResult(
                        isSuccess = false,
                        summary = summary,
                        detail = "Endpoint: $endpoint",
                        statusCode = response.code
                    )
                }

                val active = json.optBoolean("active", false)
                val design = json.optJSONObject("design")
                if (!active || design == null) {
                    val summary = "Belum ada Floor Plan aktif di server. Aktifkan dulu di dashboard Next.js."
                    Log.w(TAG, "$summary (Endpoint: $endpoint)")
                    return@withContext FloorPlanSyncResult(
                        isSuccess = false,
                        summary = summary,
                        detail = "Endpoint: $endpoint",
                        statusCode = response.code
                    )
                }

                val designId = design.optInt("id", 0)
                val version = design.optInt("version", 0)
                val rawName = if (design.isNull("name")) "" else design.optString("name", "").trim()
                val resolvedName = rawName.ifBlank { "Floor Design v$version" }
                val roomWidth = design.optDouble("roomWidth", 0.0).takeIf { !it.isNaN() } ?: 0.0
                val roomDepth = design.optDouble("roomDepth", 0.0).takeIf { !it.isNaN() } ?: 0.0
                val sceneHtml = if (design.isNull("sceneHtml")) "" else design.optString("sceneHtml", "")

                if (!isValidSceneHtml(sceneHtml)) {
                    val summary = "Floor Plan aktif (v$version) belum memiliki scene 3D HTML. Gunakan Floor Plan 2 di web."
                    Log.w(TAG, "$summary (Endpoint: $endpoint)")
                    return@withContext FloorPlanSyncResult(
                        isSuccess = false,
                        summary = summary,
                        detail = "Endpoint: $endpoint",
                        statusCode = response.code
                    )
                }

                if (designId <= 0 || version <= 0) {
                    val summary = "Metadata Floor Plan aktif dari server tidak valid."
                    Log.e(TAG, "$summary (designId=$designId, version=$version, Endpoint: $endpoint)")
                    return@withContext FloorPlanSyncResult(
                        isSuccess = false,
                        summary = summary,
                        detail = "Endpoint: $endpoint",
                        statusCode = response.code
                    )
                }

                val tablesArray = json.optJSONArray("tables")
                val tableCount = tablesArray?.length() ?: 0
                val tablesJson = tablesArray?.toString() ?: "[]"

                val saved = cacheManager.saveFloorPlan(
                    designId = designId,
                    version = version,
                    name = resolvedName,
                    tableCount = tableCount,
                    roomWidth = roomWidth,
                    roomDepth = roomDepth,
                    tablesJson = tablesJson,
                    html = sceneHtml
                )

                val summary = "Sync berhasil: Floor Design v${saved.version} • ${saved.name} (${saved.tableCount} meja)"
                val detail = "HTTP ${response.code} • $endpoint"
                Log.d(TAG, "$summary ($detail)")

                FloorPlanSyncResult(
                    isSuccess = true,
                    summary = summary,
                    detail = detail,
                    cached = saved,
                    statusCode = response.code
                )
            }
        } catch (e: Exception) {
            val detailMessage = e.message.orEmpty().ifBlank { "Periksa koneksi atau URL server" }
            val summary = "Gagal terhubung ke server (${e::class.java.simpleName})"
            val detail = "$detailMessage • $endpoint"
            Log.e(TAG, "$summary: $detail", e)
            FloorPlanSyncResult(
                isSuccess = false,
                summary = summary,
                detail = detail,
                statusCode = null
            )
        }
    }

    private fun extractMessage(body: String): String? {
        if (body.isBlank()) return null
        return runCatching {
            val json = JSONObject(body)
            if (json.isNull("message")) null else json.optString("message", "").trim().ifBlank { null }
        }.getOrNull()
    }

    companion object {
        private const val TAG = "FloorPlanSyncManager"
        private const val API_KEY = "pos-secret-123"

        fun isValidSceneHtml(html: String): Boolean {
            if (html.isBlank()) return false
            val hasHtmlRoot = html.contains("<html", ignoreCase = true) ||
                html.contains("<!doctype html", ignoreCase = true)
            val hasScript = html.contains("<script", ignoreCase = true)
            return hasHtmlRoot && hasScript
        }
    }
}
