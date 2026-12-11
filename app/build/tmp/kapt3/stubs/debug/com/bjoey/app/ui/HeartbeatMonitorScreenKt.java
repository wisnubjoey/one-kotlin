package com.bjoey.app.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u00a7\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0007\u00a2\u0006\u0002\u0010\u001c\u001a2\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\n2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0016H\u0007\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006!"}, d2 = {"ServerDialogAccent", "Landroidx/compose/ui/graphics/Color;", "J", "ServerDialogTextPrimary", "ServerDialogTextSecondary", "HeartbeatMonitorScreen", "", "session", "Lcom/bjoey/app/data/local/entity/StartedShiftSession;", "baseUrl", "", "isOnline", "", "lastSyncTime", "countdown", "", "isPaused", "isSyncing", "logHistory", "", "Lcom/bjoey/app/ui/SyncLogItem;", "onTogglePause", "Lkotlin/Function1;", "onManualSync", "Lkotlin/Function0;", "onSaveBaseUrl", "onBackClick", "onLockClick", "(Lcom/bjoey/app/data/local/entity/StartedShiftSession;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;IZZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "ServerUrlSettingsDialog", "currentUrl", "onDismiss", "onSave", "app_debug"})
public final class HeartbeatMonitorScreenKt {
    private static final long ServerDialogAccent = 0L;
    private static final long ServerDialogTextPrimary = 0L;
    private static final long ServerDialogTextSecondary = 0L;
    
    /**
     * Shared server URL editor used by the login, home, and heartbeat screens.
     * Users only need to enter a domain; the sync path is appended automatically.
     */
    @androidx.compose.runtime.Composable()
    public static final void ServerUrlSettingsDialog(@org.jetbrains.annotations.NotNull()
    java.lang.String currentUrl, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSave) {
    }
    
    /**
     * Dedicated screen for monitoring server heartbeat connection, manual sync,
     * pause simulation (PAUSED by default), and live sync log console.
     */
    @androidx.compose.runtime.Composable()
    public static final void HeartbeatMonitorScreen(@org.jetbrains.annotations.NotNull()
    com.bjoey.app.data.local.entity.StartedShiftSession session, @org.jetbrains.annotations.NotNull()
    java.lang.String baseUrl, @org.jetbrains.annotations.Nullable()
    java.lang.Boolean isOnline, @org.jetbrains.annotations.NotNull()
    java.lang.String lastSyncTime, int countdown, boolean isPaused, boolean isSyncing, @org.jetbrains.annotations.NotNull()
    java.util.List<com.bjoey.app.ui.SyncLogItem> logHistory, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onTogglePause, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onManualSync, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSaveBaseUrl, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBackClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLockClick) {
    }
}