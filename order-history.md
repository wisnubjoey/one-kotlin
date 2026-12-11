# Order History — Data Ringkas untuk Heartbeat

Dokumen ini merangkum field order yang **ikut dikirim bersama heartbeat** ke server.
Sengaja dibuat minimal (prototype cepat): tanpa pajak, tanpa uang kembalian, tanpa harga per item.

## Tujuan

Setiap kali Heartbeat Monitor melakukan sync, payload `POST /api/pos/sync-shift` membawa
daftar order dari shift session yang sedang aktif.

Alur yang sudah ada (tidak perlu diubah di UI):

```
HeartbeatMonitorScreen (tombol Sync / auto-sync)
  -> MainActivity.performSync()
    -> ShiftSyncManager.syncShiftSession()
      -> POST {baseUrl}/api/pos/sync-shift
```

## Payload

```json
POST {baseUrl}/api/pos/sync-shift
x-api-key: pos-secret-123
Content-Type: application/json

{
  "sessionId": "9f1c...",
  "shiftName": "Shift Pagi",
  "openedAt": 1700000000000,
  "deviceId": "Tablet-POS-1",
  "orders": [
    {
      "orderId": "2b7a...",
      "orderNumber": 12,
      "tableName": "Meja 4",
      "guestCount": 2,
      "status": "PAID",
      "createdAt": 1700000000000,
      "items": [
        { "title": "Nasi Goreng", "quantity": 2 },
        { "title": "Es Teh", "quantity": 2 }
      ]
    }
  ]
}
```

Order kosong tetap dikirim sebagai array kosong: `"orders": []`.

## Field yang dikirim

| Payload               | Sumber kolom                        | Keterangan                          |
| --------------------- | ----------------------------------- | ----------------------------------- |
| `orders[].orderId`    | `dining_orders.id`                  | kunci dedupe di server              |
| `orders[].orderNumber`| `dining_orders.orderNumber`         | nomor order yang dilihat kasir      |
| `orders[].tableName`  | `dining_orders.tableName`           | snapshot nama meja / "Take Away ..."|
| `orders[].guestCount` | `dining_orders.guestCount`          | jumlah tamu                         |
| `orders[].status`     | `dining_orders.status`              | lihat daftar status di bawah        |
| `orders[].createdAt`  | `dining_orders.createdAt`           | epoch millis                        |
| `orders[].items[].title`    | `dining_order_items.itemTitle` | snapshot judul menu                 |
| `orders[].items[].quantity` | `dining_order_items.quantity`  | qty                                 |

## Field yang sengaja TIDAK dikirim

`subtotal`, `taxAmount`, `grandTotal`, `cashReceived`, `changeAmount`, `paymentMethod`,
`shiftSessionId` (sudah ada di root payload), `updatedAt`, `closedAt`,
`menuItemId`, `categoryName`, `unitPrice`.

Kalau nanti butuh total, cukup tambah satu field `grandTotal` dari `dining_orders.grandTotal`.

## Status order

| Status                 | Arti                                              |
| ---------------------- | ------------------------------------------------- |
| `OPEN`                 | Order berjalan / open bill                        |
| `WAITING_VERIFICATION` | Take away sudah dibayar, menunggu verifikasi      |
| `PAID`                 | Lunas                                             |
| `CANCELLED`            | Dibatalkan                                        |

Konstanta: `OrderStatus` di `DiningOrderEntity.kt`.
Take away memakai `tableId = "TAKE_AWAY"` (`TAKE_AWAY_TABLE_ID`).

## Titik integrasi

1. `app/src/main/java/com/bjoey/app/data/local/dao/OrderDao.kt`
   Query order terbaru (semua shift session):

   ```kotlin
   @Transaction
   @Query("SELECT * FROM dining_orders ORDER BY createdAt DESC LIMIT :limit")
   suspend fun getOrdersForSync(limit: Int): List<DiningOrderWithItems>
   ```

   Catatan: awalnya query difilter `shiftSessionId = :sessionId`, tetapi order lama
   (dari sesi sebelumnya) jadi tidak pernah terkirim. Karena server upsert by `orderId`,
   sekarang semua order terbaru dikirim (limit 200, diurutkan `createdAt` ASC).

2. `app/src/main/java/com/bjoey/app/network/ShiftSyncManager.kt`
   Di `syncShiftSession()`, sebelum request dibuat:

   ```kotlin
   val orders = database.orderDao().getOrdersForSync(ORDER_SYNC_LIMIT)
       .sortedBy { it.order.createdAt }
   val ordersArray = JSONArray().apply {
       orders.forEach { row ->
           put(JSONObject().apply {
               put("orderId", row.order.id)
               put("orderNumber", row.order.orderNumber)
               put("tableName", row.order.tableName)
               put("guestCount", row.order.guestCount)
               put("status", row.order.status)
               put("createdAt", row.order.createdAt)
               put("items", JSONArray().apply {
                   row.items.forEach { item ->
                       put(JSONObject().apply {
                           put("title", item.itemTitle)
                           put("quantity", item.quantity)
                       })
                   }
               })
           })
       }
   }
   payloadJson.put("orders", ordersArray)
   ```

3. Log console di Heartbeat Monitor otomatis menampilkan payload baru,
   karena `logMessage` sudah mencetak `Payload: $payloadJson`.

## Catatan

- Server melakukan **upsert berdasarkan `orderId`**, jadi POST yang sama tiap 10 detik
  tidak membuat duplikat dan item lama otomatis diganti item terbaru.
  POS tidak perlu dedupe, cukup kirim data terbaru dari Room.
- `HistoryStatusFilter` dan `orderStatusLabel()` di `ui/settings/history/HistoryItem.kt`
  belum menangani `WAITING_VERIFICATION`, jadi order take away yang menunggu verifikasi
  hanya muncul di filter "Semua" dan labelnya tampil mentah. Tidak memengaruhi payload ini.
- Sumber schema: Room `AppDatabase` versi 6 (`exportSchema = false`).
  Tabel: `dining_orders`, `dining_order_items`, `dining_tables`.
