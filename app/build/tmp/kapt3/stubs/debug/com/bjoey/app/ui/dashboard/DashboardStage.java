package com.bjoey.app.ui.dashboard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/bjoey/app/ui/dashboard/DashboardStage;", "", "MenuOrder", "TableGrid", "Lcom/bjoey/app/ui/dashboard/DashboardStage$MenuOrder;", "Lcom/bjoey/app/ui/dashboard/DashboardStage$TableGrid;", "app_debug"})
public abstract interface DashboardStage {
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000fJ\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010&\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001bJ\t\u0010\'\u001a\u00020\rH\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003Jp\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010-H\u00d6\u0003J\t\u0010.\u001a\u00020\u0006H\u00d6\u0001J\t\u0010/\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0011\u00a8\u00060"}, d2 = {"Lcom/bjoey/app/ui/dashboard/DashboardStage$MenuOrder;", "Lcom/bjoey/app/ui/dashboard/DashboardStage;", "tableId", "", "tableName", "guestCount", "", "existingOrderId", "existingOrderNumber", "originalGuestCount", "originalCreatedAt", "", "isTakeAway", "", "customerName", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;ZLjava/lang/String;)V", "getCustomerName", "()Ljava/lang/String;", "getExistingOrderId", "getExistingOrderNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGuestCount", "()I", "isExistingOrder", "()Z", "getOriginalCreatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOriginalGuestCount", "getTableId", "getTableName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;ZLjava/lang/String;)Lcom/bjoey/app/ui/dashboard/DashboardStage$MenuOrder;", "equals", "other", "", "hashCode", "toString", "app_debug"})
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
        private final boolean isTakeAway = false;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String customerName = null;
        
        public MenuOrder(@org.jetbrains.annotations.NotNull()
        java.lang.String tableId, @org.jetbrains.annotations.NotNull()
        java.lang.String tableName, int guestCount, @org.jetbrains.annotations.Nullable()
        java.lang.String existingOrderId, @org.jetbrains.annotations.Nullable()
        java.lang.Integer existingOrderNumber, @org.jetbrains.annotations.Nullable()
        java.lang.Integer originalGuestCount, @org.jetbrains.annotations.Nullable()
        java.lang.Long originalCreatedAt, boolean isTakeAway, @org.jetbrains.annotations.NotNull()
        java.lang.String customerName) {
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
        
        public final boolean isTakeAway() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCustomerName() {
            return null;
        }
        
        public final boolean isExistingOrder() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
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
        
        public final boolean component8() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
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
        java.lang.Long originalCreatedAt, boolean isTakeAway, @org.jetbrains.annotations.NotNull()
        java.lang.String customerName) {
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