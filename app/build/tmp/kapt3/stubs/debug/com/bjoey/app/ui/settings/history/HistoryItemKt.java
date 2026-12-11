package com.bjoey.app.ui.settings.history;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006\u001a\u000e\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001\u001a\n\u0010\f\u001a\u00020\r*\u00020\u000e\u00a8\u0006\u000f"}, d2 = {"formatHistoryOrderNumber", "", "orderNumber", "", "formatHistoryTimestamp", "epochMillis", "", "isToday", "", "nowMillis", "orderStatusLabel", "status", "toHistoryEntry", "Lcom/bjoey/app/ui/settings/history/OrderHistoryEntry;", "Lcom/bjoey/app/data/local/entity/DiningOrderWithItems;", "app_debug"})
public final class HistoryItemKt {
    
    @org.jetbrains.annotations.NotNull()
    public static final com.bjoey.app.ui.settings.history.OrderHistoryEntry toHistoryEntry(@org.jetbrains.annotations.NotNull()
    com.bjoey.app.data.local.entity.DiningOrderWithItems $this$toHistoryEntry) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String formatHistoryOrderNumber(int orderNumber) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String formatHistoryTimestamp(long epochMillis) {
        return null;
    }
    
    /**
     * True when [epochMillis] falls on the same local calendar day as [nowMillis].
     */
    public static final boolean isToday(long epochMillis, long nowMillis) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String orderStatusLabel(@org.jetbrains.annotations.NotNull()
    java.lang.String status) {
        return null;
    }
}