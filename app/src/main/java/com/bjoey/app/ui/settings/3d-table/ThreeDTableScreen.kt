package com.bjoey.app.ui.settings.threedtable

import android.annotation.SuppressLint
import android.os.Build
import android.util.Log
import android.view.View
import android.webkit.ConsoleMessage
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.bjoey.app.data.CachedFloorPlan3D
import com.bjoey.app.data.FloorPlan3DCacheManager
import com.bjoey.app.network.FloorPlanSyncManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private data class SyncBannerState(
    val isSuccess: Boolean,
    val message: String,
    val serverUrlInfo: String? = null
)

private fun formatSyncTime(epochMillis: Long): String {
    return SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(epochMillis))
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun ThreeDTableScreen(
    floorPlanSyncManager: FloorPlanSyncManager,
    floorPlanCacheManager: FloorPlan3DCacheManager,
    baseUrl: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBackClick)

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var isCacheLoaded by remember { mutableStateOf(false) }
    var cachedFloorPlan by remember { mutableStateOf<CachedFloorPlan3D?>(null) }
    var defaultAssetHtml by remember { mutableStateOf<String?>(null) }
    var isSyncing by remember { mutableStateOf(false) }
    var syncBanner by remember { mutableStateOf<SyncBannerState?>(null) }

    LaunchedEffect(Unit) {
        val (loadedCache, fallbackHtml) = withContext(Dispatchers.IO) {
            val cached = floorPlanCacheManager.loadCachedFloorPlan()
            val fallback = if (cached == null) {
                context.assets.open("3d-table/index.html")
                    .bufferedReader()
                    .use { it.readText() }
            } else {
                null
            }
            cached to fallback
        }
        cachedFloorPlan = loadedCache
        defaultAssetHtml = fallbackHtml
        isCacheLoaded = true
    }

    val webView = remember {
        WebView(context).apply {
            setBackgroundColor(android.graphics.Color.parseColor("#EFECE6"))
            overScrollMode = View.OVER_SCROLL_NEVER

            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                allowFileAccess = true
                cacheMode = WebSettings.LOAD_DEFAULT
                setSupportZoom(false)
                builtInZoomControls = false
                displayZoomControls = false
                mediaPlaybackRequiresUserGesture = false
                useWideViewPort = true
                loadWithOverviewMode = true
                mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                isForceDarkAllowed = false
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                settings.isAlgorithmicDarkeningAllowed = false
            }

            webViewClient = object : WebViewClient() {}
            webChromeClient = object : WebChromeClient() {
                override fun onConsoleMessage(consoleMessage: ConsoleMessage?): Boolean {
                    val msg = consoleMessage ?: return false
                    val formatted = "${msg.message()} (${msg.sourceId()}:${msg.lineNumber()})"
                    when (msg.messageLevel()) {
                        ConsoleMessage.MessageLevel.ERROR -> Log.e("ThreeDTableWebView", formatted)
                        ConsoleMessage.MessageLevel.WARNING -> Log.w("ThreeDTableWebView", formatted)
                        else -> Log.d("ThreeDTableWebView", formatted)
                    }
                    return true
                }
            }
        }
    }

    val activeHtml = cachedFloorPlan?.html ?: defaultAssetHtml
    val renderKey = cachedFloorPlan?.let { "${it.designId}_${it.syncedAt}" } ?: "default_asset"

    LaunchedEffect(isCacheLoaded, renderKey) {
        if (isCacheLoaded && !activeHtml.isNullOrBlank()) {
            // Origin HTTPS agar module script + importmap tidak diblokir CORS.
            webView.loadDataWithBaseURL(
                "https://appassets.androidplatform.net/",
                activeHtml,
                "text/html",
                "utf-8",
                null
            )
        }
    }

    DisposableEffect(webView) {
        onDispose {
            webView.stopLoading()
            webView.destroy()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(24.dp)
    ) {
        // Header Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButton(
                    onClick = onBackClick,
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
                    modifier = Modifier.height(44.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Kembali ke Settings",
                        tint = Color(0xFF111827),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Kembali",
                        color = Color(0xFF111827),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Column(modifier = Modifier.weight(1f, fill = false)) {
                    Text(
                        text = "3D Table",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF111827)
                    )
                    val subtitleText = when {
                        !isCacheLoaded -> "Memuat cache lokal..."
                        cachedFloorPlan != null -> {
                            val cached = cachedFloorPlan!!
                            "Floor Design v${cached.version} • ${cached.name} • ${cached.tableCount} Meja • Sync ${formatSyncTime(cached.syncedAt)}"
                        }
                        else -> "Default Lokal (Belum pernah sync)"
                    }
                    Text(
                        text = subtitleText,
                        fontSize = 12.sp,
                        color = Color(0xFF4B5563),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = {
                    if (isSyncing) return@Button
                    isSyncing = true
                    coroutineScope.launch {
                        try {
                            val result = floorPlanSyncManager.syncActiveFloorPlan()
                            if (result.isSuccess && result.cached != null) {
                                cachedFloorPlan = result.cached
                                syncBanner = SyncBannerState(
                                    isSuccess = true,
                                    message = result.summary
                                )
                            } else {
                                syncBanner = SyncBannerState(
                                    isSuccess = false,
                                    message = result.summary,
                                    serverUrlInfo = baseUrl
                                )
                            }
                        } finally {
                            isSyncing = false
                        }
                    }
                },
                enabled = !isSyncing,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1F2937),
                    disabledContainerColor = Color(0xFF9CA3AF)
                ),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
                modifier = Modifier.height(44.dp)
            ) {
                if (isSyncing) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        strokeWidth = 2.dp,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Menyinkronkan...",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                } else {
                    Icon(
                        imageVector = Icons.Outlined.Refresh,
                        contentDescription = "Sync 3D Table",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Sync 3D Table",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
            }
        }

        // Dismissible Status Feedback Banner
        val activeBanner = syncBanner
        if (activeBanner != null) {
            Spacer(modifier = Modifier.height(12.dp))
            val bannerBg = if (activeBanner.isSuccess) Color(0xFFDCFCE7) else Color(0xFFFEE2E2)
            val bannerBorder = if (activeBanner.isSuccess) Color(0xFF86EFAC) else Color(0xFFFCA5A5)
            val bannerText = if (activeBanner.isSuccess) Color(0xFF15803D) else Color(0xFFB91C1C)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(bannerBg)
                    .border(1.dp, bannerBorder, RoundedCornerShape(10.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = if (activeBanner.isSuccess) {
                            Icons.Outlined.CheckCircle
                        } else {
                            Icons.Outlined.ErrorOutline
                        },
                        contentDescription = null,
                        tint = bannerText,
                        modifier = Modifier.size(20.dp)
                    )
                    Column {
                        Text(
                            text = activeBanner.message,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = bannerText
                        )
                        if (!activeBanner.isSuccess && !activeBanner.serverUrlInfo.isNullOrBlank()) {
                            Text(
                                text = "Server URL: ${activeBanner.serverUrlInfo}",
                                fontSize = 11.sp,
                                color = bannerText.copy(alpha = 0.85f)
                            )
                        }
                    }
                }

                IconButton(
                    onClick = { syncBanner = null },
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = "Tutup notifikasi",
                        tint = bannerText,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Card 3D Viewport
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFFEFECE6))
                .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center
        ) {
            if (!isCacheLoaded) {
                CircularProgressIndicator(
                    color = Color(0xFF1F2937),
                    strokeWidth = 2.5.dp
                )
            } else {
                AndroidView(
                    factory = { webView },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
