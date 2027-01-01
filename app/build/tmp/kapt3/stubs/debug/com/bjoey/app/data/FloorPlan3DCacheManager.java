package com.bjoey.app.data;

/**
 * Manages atomic local caching of the active 3D Floor Plan HTML scene in internal storage
 * and its metadata in SharedPreferences.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\f\u001a\u00020\rJ\r\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016JP\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001c2\b\b\u0002\u0010#\u001a\u00020$R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/bjoey/app/data/FloorPlan3DCacheManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "appContext", "cacheDir", "Ljava/io/File;", "prefs", "Landroid/content/SharedPreferences;", "targetFile", "tmpFile", "clearCache", "", "getCachedDesignId", "", "()Ljava/lang/Integer;", "hasCachedFloorPlan", "", "loadCachedFloorPlan", "Lcom/bjoey/app/data/CachedFloorPlan3D;", "loadCachedTables", "", "Lcom/bjoey/app/data/CachedFloorTable3D;", "saveFloorPlan", "designId", "version", "name", "", "tableCount", "roomWidth", "", "roomDepth", "tablesJson", "html", "syncedAt", "", "Companion", "app_debug"})
public final class FloorPlan3DCacheManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context appContext = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.SharedPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final java.io.File cacheDir = null;
    @org.jetbrains.annotations.NotNull()
    private final java.io.File targetFile = null;
    @org.jetbrains.annotations.NotNull()
    private final java.io.File tmpFile = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS_NAME = "pos_floor_plan_3d_cache";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CACHE_DIR_NAME = "floor_plan_3d";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String SCENE_FILE_NAME = "active_scene.html";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TMP_SCENE_FILE_NAME = "active_scene.html.tmp";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_DESIGN_ID = "design_id";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_VERSION = "version";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_NAME = "name";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_TABLE_COUNT = "table_count";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ROOM_WIDTH_BITS = "room_width_bits";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ROOM_DEPTH_BITS = "room_depth_bits";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SYNCED_AT = "synced_at";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_TABLES_JSON = "tables_json";
    @org.jetbrains.annotations.NotNull()
    public static final com.bjoey.app.data.FloorPlan3DCacheManager.Companion Companion = null;
    
    public FloorPlan3DCacheManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.bjoey.app.data.CachedFloorPlan3D saveFloorPlan(int designId, int version, @org.jetbrains.annotations.NotNull()
    java.lang.String name, int tableCount, double roomWidth, double roomDepth, @org.jetbrains.annotations.NotNull()
    java.lang.String tablesJson, @org.jetbrains.annotations.NotNull()
    java.lang.String html, long syncedAt) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bjoey.app.data.CachedFloorPlan3D loadCachedFloorPlan() {
        return null;
    }
    
    public final boolean hasCachedFloorPlan() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getCachedDesignId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.bjoey.app.data.CachedFloorTable3D> loadCachedTables() {
        return null;
    }
    
    public final void clearCache() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/bjoey/app/data/FloorPlan3DCacheManager$Companion;", "", "()V", "CACHE_DIR_NAME", "", "KEY_DESIGN_ID", "KEY_NAME", "KEY_ROOM_DEPTH_BITS", "KEY_ROOM_WIDTH_BITS", "KEY_SYNCED_AT", "KEY_TABLES_JSON", "KEY_TABLE_COUNT", "KEY_VERSION", "PREFS_NAME", "SCENE_FILE_NAME", "TMP_SCENE_FILE_NAME", "parseTablesJson", "", "Lcom/bjoey/app/data/CachedFloorTable3D;", "rawJson", "fallbackVersion", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.bjoey.app.data.CachedFloorTable3D> parseTablesJson(@org.jetbrains.annotations.NotNull()
        java.lang.String rawJson, int fallbackVersion) {
            return null;
        }
    }
}