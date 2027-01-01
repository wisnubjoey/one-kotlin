package com.bjoey.app.data

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

data class CachedFloorPlan3D(
    val designId: Int,
    val version: Int,
    val name: String,
    val tableCount: Int,
    val syncedAt: Long,
    val html: String
)

data class CachedFloorTable3D(
    val id: Int,
    val tableNumber: Int,
    val code: String,
    val label: String,
    val zone: String,
    val shape: String,
    val seats: Int,
    val snapshotLabel: String
)

/**
 * Manages atomic local caching of the active 3D Floor Plan HTML scene in internal storage
 * and its metadata in SharedPreferences.
 */
class FloorPlan3DCacheManager(context: Context) {

    private val appContext: Context = context.applicationContext
    private val prefs: SharedPreferences =
        appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val cacheDir: File = File(appContext.filesDir, CACHE_DIR_NAME)
    private val targetFile: File = File(cacheDir, SCENE_FILE_NAME)
    private val tmpFile: File = File(cacheDir, TMP_SCENE_FILE_NAME)

    fun saveFloorPlan(
        designId: Int,
        version: Int,
        name: String,
        tableCount: Int,
        roomWidth: Double,
        roomDepth: Double,
        tablesJson: String,
        html: String,
        syncedAt: Long = System.currentTimeMillis()
    ): CachedFloorPlan3D {
        if (!cacheDir.exists() && !cacheDir.mkdirs()) {
            throw IOException("Gagal membuat direktori cache 3D floor plan")
        }

        FileOutputStream(tmpFile).use { fos ->
            fos.write(html.toByteArray(Charsets.UTF_8))
            fos.flush()
            fos.fd.sync()
        }

        val replaced = tmpFile.renameTo(targetFile) || run {
            if (targetFile.exists()) {
                targetFile.delete()
            }
            tmpFile.renameTo(targetFile)
        }

        if (!replaced) {
            tmpFile.delete()
            throw IOException("Gagal menyimpan file cache 3D HTML")
        }

        val resolvedName = name.trim().ifBlank { "Floor Design v$version" }
        val committed = prefs.edit()
            .putInt(KEY_DESIGN_ID, designId)
            .putInt(KEY_VERSION, version)
            .putString(KEY_NAME, resolvedName)
            .putInt(KEY_TABLE_COUNT, tableCount)
            .putLong(KEY_ROOM_WIDTH_BITS, java.lang.Double.doubleToRawLongBits(roomWidth))
            .putLong(KEY_ROOM_DEPTH_BITS, java.lang.Double.doubleToRawLongBits(roomDepth))
            .putLong(KEY_SYNCED_AT, syncedAt)
            .putString(KEY_TABLES_JSON, tablesJson)
            .commit()

        if (!committed) {
            throw IOException("Gagal menyimpan metadata cache 3D floor plan")
        }

        return CachedFloorPlan3D(
            designId = designId,
            version = version,
            name = resolvedName,
            tableCount = tableCount,
            syncedAt = syncedAt,
            html = html
        )
    }

    fun loadCachedFloorPlan(): CachedFloorPlan3D? {
        val designId = prefs.getInt(KEY_DESIGN_ID, -1)
        val version = prefs.getInt(KEY_VERSION, -1)
        val syncedAt = prefs.getLong(KEY_SYNCED_AT, 0L)
        if (designId <= 0 || version <= 0 || syncedAt <= 0L) {
            return null
        }

        if (!targetFile.exists() || !targetFile.isFile) {
            return null
        }

        val html = runCatching {
            targetFile.readText(Charsets.UTF_8)
        }.getOrNull()

        if (html.isNullOrBlank()) {
            return null
        }

        val name = prefs.getString(KEY_NAME, "").orEmpty().ifBlank { "Floor Design v$version" }
        val tableCount = prefs.getInt(KEY_TABLE_COUNT, 0)

        return CachedFloorPlan3D(
            designId = designId,
            version = version,
            name = name,
            tableCount = tableCount,
            syncedAt = syncedAt,
            html = html
        )
    }

    fun hasCachedFloorPlan(): Boolean {
        return prefs.getInt(KEY_DESIGN_ID, -1) > 0 &&
            prefs.getInt(KEY_VERSION, -1) > 0 &&
            prefs.getLong(KEY_SYNCED_AT, 0L) > 0L &&
            targetFile.exists() &&
            targetFile.length() > 0L
    }

    fun getCachedDesignId(): Int? {
        val designId = prefs.getInt(KEY_DESIGN_ID, -1)
        return if (designId > 0) designId else null
    }

    fun loadCachedTables(): List<CachedFloorTable3D> {
        val rawJson = prefs.getString(KEY_TABLES_JSON, null).orEmpty()
        val version = prefs.getInt(KEY_VERSION, 0)
        return parseTablesJson(rawJson, version)
    }

    fun clearCache() {
        if (targetFile.exists()) {
            targetFile.delete()
        }
        if (tmpFile.exists()) {
            tmpFile.delete()
        }
        prefs.edit().clear().commit()
    }

    companion object {
        private const val PREFS_NAME = "pos_floor_plan_3d_cache"
        private const val CACHE_DIR_NAME = "floor_plan_3d"
        private const val SCENE_FILE_NAME = "active_scene.html"
        private const val TMP_SCENE_FILE_NAME = "active_scene.html.tmp"

        private const val KEY_DESIGN_ID = "design_id"
        private const val KEY_VERSION = "version"
        private const val KEY_NAME = "name"
        private const val KEY_TABLE_COUNT = "table_count"
        private const val KEY_ROOM_WIDTH_BITS = "room_width_bits"
        private const val KEY_ROOM_DEPTH_BITS = "room_depth_bits"
        private const val KEY_SYNCED_AT = "synced_at"
        private const val KEY_TABLES_JSON = "tables_json"

        fun parseTablesJson(rawJson: String, fallbackVersion: Int = 0): List<CachedFloorTable3D> {
            if (rawJson.isBlank()) return emptyList()
            return runCatching {
                val array = JSONArray(rawJson)
                buildList {
                    for (index in 0 until array.length()) {
                        val obj = array.optJSONObject(index) ?: continue
                        val id = obj.optInt("id", 0)
                        val tableNumber = obj.optInt("tableNumber", 0)
                        if (id <= 0) continue
                        val code = obj.optString("code", "M-${tableNumber.toString().padStart(2, '0')}")
                            .ifBlank { "M-${tableNumber.toString().padStart(2, '0')}" }
                        val label = obj.optString("label", "Meja $tableNumber")
                            .ifBlank { "Meja $tableNumber" }
                        val zone = obj.optString("zone", "").ifBlank { "-" }
                        val shape = obj.optString("shape", "square").ifBlank { "square" }
                        val seats = obj.optInt("seats", 0).coerceAtLeast(0)
                        val snapshotLabel = obj.optString("snapshotLabel", "").trim().ifBlank {
                            if (fallbackVersion > 0) {
                                "Floor Design $fallbackVersion, Table $tableNumber"
                            } else {
                                "$code • $label"
                            }
                        }
                        add(
                            CachedFloorTable3D(
                                id = id,
                                tableNumber = tableNumber,
                                code = code,
                                label = label,
                                zone = zone,
                                shape = shape,
                                seats = seats,
                                snapshotLabel = snapshotLabel
                            )
                        )
                    }
                }.sortedBy { it.tableNumber }
            }.getOrDefault(emptyList())
        }
    }
}
