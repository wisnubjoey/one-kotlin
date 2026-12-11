package com.bjoey.app.ui.settings.history;

/**
 * Room-backed ViewModel managing POS order history, summary stats, and live filtering.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001#B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001d\u001a\u00020\u0007J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\tJ\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000e\u00a8\u0006$"}, d2 = {"Lcom/bjoey/app/ui/settings/history/HistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "orderDao", "Lcom/bjoey/app/data/local/dao/OrderDao;", "(Lcom/bjoey/app/data/local/dao/OrderDao;)V", "_searchQuery", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_selectedFilter", "Lcom/bjoey/app/ui/settings/history/HistoryFilter;", "filterCounts", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/bjoey/app/ui/settings/history/HistoryFilterCounts;", "getFilterCounts", "()Lkotlinx/coroutines/flow/StateFlow;", "filteredOrders", "", "Lcom/bjoey/app/ui/settings/history/OrderHistoryEntry;", "getFilteredOrders", "orders", "getOrders", "searchQuery", "getSearchQuery", "selectedFilter", "getSelectedFilter", "summary", "Lcom/bjoey/app/ui/settings/history/HistorySummary;", "getSummary", "getOrderById", "id", "onFilterSelected", "", "filter", "onSearchQueryChange", "query", "Factory", "app_debug"})
public final class HistoryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.settings.history.OrderHistoryEntry>> orders = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _searchQuery = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> searchQuery = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.bjoey.app.ui.settings.history.HistoryFilter> _selectedFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.settings.history.HistoryFilter> selectedFilter = null;
    
    /**
     * Summary follows the active date scope: "Hari Ini" only counts today's orders,
     * every other filter counts all dates.
     */
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.settings.history.HistorySummary> summary = null;
    
    /**
     * Stable per-filter counts from the full order list, so each chip badge
     * always matches what tapping that chip will show.
     */
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.settings.history.HistoryFilterCounts> filterCounts = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.settings.history.OrderHistoryEntry>> filteredOrders = null;
    
    public HistoryViewModel(@org.jetbrains.annotations.NotNull()
    com.bjoey.app.data.local.dao.OrderDao orderDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.settings.history.OrderHistoryEntry>> getOrders() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getSearchQuery() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.settings.history.HistoryFilter> getSelectedFilter() {
        return null;
    }
    
    /**
     * Summary follows the active date scope: "Hari Ini" only counts today's orders,
     * every other filter counts all dates.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.settings.history.HistorySummary> getSummary() {
        return null;
    }
    
    /**
     * Stable per-filter counts from the full order list, so each chip badge
     * always matches what tapping that chip will show.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.settings.history.HistoryFilterCounts> getFilterCounts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.settings.history.OrderHistoryEntry>> getFilteredOrders() {
        return null;
    }
    
    public final void onSearchQueryChange(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
    
    public final void onFilterSelected(@org.jetbrains.annotations.NotNull()
    com.bjoey.app.ui.settings.history.HistoryFilter filter) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bjoey.app.ui.settings.history.OrderHistoryEntry getOrderById(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J%\u0010\u0005\u001a\u0002H\u0006\"\b\b\u0000\u0010\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\tH\u0016\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/bjoey/app/ui/settings/history/HistoryViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "orderDao", "Lcom/bjoey/app/data/local/dao/OrderDao;", "(Lcom/bjoey/app/data/local/dao/OrderDao;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "app_debug"})
    public static final class Factory implements androidx.lifecycle.ViewModelProvider.Factory {
        @org.jetbrains.annotations.NotNull()
        private final com.bjoey.app.data.local.dao.OrderDao orderDao = null;
        
        public Factory(@org.jetbrains.annotations.NotNull()
        com.bjoey.app.data.local.dao.OrderDao orderDao) {
            super();
        }
        
        @java.lang.Override()
        @kotlin.Suppress(names = {"UNCHECKED_CAST"})
        @org.jetbrains.annotations.NotNull()
        public <T extends androidx.lifecycle.ViewModel>T create(@org.jetbrains.annotations.NotNull()
        java.lang.Class<T> modelClass) {
            return null;
        }
    }
}