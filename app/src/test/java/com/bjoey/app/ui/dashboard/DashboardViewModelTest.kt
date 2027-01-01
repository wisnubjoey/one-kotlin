package com.bjoey.app.ui.dashboard

import com.bjoey.app.data.CachedFloorTable3D
import com.bjoey.app.data.local.DatabaseSeeds
import com.bjoey.app.data.local.dao.MenuDao
import com.bjoey.app.data.local.dao.OrderDao
import com.bjoey.app.data.local.dao.TableDao
import com.bjoey.app.data.local.entity.DiningOrderEntity
import com.bjoey.app.data.local.entity.DiningOrderItemEntity
import com.bjoey.app.data.local.entity.DiningOrderWithItems
import com.bjoey.app.data.local.entity.DiningTableEntity
import com.bjoey.app.data.local.entity.MenuCategoryEntity
import com.bjoey.app.data.local.entity.MenuItemEntity
import com.bjoey.app.data.local.entity.MenuItemWithCategory
import com.bjoey.app.data.local.entity.OrderStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun createViewModel(
        onOrderSyncNeeded: () -> Unit = {}
    ): Triple<DashboardViewModel, FakeOrderDao, FakeMenuDao> {
        val tableDao = FakeTableDao(DatabaseSeeds.defaultTables())
        val menuDao = FakeMenuDao(
            initialCategories = DatabaseSeeds.defaultMenuCategories(),
            initialItems = DatabaseSeeds.defaultMenuItems()
        )
        val orderDao = FakeOrderDao()
        val viewModel = DashboardViewModel(
            tableDao = tableDao,
            menuDao = menuDao,
            orderDao = orderDao,
            ioDispatcher = testDispatcher,
            onOrderSyncNeeded = onOrderSyncNeeded
        )
        return Triple(viewModel, orderDao, menuDao)
    }

    private fun sampleFloorTable(
        id: Int,
        tableNumber: Int,
        code: String,
        label: String
    ) = CachedFloorTable3D(
        id = id,
        tableNumber = tableNumber,
        code = code,
        label = label,
        zone = "Main Dining",
        shape = "square",
        seats = 4,
        snapshotLabel = "Floor Design 3, Table $tableNumber"
    )

    @Test
    fun floorSeatAssignment_preventsConflicts_preservesOnUpdateAndCheckout_andReleasesWhenPaid() = runTest {
        var syncCount = 0
        val (vm, orderDao, _) = createViewModel(onOrderSyncNeeded = { syncCount++ })
        val jobs = listOf(
            backgroundScope.launch(testDispatcher) { vm.tableSlots.collect {} },
            backgroundScope.launch(testDispatcher) { vm.occupiedFloorTableByTableId.collect {} },
            backgroundScope.launch(testDispatcher) { vm.menuItems.collect {} }
        )

        val floorTable21 = sampleFloorTable(id = 21, tableNumber = 1, code = "M-01", label = "Meja 01")
        val floorTable22 = sampleFloorTable(id = 22, tableNumber = 2, code = "M-02", label = "Meja 02")
        val latte = vm.menuItems.value.first { it.id == "menu-02" }

        // Open Bill #1 on cashier table-01
        vm.onTableClicked(vm.tableSlots.value.first { it.id == "table-01" })
        vm.confirmGuestCountAndEnterMenu(2)
        vm.addMenuItemToCart(latte)
        vm.submitOrder("s1", "Shift Pagi")
        assertEquals(1, syncCount)

        // Open existing Bill #1 and assign 3D seat 21
        vm.onTableClicked(vm.tableSlots.value.first { it.id == "table-01" })
        vm.assignFloorSeat(designId = 3, table = floorTable21)
        assertEquals(2, syncCount)
        assertEquals(21, vm.occupiedFloorTableByTableId.value.keys.first())
        val stageAfterAssign = vm.stage.value as DashboardStage.MenuOrder
        assertEquals(3, stageAfterAssign.floorDesignId)
        assertEquals(21, stageAfterAssign.floorTableId)
        assertEquals("Floor Design 3, Table 1", stageAfterAssign.tableLabelSnapshot)

        // Update item on Open Bill #1 -> 3D seat must be preserved
        vm.addMenuItemToCart(latte)
        vm.submitOrder("s1", "Shift Pagi")
        assertEquals(3, syncCount)
        val savedOrder1 = orderDao.allOrders().first { it.order.tableId == "table-01" }.order
        assertEquals(3, savedOrder1.floorDesignId)
        assertEquals(21, savedOrder1.floorTableId)
        assertEquals("Floor Design 3, Table 1", savedOrder1.tableLabelSnapshot)

        // Open Bill #2 on cashier table-02 and try to assign already-occupied 3D seat 21 -> blocked
        vm.onTableClicked(vm.tableSlots.value.first { it.id == "table-02" })
        vm.confirmGuestCountAndEnterMenu(2)
        vm.addMenuItemToCart(latte)
        vm.submitOrder("s1", "Shift Pagi")
        assertEquals(4, syncCount)

        vm.onTableClicked(vm.tableSlots.value.first { it.id == "table-02" })
        vm.assignFloorSeat(designId = 3, table = floorTable21)
        val blockedStage2 = vm.stage.value as DashboardStage.MenuOrder
        assertNull(blockedStage2.floorTableId)

        // Assign free 3D seat 22 to Bill #2 -> allowed
        vm.assignFloorSeat(designId = 3, table = floorTable22)
        assertEquals(22, (vm.stage.value as DashboardStage.MenuOrder).floorTableId)
        vm.confirmDiscardAndBackToTables()

        // Checkout Bill #1 -> keeps snapshot on PAID order, frees 3D seat 21
        vm.onTableClicked(vm.tableSlots.value.first { it.id == "table-01" })
        val total1 = calculateOrderTotals(vm.draftCart.value.values).grandTotal
        vm.confirmPayment("s1", "Shift Pagi", "Cash", total1)
        vm.dismissReceiptAndReturnToTables()

        val paidOrder1 = orderDao.allOrders().first { it.order.id == savedOrder1.id }.order
        assertEquals(OrderStatus.PAID, paidOrder1.status)
        assertEquals(3, paidOrder1.floorDesignId)
        assertEquals(21, paidOrder1.floorTableId)
        assertEquals("Floor Design 3, Table 1", paidOrder1.tableLabelSnapshot)
        assertFalse(vm.occupiedFloorTableByTableId.value.containsKey(21))

        // Clear seat on Bill #2 -> becomes null and triggers sync
        val syncBeforeClear = syncCount
        vm.onTableClicked(vm.tableSlots.value.first { it.id == "table-02" })
        vm.clearFloorSeat()
        assertEquals(syncBeforeClear + 1, syncCount)
        assertNull((vm.stage.value as DashboardStage.MenuOrder).floorTableId)
        assertFalse(vm.occupiedFloorTableByTableId.value.containsKey(22))

        jobs.forEach { it.cancel() }
    }

    @Test
    fun dineInNewOrder_opensGuestDialog_createsOpenBill_andTurnsTableOccupied() = runTest {
        val (vm, orderDao, _) = createViewModel()
        val jobs = listOf(
            backgroundScope.launch(testDispatcher) { vm.tableSlots.collect {} },
            backgroundScope.launch(testDispatcher) { vm.filteredTableSlots.collect {} },
            backgroundScope.launch(testDispatcher) { vm.occupiedTableSlots.collect {} },
            backgroundScope.launch(testDispatcher) { vm.menuItems.collect {} },
            backgroundScope.launch(testDispatcher) { vm.filteredMenuItems.collect {} }
        )

        assertTrue(vm.stage.value is DashboardStage.TableGrid)
        assertEquals(6, vm.tableSlots.value.size)
        assertTrue(vm.tableSlots.value.none { it.isOccupied })

        // Tap available table
        val table1 = vm.tableSlots.value.first { it.id == "table-01" }
        vm.onTableClicked(table1)
        assertEquals("table-01", vm.pendingGuestCountTable.value?.id)

        // Confirm guest count -> enters MenuOrder
        vm.confirmGuestCountAndEnterMenu(guestCount = 4)
        assertNull(vm.pendingGuestCountTable.value)
        val menuStage = vm.stage.value as DashboardStage.MenuOrder
        assertEquals("table-01", menuStage.tableId)
        assertEquals(4, menuStage.guestCount)
        assertFalse(menuStage.isExistingOrder)

        // Add menu item (Iced Americano: 25,000 * 2 = 50,000, no tax)
        val americano = vm.menuItems.value.first { it.id == "menu-01" }
        vm.addMenuItemToCart(americano)
        vm.addMenuItemToCart(americano)
        val totals = calculateOrderTotals(vm.draftCart.value.values)
        assertEquals(2, totals.totalQty)
        assertEquals(50_000L, totals.subtotal)
        assertEquals(0L, totals.taxAmount)
        assertEquals(50_000L, totals.grandTotal)

        // Submit ORDER -> returns to TableGrid and table turns occupied (orange)
        vm.submitOrder(shiftSessionId = "session-1", shiftName = "Shift Pagi")
        assertTrue(vm.stage.value is DashboardStage.TableGrid)
        assertTrue(vm.draftCart.value.isEmpty())

        val updatedTable1 = vm.tableSlots.value.first { it.id == "table-01" }
        assertTrue(updatedTable1.isOccupied)
        assertEquals(1, updatedTable1.activeOrder?.order?.orderNumber)
        assertEquals(4, updatedTable1.activeOrder?.order?.guestCount)
        assertEquals(50_000L, updatedTable1.activeOrder?.order?.grandTotal)
        assertEquals("Shift Pagi", updatedTable1.activeOrder?.order?.shiftName)
        assertEquals(1, orderDao.allOrders().size)

        jobs.forEach { it.cancel() }
    }

    @Test
    fun occupiedTable_loadsExistingOrder_updatesOrder_andPaysWithCashChange() = runTest {
        val (vm, orderDao, _) = createViewModel()
        val jobs = listOf(
            backgroundScope.launch(testDispatcher) { vm.tableSlots.collect {} },
            backgroundScope.launch(testDispatcher) { vm.menuItems.collect {} }
        )

        // Open table-02 with 2 guests & 1 Caffe Latte (28,000)
        val table2 = vm.tableSlots.value.first { it.id == "table-02" }
        vm.onTableClicked(table2)
        vm.confirmGuestCountAndEnterMenu(guestCount = 2)
        val latte = vm.menuItems.value.first { it.id == "menu-02" }
        vm.addMenuItemToCart(latte)
        vm.submitOrder(shiftSessionId = "session-1", shiftName = "Shift Pagi")

        // Tap occupied (orange) table-02 -> directly opens MenuOrder with existing items
        val occupiedTable2 = vm.tableSlots.value.first { it.id == "table-02" }
        assertTrue(occupiedTable2.isOccupied)
        vm.onTableClicked(occupiedTable2)

        assertNull(vm.pendingGuestCountTable.value)
        val existingStage = vm.stage.value as DashboardStage.MenuOrder
        assertTrue(existingStage.isExistingOrder)
        assertEquals(2, existingStage.guestCount)
        assertEquals(1, vm.draftCart.value["menu-02"]?.quantity)
        assertFalse(vm.hasUnsavedChanges())

        // Add Butter Croissant (24,000) and update guest count to 3 -> unsaved changes true
        val croissant = vm.menuItems.value.first { it.id == "menu-05" }
        vm.addMenuItemToCart(croissant)
        vm.updateActiveGuestCount(3)
        assertTrue(vm.hasUnsavedChanges())

        // Update Order -> remains orange with updated total (28,000 + 24,000 = 52,000)
        // Editing from a different shift must keep the order's original shift.
        vm.submitOrder(shiftSessionId = "session-2", shiftName = "Shift Malam")
        assertTrue(vm.stage.value is DashboardStage.TableGrid)
        val reOccupiedTable2 = vm.tableSlots.value.first { it.id == "table-02" }
        assertTrue(reOccupiedTable2.isOccupied)
        assertEquals(3, reOccupiedTable2.activeOrder?.order?.guestCount)
        assertEquals(52_000L, reOccupiedTable2.activeOrder?.order?.grandTotal)
        assertEquals("Shift Pagi", reOccupiedTable2.activeOrder?.order?.shiftName)

        // Tap orange table-02 again and pay with Cash Rp 100,000
        vm.onTableClicked(reOccupiedTable2)
        vm.openPaymentDialog()
        assertTrue(vm.showPaymentDialog.value)

        // Insufficient cash should be ignored
        vm.confirmPayment(
            shiftSessionId = "session-2",
            shiftName = "Shift Malam",
            paymentMethod = "Cash",
            cashReceived = 50_000L
        )
        assertNotNull(vm.showPaymentDialog.value)
        assertNull(vm.completedReceipt.value)

        // Sufficient cash -> order PAID, receipt shown, table becomes available after dismiss
        vm.confirmPayment(
            shiftSessionId = "session-2",
            shiftName = "Shift Malam",
            paymentMethod = "Cash",
            cashReceived = 100_000L
        )
        assertFalse(vm.showPaymentDialog.value)
        val receipt = vm.completedReceipt.value
        assertNotNull(receipt)
        assertEquals(52_000L, receipt?.grandTotal)
        assertEquals(100_000L, receipt?.cashReceived)
        assertEquals(48_000L, receipt?.changeAmount)
        assertEquals("Cash", receipt?.paymentMethod)

        vm.dismissReceiptAndReturnToTables()
        assertNull(vm.completedReceipt.value)
        assertTrue(vm.stage.value is DashboardStage.TableGrid)
        assertFalse(vm.tableSlots.value.first { it.id == "table-02" }.isOccupied)
        assertEquals(OrderStatus.PAID, orderDao.allOrders().first().order.status)
        assertEquals("Shift Pagi", orderDao.allOrders().first().order.shiftName)

        jobs.forEach { it.cancel() }
    }

    @Test
    fun cancelOpenOrder_marksOrderCancelled_andFreesTable() = runTest {
        val (vm, orderDao, _) = createViewModel()
        val jobs = listOf(
            backgroundScope.launch(testDispatcher) { vm.tableSlots.collect {} },
            backgroundScope.launch(testDispatcher) { vm.menuItems.collect {} }
        )

        val table3 = vm.tableSlots.value.first { it.id == "table-03" }
        vm.onTableClicked(table3)
        vm.confirmGuestCountAndEnterMenu(1)
        vm.addMenuItemToCart(vm.menuItems.value.first())
        vm.submitOrder("session-1", "Shift Pagi")

        val occupiedTable3 = vm.tableSlots.value.first { it.id == "table-03" }
        assertTrue(occupiedTable3.isOccupied)

        vm.onTableClicked(occupiedTable3)
        vm.openCancelOrderDialog()
        assertTrue(vm.showCancelOrderDialog.value)

        vm.confirmCancelOpenOrder()
        assertFalse(vm.showCancelOrderDialog.value)
        assertTrue(vm.stage.value is DashboardStage.TableGrid)
        assertFalse(vm.tableSlots.value.first { it.id == "table-03" }.isOccupied)
        assertEquals(OrderStatus.CANCELLED, orderDao.allOrders().first().order.status)
        assertEquals(0L, orderDao.allOrders().first().order.grandTotal)
        assertEquals(0L, orderDao.allOrders().first().order.taxAmount)

        jobs.forEach { it.cancel() }
    }

    @Test
    fun takeAwayOrder_paysDirectly_entersWaitingVerification_andCompletesAfterVerification() = runTest {
        val (vm, orderDao, _) = createViewModel()
        val jobs = listOf(
            backgroundScope.launch(testDispatcher) { vm.tableSlots.collect {} },
            backgroundScope.launch(testDispatcher) { vm.menuItems.collect {} },
            backgroundScope.launch(testDispatcher) { vm.pendingVerificationOrders.collect {} }
        )

        // Start Take Away directly without guest dialog
        vm.startTakeAwayOrder()
        assertNull(vm.pendingGuestCountTable.value)
        val stage = vm.stage.value as DashboardStage.MenuOrder
        assertTrue(stage.isTakeAway)
        assertEquals("Cash", vm.selectedPaymentMethod.value)

        // Set optional customer name, add item, and pick QRIS
        vm.onTakeAwayCustomerNameChange("Budi")
        vm.onPaymentMethodSelected("QRIS")
        val americano = vm.menuItems.value.first { it.id == "menu-01" }
        vm.addMenuItemToCart(americano)

        assertEquals("QRIS", vm.selectedPaymentMethod.value)

        // Pay -> creates WAITING_VERIFICATION order and shows Take Away receipt
        vm.openPaymentDialog()
        assertTrue(vm.showPaymentDialog.value)
        vm.confirmPayment(
            shiftSessionId = "session-1",
            shiftName = "Shift Pagi",
            paymentMethod = "QRIS",
            cashReceived = null
        )

        val receipt = vm.completedReceipt.value
        assertNotNull(receipt)
        assertTrue(receipt!!.isTakeAway)
        assertEquals("Take Away • Budi", receipt.tableName)
        assertEquals("QRIS", receipt.paymentMethod)

        // Dismiss receipt -> returns to dashboard and order appears in pendingVerificationOrders
        vm.dismissReceiptAndReturnToTables()
        assertTrue(vm.stage.value is DashboardStage.TableGrid)
        assertEquals(1, vm.pendingVerificationOrders.value.size)
        val pendingOrder = vm.pendingVerificationOrders.value.first()
        assertEquals(OrderStatus.WAITING_VERIFICATION, pendingOrder.order.status)

        // Open verification dialog and complete final verification
        vm.openVerificationDialog(pendingOrder)
        assertNotNull(vm.selectedVerificationOrder.value)
        vm.confirmVerifyTakeAwayOrder(pendingOrder.order.id)

        assertNull(vm.selectedVerificationOrder.value)
        assertTrue(vm.pendingVerificationOrders.value.isEmpty())
        assertEquals(OrderStatus.PAID, orderDao.allOrders().first().order.status)

        jobs.forEach { it.cancel() }
    }

    private class FakeTableDao(initialTables: List<DiningTableEntity>) : TableDao {
        private val state = MutableStateFlow(initialTables)

        override fun observeTables(): Flow<List<DiningTableEntity>> = state
        override suspend fun getTableById(id: String): DiningTableEntity? = state.value.firstOrNull { it.id == id }
        override suspend fun countTables(): Int = state.value.size
        override suspend fun insertTable(table: DiningTableEntity) {
            state.value = state.value.filterNot { it.id == table.id } + table
        }
        override suspend fun insertTables(tables: List<DiningTableEntity>) {
            state.value = tables
        }
        override suspend fun updateTable(table: DiningTableEntity) {
            insertTable(table)
        }
        override suspend fun deleteTableById(id: String) {
            state.value = state.value.filterNot { it.id == id }
        }
    }

    private class FakeMenuDao(
        initialCategories: List<MenuCategoryEntity>,
        initialItems: List<MenuItemEntity>
    ) : MenuDao {
        private val categoriesFlow = MutableStateFlow(initialCategories)
        private val itemsFlow = MutableStateFlow(initialItems)

        override fun observeCategories(): Flow<List<MenuCategoryEntity>> = categoriesFlow
        override suspend fun countCategories(): Int = categoriesFlow.value.size
        override suspend fun insertCategory(category: MenuCategoryEntity) {
            categoriesFlow.value = categoriesFlow.value + category
        }
        override suspend fun insertCategories(categories: List<MenuCategoryEntity>) {
            categoriesFlow.value = categories
        }
        override suspend fun deleteCategoryById(categoryId: String) {
            categoriesFlow.value = categoriesFlow.value.filterNot { it.id == categoryId }
        }
        override fun observeMenuItemsWithCategory(): Flow<List<MenuItemWithCategory>> {
            return itemsFlow.map { items ->
                val catMap = categoriesFlow.value.associateBy { it.id }
                items.map { item ->
                    MenuItemWithCategory(item = item, category = catMap[item.categoryId])
                }
            }
        }
        override suspend fun getMenuItemById(id: String): MenuItemEntity? = itemsFlow.value.firstOrNull { it.id == id }
        override suspend fun countMenuItems(): Int = itemsFlow.value.size
        override suspend fun insertMenuItem(item: MenuItemEntity) {
            itemsFlow.value = itemsFlow.value + item
        }
        override suspend fun insertMenuItems(items: List<MenuItemEntity>) {
            itemsFlow.value = items
        }
        override suspend fun updateMenuItem(item: MenuItemEntity) {
            itemsFlow.value = itemsFlow.value.map { if (it.id == item.id) item else it }
        }
        override suspend fun deleteMenuItemById(id: String) {
            itemsFlow.value = itemsFlow.value.filterNot { it.id == id }
        }
    }

    private class FakeOrderDao : OrderDao {
        private val orders = MutableStateFlow<List<DiningOrderWithItems>>(emptyList())

        fun allOrders(): List<DiningOrderWithItems> = orders.value

        override fun observeOpenOrdersWithItems(): Flow<List<DiningOrderWithItems>> {
            return orders.map { list -> list.filter { it.order.status == OrderStatus.OPEN } }
        }

        override fun observeWaitingVerificationOrdersWithItems(): Flow<List<DiningOrderWithItems>> {
            return orders.map { list -> list.filter { it.order.status == OrderStatus.WAITING_VERIFICATION } }
        }

        override fun observeAllOrdersWithItems(): Flow<List<DiningOrderWithItems>> = orders

        override suspend fun getOrdersForSync(limit: Int): List<DiningOrderWithItems> {
            return orders.value.sortedByDescending { it.order.createdAt }.take(limit)
        }

        override suspend fun getNextOrderNumber(): Int {
            return (orders.value.maxOfOrNull { it.order.orderNumber } ?: 0) + 1
        }

        override suspend fun insertOrder(order: DiningOrderEntity) {
            val existingItems = orders.value.firstOrNull { it.order.id == order.id }?.items ?: emptyList()
            val updated = DiningOrderWithItems(order = order, items = existingItems)
            orders.value = orders.value.filterNot { it.order.id == order.id } + updated
        }

        override suspend fun insertOrderItems(items: List<DiningOrderItemEntity>) {
            val orderId = items.firstOrNull()?.orderId ?: return
            orders.value = orders.value.map { entry ->
                if (entry.order.id == orderId) entry.copy(items = items) else entry
            }
        }

        override suspend fun deleteItemsByOrderId(orderId: String) {
            orders.value = orders.value.map { entry ->
                if (entry.order.id == orderId) entry.copy(items = emptyList()) else entry
            }
        }

        override suspend fun markOrderPaid(
            orderId: String,
            paymentMethod: String,
            subtotal: Long,
            taxAmount: Long,
            grandTotal: Long,
            cashReceived: Long?,
            changeAmount: Long?,
            closedAt: Long
        ) {
            orders.value = orders.value.map { entry ->
                if (entry.order.id == orderId) {
                    entry.copy(
                        order = entry.order.copy(
                            status = OrderStatus.PAID,
                            paymentMethod = paymentMethod,
                            subtotal = subtotal,
                            taxAmount = taxAmount,
                            grandTotal = grandTotal,
                            cashReceived = cashReceived,
                            changeAmount = changeAmount,
                            updatedAt = closedAt,
                            closedAt = closedAt
                        )
                    )
                } else {
                    entry
                }
            }
        }

        override suspend fun markOrderVerified(orderId: String, closedAt: Long) {
            orders.value = orders.value.map { entry ->
                if (entry.order.id == orderId) {
                    entry.copy(
                        order = entry.order.copy(
                            status = OrderStatus.PAID,
                            updatedAt = closedAt,
                            closedAt = closedAt
                        )
                    )
                } else {
                    entry
                }
            }
        }

        override suspend fun markOrderCancelled(orderId: String, closedAt: Long) {
            orders.value = orders.value.map { entry ->
                if (entry.order.id == orderId) {
                    entry.copy(
                        order = entry.order.copy(
                            status = OrderStatus.CANCELLED,
                            grandTotal = 0L,
                            taxAmount = 0L,
                            updatedAt = closedAt,
                            closedAt = closedAt
                        )
                    )
                } else {
                    entry
                }
            }
        }

        override suspend fun updateOrderFloorSeat(
            orderId: String,
            floorDesignId: Int?,
            floorTableId: Int?,
            tableLabelSnapshot: String?,
            updatedAt: Long
        ) {
            orders.value = orders.value.map { entry ->
                if (entry.order.id == orderId && entry.order.status == OrderStatus.OPEN) {
                    entry.copy(
                        order = entry.order.copy(
                            floorDesignId = floorDesignId,
                            floorTableId = floorTableId,
                            tableLabelSnapshot = tableLabelSnapshot,
                            updatedAt = updatedAt
                        )
                    )
                } else {
                    entry
                }
            }
        }
    }
}
