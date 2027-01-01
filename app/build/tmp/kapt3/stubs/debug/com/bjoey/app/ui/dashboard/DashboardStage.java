package com.bjoey.app.ui.dashboard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/bjoey/app/ui/dashboard/DashboardStage;", "", "MenuOrder", "TableGrid", "Lcom/bjoey/app/ui/dashboard/DashboardStage$MenuOrder;", "Lcom/bjoey/app/ui/dashboard/DashboardStage$TableGrid;", "app_debug"})
public abstract interface DashboardStage {
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u00a1\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0015J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u000fH\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u0010\u00100\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u000b\u00101\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\t\u00103\u001a\u00020\u0003H\u00c6\u0003J\t\u00104\u001a\u00020\u0006H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u0010\u00107\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u0010\u00108\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010%J\u000b\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00b8\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u000f2\b\u0010>\u001a\u0004\u0018\u00010?H\u00d6\u0003J\t\u0010@\u001a\u00020\u0006H\u00d6\u0001J\t\u0010A\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u001aR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010#R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\'\u0010\u001aR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b(\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0017\u00a8\u0006B"}, d2 = {"Lcom/bjoey/app/ui/dashboard/DashboardStage$MenuOrder;", "Lcom/bjoey/app/ui/dashboard/DashboardStage;", "tableId", "", "tableName", "guestCount", "", "existingOrderId", "existingOrderNumber", "originalGuestCount", "originalCreatedAt", "", "existingShiftSessionId", "existingShiftName", "isTakeAway", "", "customerName", "floorDesignId", "floorTableId", "tableLabelSnapshot", "originalFloorTableId", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getCustomerName", "()Ljava/lang/String;", "getExistingOrderId", "getExistingOrderNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getExistingShiftName", "getExistingShiftSessionId", "getFloorDesignId", "getFloorTableId", "getGuestCount", "()I", "isExistingOrder", "()Z", "getOriginalCreatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOriginalFloorTableId", "getOriginalGuestCount", "getTableId", "getTableLabelSnapshot", "getTableName", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lcom/bjoey/app/ui/dashboard/DashboardStage$MenuOrder;", "equals", "other", "", "hashCode", "toString", "app_debug"})
    public static final class MenuOrder implements com.bjoey.app.ui.dashboard.DashboardStage {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String tableId = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String tableName = null;
        private final int guestCount = 0;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String existingOrderId = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer existingOrderNumber = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer originalGuestCount = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Long originalCreatedAt = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String existingShiftSessionId = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String existingShiftName = null;
        private final boolean isTakeAway = false;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String customerName = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer floorDesignId = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer floorTableId = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String tableLabelSnapshot = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer originalFloorTableId = null;
        
        public MenuOrder(@org.jetbrains.annotations.NotNull()
        java.lang.String tableId, @org.jetbrains.annotations.NotNull()
        java.lang.String tableName, int guestCount, @org.jetbrains.annotations.Nullable()
        java.lang.String existingOrderId, @org.jetbrains.annotations.Nullable()
        java.lang.Integer existingOrderNumber, @org.jetbrains.annotations.Nullable()
        java.lang.Integer originalGuestCount, @org.jetbrains.annotations.Nullable()
        java.lang.Long originalCreatedAt, @org.jetbrains.annotations.Nullable()
        java.lang.String existingShiftSessionId, @org.jetbrains.annotations.Nullable()
        java.lang.String existingShiftName, boolean isTakeAway, @org.jetbrains.annotations.NotNull()
        java.lang.String customerName, @org.jetbrains.annotations.Nullable()
        java.lang.Integer floorDesignId, @org.jetbrains.annotations.Nullable()
        java.lang.Integer floorTableId, @org.jetbrains.annotations.Nullable()
        java.lang.String tableLabelSnapshot, @org.jetbrains.annotations.Nullable()
        java.lang.Integer originalFloorTableId) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTableId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTableName() {
            return null;
        }
        
        public final int getGuestCount() {
            return 0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getExistingOrderId() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getExistingOrderNumber() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getOriginalGuestCount() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long getOriginalCreatedAt() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getExistingShiftSessionId() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getExistingShiftName() {
            return null;
        }
        
        public final boolean isTakeAway() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCustomerName() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getFloorDesignId() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getFloorTableId() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getTableLabelSnapshot() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getOriginalFloorTableId() {
            return null;
        }
        
        public final boolean isExistingOrder() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        public final boolean component10() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component11() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component12() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component13() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component14() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component15() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final int component3() {
            return 0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component6() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Long component7() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component8() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.bjoey.app.ui.dashboard.DashboardStage.MenuOrder copy(@org.jetbrains.annotations.NotNull()
        java.lang.String tableId, @org.jetbrains.annotations.NotNull()
        java.lang.String tableName, int guestCount, @org.jetbrains.annotations.Nullable()
        java.lang.String existingOrderId, @org.jetbrains.annotations.Nullable()
        java.lang.Integer existingOrderNumber, @org.jetbrains.annotations.Nullable()
        java.lang.Integer originalGuestCount, @org.jetbrains.annotations.Nullable()
        java.lang.Long originalCreatedAt, @org.jetbrains.annotations.Nullable()
        java.lang.String existingShiftSessionId, @org.jetbrains.annotations.Nullable()
        java.lang.String existingShiftName, boolean isTakeAway, @org.jetbrains.annotations.NotNull()
        java.lang.String customerName, @org.jetbrains.annotations.Nullable()
        java.lang.Integer floorDesignId, @org.jetbrains.annotations.Nullable()
        java.lang.Integer floorTableId, @org.jetbrains.annotations.Nullable()
        java.lang.String tableLabelSnapshot, @org.jetbrains.annotations.Nullable()
        java.lang.Integer originalFloorTableId) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/bjoey/app/ui/dashboard/DashboardStage$TableGrid;", "Lcom/bjoey/app/ui/dashboard/DashboardStage;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class TableGrid implements com.bjoey.app.ui.dashboard.DashboardStage {
        @org.jetbrains.annotations.NotNull()
        public static final com.bjoey.app.ui.dashboard.DashboardStage.TableGrid INSTANCE = null;
        
        private TableGrid() {
            super();
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}