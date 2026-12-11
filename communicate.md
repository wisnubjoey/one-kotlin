# Tugas: Kirim Order History dari POS ke Heartbeat Sync

Kamu bekerja pada aplikasi POS Android (Kotlin + Room). Tugasmu adalah mengubah proses sync heartbeat agar payload `POST /api/pos/sync-shift` tidak hanya membawa informasi shift, tetapi juga daftar order dari shift yang sedang aktif.

## Latar belakang

Saat ini payload yang dikirim hanya:

```json
{
  "sessionId": "9f1c2a7e-...",
  "shiftName": "Shift Pagi",
  "openedAt": 1700000000000,
  "deviceId": "Tablet-POS-1"
}
```

Akibatnya server hanya menerima heartbeat untuk badge online/offline, dan tabel order history di web tidak pernah terisi.

Server sudah memiliki endpoint yang sama dan sudah menerima field opsional `orders`. Jangan membuat endpoint baru dan jangan mengubah kontrak field shift yang sudah ada.

## Yang harus dilakukan

1. Tambahkan query DAO di `OrderDao.kt`:

```kotlin
@Transaction
@Query("SELECT * FROM dining_orders WHERE shiftSessionId = :sessionId ORDER BY createdAt ASC")
suspend fun getOrdersBySession(sessionId: String): List<DiningOrderWithItems>
```

Sesuaikan nama entity/relasi dengan struktur project yang ada.

2. Di `ShiftSyncManager.syncShiftSession()`, sebelum request dibuat:
   - Ambil `sessionId` dari `startedSession.session.id`.
   - Panggil `database.orderDao().getOrdersBySession(sessionId)`.
   - Bangun `JSONArray` berisi order.

3. Setiap order isi field berikut:
   - `orderId` → `row.order.id`
   - `orderNumber` → `row.order.orderNumber`
   - `tableName` → `row.order.tableName`
   - `guestCount` → `row.order.guestCount`
   - `status` → `row.order.status`
   - `createdAt` → `row.order.createdAt` (epoch millis)
   - `items` → array berisi:
     - `title` → `item.itemTitle`
     - `quantity` → `item.quantity`

4. Masukkan hasilnya ke payload:

```kotlin
payloadJson.put("orders", ordersArray)
```

5. Jika tidak ada order pada shift aktif, tetap kirim array kosong:

```json
"orders": []
```

Jangan mengirim `null` atau menghilangkan field `orders`.

6. Jangan mengubah:
   - endpoint `/api/pos/sync-shift`
   - header `x-api-key`
   - field `sessionId`, `shiftName`, `openedAt`, `deviceId`
   - mekanisme auto-sync / tombol Sync
   - logika badge online/offline

## Field yang TIDAK boleh dikirim

Jangan kirim field berikut karena tidak ada di schema server:

- `subtotal`
- `taxAmount`
- `grandTotal`
- `cashReceived`
- `changeAmount`
- `paymentMethod`
- `shiftSessionId` di dalam object order (sudah ada di root payload)
- `updatedAt`
- `closedAt`
- `menuItemId`
- `categoryName`
- `unitPrice`

## Status order

Kirim nilai status apa adanya dari database:

- `OPEN`
- `WAITING_VERIFICATION`
- `PAID`
- `CANCELLED`

## Contoh payload akhir

```json
{
  "sessionId": "9f1c2a7e-...",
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

## Perilaku server

- Server melakukan upsert berdasarkan `orderId`.
- Mengirim ulang order yang sama tidak akan membuat duplikat.
- Item lama akan diganti dengan item terbaru.
- POS tidak perlu melakukan dedupe; cukup kirim data terbaru dari Room.

## Definition of Done

- [ ] Manual sync mengirim field `orders` di body request.
- [ ] Order tanpa item tetap terkirim dengan `"items": []`.
- [ ] Shift tanpa order mengirim `"orders": []`.
- [ ] Order dengan status `OPEN`, `WAITING_VERIFICATION`, `PAID`, dan `CANCELLED` terkirim dengan benar.
- [ ] Sync dua kali berturut-turut tidak membuat duplikat di server.
- [ ] Badge online/offline tetap berfungsi normal.
- [ ] Log Heartbeat Monitor menampilkan payload yang sudah berisi `orders`.
- [ ] Halaman `/Dashboard/POS` menampilkan order history, bukan `no data`, setelah sync.

## Verifikasi

- Build aplikasi POS.
- Buat minimal satu order pada shift aktif.
- Tekan Sync manual.
- Periksa request body di log: pastikan `orders` ada dan strukturnya sesuai contoh.
- Pastikan `/api/pos/status` tetap melaporkan device `ONLINE`.
- Buka `/Dashboard/POS` dan pastikan order muncul di tabel.
- Kirim sync lagi dan pastikan jumlah order tidak bertambah duplikat.

## Catatan

- Fokus hanya pada pengiriman data order dari POS.
- Jangan mengubah schema database server atau UI web.
- Jika `startedSession` null atau tidak ada shift aktif, pertahankan perilaku sync yang ada dan jangan membuat aplikasi crash.