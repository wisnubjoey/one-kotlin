package com.bjoey.app.ui.dashboard;

/**
 * Room-backed ViewModel coordinating the Dine-In Open Bill POS workflow:
 * Table Selection -> Guest Count Input -> Menu Ordering -> Open Bill (Orange Table) -> Update / Payment / Cancel.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b(\u0018\u00002\u00020\u0001:\u0002\u0099\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\u0002\u0010\rJ\u000e\u0010^\u001a\u00020\f2\u0006\u0010_\u001a\u000203J\u0016\u0010`\u001a\u00020\f2\u0006\u0010a\u001a\u00020\u00132\u0006\u0010b\u001a\u00020=J\u0016\u0010c\u001a\u00020\f2\u0006\u0010d\u001a\u00020=2\u0006\u0010e\u001a\u00020fJ\u0006\u0010g\u001a\u00020\fJ\u0006\u0010h\u001a\u00020\fJ\u0006\u0010i\u001a\u00020\fJ\u0006\u0010j\u001a\u00020\fJ\u000e\u0010k\u001a\u00020\f2\u0006\u0010l\u001a\u00020=J-\u0010m\u001a\u00020\f2\u0006\u0010n\u001a\u00020\u00132\u0006\u0010o\u001a\u00020\u00132\u0006\u0010p\u001a\u00020\u00132\b\u0010q\u001a\u0004\u0018\u00010r\u00a2\u0006\u0002\u0010sJ\u000e\u0010t\u001a\u00020\f2\u0006\u0010u\u001a\u00020\u0013J\u0006\u0010v\u001a\u00020\fJ\u0006\u0010w\u001a\u00020\fJ\u0006\u0010x\u001a\u00020\fJ\u0006\u0010y\u001a\u00020\fJ\u0006\u0010z\u001a\u00020\fJ\u0006\u0010{\u001a\u00020\fJ\u0006\u0010|\u001a\u00020\fJ\u0006\u0010}\u001a\u00020\fJ\u0019\u0010~\u001a\u00020\f2\u0006\u0010\u007f\u001a\u00020\u00192\u0007\u0010\u0080\u0001\u001a\u00020\u001dH\u0002J\u0007\u0010\u0081\u0001\u001a\u00020\u0016J\u0012\u0010\u0082\u0001\u001a\u00020\f2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0084\u0001\u001a\u00020\f2\u0007\u0010\u0085\u0001\u001a\u00020\u0013J\u0010\u0010\u0086\u0001\u001a\u00020\f2\u0007\u0010\u0087\u0001\u001a\u00020\u0013J\u000f\u0010\u0088\u0001\u001a\u00020\f2\u0006\u0010\u007f\u001a\u00020\u0019J\u0010\u0010\u0089\u0001\u001a\u00020\f2\u0007\u0010\u008a\u0001\u001a\u00020&J\u0010\u0010\u008b\u0001\u001a\u00020\f2\u0007\u0010\u0085\u0001\u001a\u00020\u0013J\u0010\u0010\u008c\u0001\u001a\u00020\f2\u0007\u0010\u008d\u0001\u001a\u00020\u0013J\u0007\u0010\u008e\u0001\u001a\u00020\fJ\u0007\u0010\u008f\u0001\u001a\u00020\fJ\u0007\u0010\u0090\u0001\u001a\u00020\fJ\u0007\u0010\u0091\u0001\u001a\u00020\fJ\u0010\u0010\u0092\u0001\u001a\u00020\f2\u0007\u0010\u0093\u0001\u001a\u00020\u001dJ\u0007\u0010\u0094\u0001\u001a\u00020\fJ\t\u0010\u0095\u0001\u001a\u00020\fH\u0002J\u0007\u0010\u0096\u0001\u001a\u00020\fJ\u0017\u0010\u0097\u0001\u001a\u00020\f2\u0006\u0010n\u001a\u00020\u00132\u0006\u0010o\u001a\u00020\u0013J\u000f\u0010\u0098\u0001\u001a\u00020\f2\u0006\u0010l\u001a\u00020=R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0)\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0019\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100)\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010-R#\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120)\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u001d\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030*0)\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u001d\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190*0)\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010-R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00160)\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030*0)\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00130)\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010-R#\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u001d0\u00120)\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010-R\u001d\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190*0)\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010-R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020=0\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0019\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190)\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010-R\u001d\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0*0)\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010-R\u0019\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130)\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010-R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00130)\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u0010-R\u0019\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0)\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010-R\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00160)\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010-R\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00160)\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u0010-R\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00160)\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010-R\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00160)\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010-R\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00160)\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u0010-R\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020$0)\u00a2\u0006\b\n\u0000\u001a\u0004\bW\u0010-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020&0)\u00a2\u0006\b\n\u0000\u001a\u0004\bY\u0010-R\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00130)\u00a2\u0006\b\n\u0000\u001a\u0004\b[\u0010-R\u001d\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190*0)\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u0010-\u00a8\u0006\u009a\u0001"}, d2 = {"Lcom/bjoey/app/ui/dashboard/DashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "tableDao", "Lcom/bjoey/app/data/local/dao/TableDao;", "menuDao", "Lcom/bjoey/app/data/local/dao/MenuDao;", "orderDao", "Lcom/bjoey/app/data/local/dao/OrderDao;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "onOrderSyncNeeded", "Lkotlin/Function0;", "", "(Lcom/bjoey/app/data/local/dao/TableDao;Lcom/bjoey/app/data/local/dao/MenuDao;Lcom/bjoey/app/data/local/dao/OrderDao;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/jvm/functions/Function0;)V", "_completedReceipt", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/bjoey/app/ui/dashboard/CompletedReceiptUi;", "_draftCart", "", "", "Lcom/bjoey/app/ui/dashboard/DraftCartItem;", "_isProcessingOrder", "", "_menuSearchQuery", "_pendingGuestCountTable", "Lcom/bjoey/app/ui/dashboard/TableSlotUi;", "_selectedCategoryId", "_selectedPaymentMethod", "_selectedVerificationOrder", "Lcom/bjoey/app/data/local/entity/DiningOrderWithItems;", "_showCancelOrderDialog", "_showDiscardDraftDialog", "_showEditGuestCountDialog", "_showFloorSeatPickerDialog", "_showPaymentDialog", "_stage", "Lcom/bjoey/app/ui/dashboard/DashboardStage;", "_tableFilter", "Lcom/bjoey/app/ui/dashboard/TableFilter;", "_tableSearchQuery", "categories", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/bjoey/app/ui/settings/menu/MenuCategory;", "getCategories", "()Lkotlinx/coroutines/flow/StateFlow;", "completedReceipt", "getCompletedReceipt", "draftCart", "getDraftCart", "filteredMenuItems", "Lcom/bjoey/app/ui/settings/menu/MenuItem;", "getFilteredMenuItems", "filteredTableSlots", "getFilteredTableSlots", "isProcessingOrder", "menuItems", "getMenuItems", "menuSearchQuery", "getMenuSearchQuery", "occupiedFloorTableByTableId", "", "getOccupiedFloorTableByTableId", "occupiedTableSlots", "getOccupiedTableSlots", "originalItemsSnapshot", "pendingGuestCountTable", "getPendingGuestCountTable", "pendingVerificationOrders", "getPendingVerificationOrders", "selectedCategoryId", "getSelectedCategoryId", "selectedPaymentMethod", "getSelectedPaymentMethod", "selectedVerificationOrder", "getSelectedVerificationOrder", "showCancelOrderDialog", "getShowCancelOrderDialog", "showDiscardDraftDialog", "getShowDiscardDraftDialog", "showEditGuestCountDialog", "getShowEditGuestCountDialog", "showFloorSeatPickerDialog", "getShowFloorSeatPickerDialog", "showPaymentDialog", "getShowPaymentDialog", "stage", "getStage", "tableFilter", "getTableFilter", "tableSearchQuery", "getTableSearchQuery", "tableSlots", "getTableSlots", "addMenuItemToCart", "item", "adjustCartItemQuantity", "menuItemId", "delta", "assignFloorSeat", "designId", "table", "Lcom/bjoey/app/data/CachedFloorTable3D;", "clearDraftCart", "clearFloorSeat", "confirmCancelOpenOrder", "confirmDiscardAndBackToTables", "confirmGuestCountAndEnterMenu", "guestCount", "confirmPayment", "shiftSessionId", "shiftName", "paymentMethod", "cashReceived", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "confirmVerifyTakeAwayOrder", "orderId", "dismissCancelOrderDialog", "dismissDiscardDraftDialog", "dismissEditGuestCountDialog", "dismissFloorSeatPickerDialog", "dismissGuestCountDialog", "dismissPaymentDialog", "dismissReceiptAndReturnToTables", "dismissVerificationDialog", "enterExistingOrder", "slot", "activeOrder", "hasUnsavedChanges", "onCategorySelected", "categoryId", "onMenuSearchQueryChange", "query", "onPaymentMethodSelected", "method", "onTableClicked", "onTableFilterSelected", "filter", "onTableSearchQueryChange", "onTakeAwayCustomerNameChange", "name", "openCancelOrderDialog", "openEditGuestCountDialog", "openFloorSeatPickerDialog", "openPaymentDialog", "openVerificationDialog", "order", "requestBackToTables", "resetToTableGrid", "startTakeAwayOrder", "submitOrder", "updateActiveGuestCount", "Factory", "app_debug"})
public final class DashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.bjoey.app.data.local.dao.TableDao tableDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.bjoey.app.data.local.dao.MenuDao menuDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.bjoey.app.data.local.dao.OrderDao orderDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineDispatcher ioDispatcher = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onOrderSyncNeeded = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.Integer, com.bjoey.app.data.local.entity.DiningOrderWithItems>> occupiedFloorTableByTableId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.dashboard.TableSlotUi>> tableSlots = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _tableSearchQuery = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> tableSearchQuery = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.bjoey.app.ui.dashboard.TableFilter> _tableFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.dashboard.TableFilter> tableFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.dashboard.TableSlotUi>> filteredTableSlots = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.dashboard.TableSlotUi>> occupiedTableSlots = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.data.local.entity.DiningOrderWithItems>> pendingVerificationOrders = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.settings.menu.MenuCategory>> categories = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.settings.menu.MenuItem>> menuItems = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _menuSearchQuery = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> menuSearchQuery = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _selectedCategoryId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> selectedCategoryId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.settings.menu.MenuItem>> filteredMenuItems = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.bjoey.app.ui.dashboard.DashboardStage> _stage = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.dashboard.DashboardStage> stage = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.bjoey.app.ui.dashboard.TableSlotUi> _pendingGuestCountTable = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.dashboard.TableSlotUi> pendingGuestCountTable = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _showEditGuestCountDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> showEditGuestCountDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _showFloorSeatPickerDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> showFloorSeatPickerDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.String, com.bjoey.app.ui.dashboard.DraftCartItem>> _draftCart = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.String, com.bjoey.app.ui.dashboard.DraftCartItem>> draftCart = null;
    @org.jetbrains.annotations.NotNull()
    private java.util.Map<java.lang.String, java.lang.Integer> originalItemsSnapshot;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _showPaymentDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> showPaymentDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _showCancelOrderDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> showCancelOrderDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _showDiscardDraftDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> showDiscardDraftDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.bjoey.app.ui.dashboard.CompletedReceiptUi> _completedReceipt = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.dashboard.CompletedReceiptUi> completedReceipt = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isProcessingOrder = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isProcessingOrder = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _selectedPaymentMethod = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> selectedPaymentMethod = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.bjoey.app.data.local.entity.DiningOrderWithItems> _selectedVerificationOrder = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.data.local.entity.DiningOrderWithItems> selectedVerificationOrder = null;
    
    public DashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.bjoey.app.data.local.dao.TableDao tableDao, @org.jetbrains.annotations.NotNull()
    com.bjoey.app.data.local.dao.MenuDao menuDao, @org.jetbrains.annotations.NotNull()
    com.bjoey.app.data.local.dao.OrderDao orderDao, @org.jetbrains.annotations.NotNull()
    kotlinx.coroutines.CoroutineDispatcher ioDispatcher, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onOrderSyncNeeded) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.Integer, com.bjoey.app.data.local.entity.DiningOrderWithItems>> getOccupiedFloorTableByTableId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.dashboard.TableSlotUi>> getTableSlots() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getTableSearchQuery() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.dashboard.TableFilter> getTableFilter() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.dashboard.TableSlotUi>> getFilteredTableSlots() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.dashboard.TableSlotUi>> getOccupiedTableSlots() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.data.local.entity.DiningOrderWithItems>> getPendingVerificationOrders() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.settings.menu.MenuCategory>> getCategories() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.settings.menu.MenuItem>> getMenuItems() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getMenuSearchQuery() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getSelectedCategoryId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.bjoey.app.ui.settings.menu.MenuItem>> getFilteredMenuItems() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.dashboard.DashboardStage> getStage() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.dashboard.TableSlotUi> getPendingGuestCountTable() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getShowEditGuestCountDialog() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getShowFloorSeatPickerDialog() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.String, com.bjoey.app.ui.dashboard.DraftCartItem>> getDraftCart() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getShowPaymentDialog() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getShowCancelOrderDialog() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getShowDiscardDraftDialog() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.ui.dashboard.CompletedReceiptUi> getCompletedReceipt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isProcessingOrder() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getSelectedPaymentMethod() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.bjoey.app.data.local.entity.DiningOrderWithItems> getSelectedVerificationOrder() {
        return null;
    }
    
    public final void onTableSearchQueryChange(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
    
    public final void onTableFilterSelected(@org.jetbrains.annotations.NotNull()
    com.bjoey.app.ui.dashboard.TableFilter filter) {
    }
    
    public final void onMenuSearchQueryChange(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
    
    public final void onCategorySelected(@org.jetbrains.annotations.Nullable()
    java.lang.String categoryId) {
    }
    
    public final void onTableClicked(@org.jetbrains.annotations.NotNull()
    com.bjoey.app.ui.dashboard.TableSlotUi slot) {
    }
    
    public final void dismissGuestCountDialog() {
    }
    
    public final void confirmGuestCountAndEnterMenu(int guestCount) {
    }
    
    public final void startTakeAwayOrder() {
    }
    
    public final void onTakeAwayCustomerNameChange(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    public final void onPaymentMethodSelected(@org.jetbrains.annotations.NotNull()
    java.lang.String method) {
    }
    
    private final void enterExistingOrder(com.bjoey.app.ui.dashboard.TableSlotUi slot, com.bjoey.app.data.local.entity.DiningOrderWithItems activeOrder) {
    }
    
    public final void openFloorSeatPickerDialog() {
    }
    
    public final void dismissFloorSeatPickerDialog() {
    }
    
    public final void assignFloorSeat(int designId, @org.jetbrains.annotations.NotNull()
    com.bjoey.app.data.CachedFloorTable3D table) {
    }
    
    public final void clearFloorSeat() {
    }
    
    public final void openEditGuestCountDialog() {
    }
    
    public final void dismissEditGuestCountDialog() {
    }
    
    public final void updateActiveGuestCount(int guestCount) {
    }
    
    public final void addMenuItemToCart(@org.jetbrains.annotations.NotNull()
    com.bjoey.app.ui.settings.menu.MenuItem item) {
    }
    
    public final void adjustCartItemQuantity(@org.jetbrains.annotations.NotNull()
    java.lang.String menuItemId, int delta) {
    }
    
    public final void clearDraftCart() {
    }
    
    public final boolean hasUnsavedChanges() {
        return false;
    }
    
    public final void requestBackToTables() {
    }
    
    public final void dismissDiscardDraftDialog() {
    }
    
    public final void confirmDiscardAndBackToTables() {
    }
    
    public final void submitOrder(@org.jetbrains.annotations.NotNull()
    java.lang.String shiftSessionId, @org.jetbrains.annotations.NotNull()
    java.lang.String shiftName) {
    }
    
    public final void openPaymentDialog() {
    }
    
    public final void dismissPaymentDialog() {
    }
    
    public final void confirmPayment(@org.jetbrains.annotations.NotNull()
    java.lang.String shiftSessionId, @org.jetbrains.annotations.NotNull()
    java.lang.String shiftName, @org.jetbrains.annotations.NotNull()
    java.lang.String paymentMethod, @org.jetbrains.annotations.Nullable()
    java.lang.Long cashReceived) {
    }
    
    public final void dismissReceiptAndReturnToTables() {
    }
    
    public final void openVerificationDialog(@org.jetbrains.annotations.NotNull()
    com.bjoey.app.data.local.entity.DiningOrderWithItems order) {
    }
    
    public final void dismissVerificationDialog() {
    }
    
    public final void confirmVerifyTakeAwayOrder(@org.jetbrains.annotations.NotNull()
    java.lang.String orderId) {
    }
    
    public final void openCancelOrderDialog() {
    }
    
    public final void dismissCancelOrderDialog() {
    }
    
    public final void confirmCancelOpenOrder() {
    }
    
    private final void resetToTableGrid() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0002\u0010\u000bJ%\u0010\f\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0010H\u0016\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/bjoey/app/ui/dashboard/DashboardViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "tableDao", "Lcom/bjoey/app/data/local/dao/TableDao;", "menuDao", "Lcom/bjoey/app/data/local/dao/MenuDao;", "orderDao", "Lcom/bjoey/app/data/local/dao/OrderDao;", "onOrderSyncNeeded", "Lkotlin/Function0;", "", "(Lcom/bjoey/app/data/local/dao/TableDao;Lcom/bjoey/app/data/local/dao/MenuDao;Lcom/bjoey/app/data/local/dao/OrderDao;Lkotlin/jvm/functions/Function0;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "app_debug"})
    public static final class Factory implements androidx.lifecycle.ViewModelProvider.Factory {
        @org.jetbrains.annotations.NotNull()
        private final com.bjoey.app.data.local.dao.TableDao tableDao = null;
        @org.jetbrains.annotations.NotNull()
        private final com.bjoey.app.data.local.dao.MenuDao menuDao = null;
        @org.jetbrains.annotations.NotNull()
        private final com.bjoey.app.data.local.dao.OrderDao orderDao = null;
        @org.jetbrains.annotations.NotNull()
        private final kotlin.jvm.functions.Function0<kotlin.Unit> onOrderSyncNeeded = null;
        
        public Factory(@org.jetbrains.annotations.NotNull()
        com.bjoey.app.data.local.dao.TableDao tableDao, @org.jetbrains.annotations.NotNull()
        com.bjoey.app.data.local.dao.MenuDao menuDao, @org.jetbrains.annotations.NotNull()
        com.bjoey.app.data.local.dao.OrderDao orderDao, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function0<kotlin.Unit> onOrderSyncNeeded) {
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