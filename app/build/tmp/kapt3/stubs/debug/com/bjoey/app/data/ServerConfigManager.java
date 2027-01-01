package com.bjoey.app.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/bjoey/app/data/ServerConfigManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "getBaseUrl", "", "setBaseUrl", "", "url", "Companion", "app_debug"})
public final class ServerConfigManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.SharedPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS_NAME = "pos_server_config";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_BASE_URL = "base_url";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DEFAULT_BASE_URL = "https://example.trycloudflare.com";
    
    /**
     * Endpoint path appended to the configured domain for shift heartbeats.
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String SYNC_SHIFT_PATH = "/api/pos/sync-shift";
    
    /**
     * Endpoint path appended to the configured domain for active 3D floor plan sync.
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTIVE_FLOOR_PLAN_PATH = "/api/pos/floor-plan/active";
    @org.jetbrains.annotations.NotNull()
    public static final com.bjoey.app.data.ServerConfigManager.Companion Companion = null;
    
    public ServerConfigManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getBaseUrl() {
        return null;
    }
    
    public final void setBaseUrl(@org.jetbrains.annotations.NotNull()
    java.lang.String url) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/bjoey/app/data/ServerConfigManager$Companion;", "", "()V", "ACTIVE_FLOOR_PLAN_PATH", "", "DEFAULT_BASE_URL", "KEY_BASE_URL", "PREFS_NAME", "SYNC_SHIFT_PATH", "normalizeBaseUrl", "url", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * Normalizes user input into a bare domain: trims whitespace, adds a scheme when missing,
         * removes trailing slashes, and strips any pasted API path so it never duplicates.
         */
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String normalizeBaseUrl(@org.jetbrains.annotations.NotNull()
        java.lang.String url) {
            return null;
        }
    }
}