# Panduan Pengujian REST API dengan Postman

Semua endpoint berada di bawah `http://localhost:8080`.
Koleksi siap pakai: [`postman/Rental_Mobil_API.postman_collection.json`](../postman/Rental_Mobil_API.postman_collection.json).

## Cara Mengimpor & Menjalankan Koleksi

1. Jalankan aplikasi (`mvn spring-boot:run` atau **Run As → Spring Boot App** di Eclipse).
2. Buka Postman → **Import** → pilih file `postman/Rental_Mobil_API.postman_collection.json`.
3. Variabel koleksi `baseUrl` bernilai `http://localhost:8080` (bisa diubah di tab *Variables*).
4. Jalankan seluruh folder secara berurutan lewat **Collection Runner → Run**,
   atau klik request satu per satu dari atas ke bawah.

Koleksi menjalankan **siklus CRUD lengkap 3 master data + 2 transaksi** dan
menyimpan ID hasil `POST` ke variabel koleksi (`mobilId`, `pelangganId`,
`karyawanId`, `penyewaanId`, `pengembalianId`) untuk dipakai request berikutnya.
Tanggal transaksi dibuat dinamis (relatif terhadap hari ini) oleh *pre-request script*.

Header wajib untuk request yang memiliki body:

```
Content-Type: application/json
```

---

## 1. Dashboard

### GET `/api/dashboard/summary`

Mengembalikan ringkasan angka untuk halaman dashboard.

**Response 200 OK** (kondisi data seed)

```json
{
  "totalMobil": 6,
  "mobilTersedia": 4,
  "mobilDisewa": 1,
  "mobilPerawatan": 1,
  "totalPelanggan": 4,
  "totalKaryawan": 3,
  "totalPenyewaan": 2,
  "totalPengembalian": 1,
  "totalPendapatan": 3750000.00
}
```

---

## 2. Master Data Mobil

| Method | URL | Fungsi | Sukses | Error |
|---|---|---|---|---|
| GET | `/api/mobil` | Daftar semua mobil | 200 | — |
| GET | `/api/mobil/{id}` | Detail mobil | 200 | 404 |
| POST | `/api/mobil` | Tambah mobil | 201 | 400, 409 |
| PUT | `/api/mobil/{id}` | Ubah mobil | 200 | 400, 404, 409 |
| DELETE | `/api/mobil/{id}` | Hapus mobil | 204 | 404, 409 |

### POST `/api/mobil` — Tambah Mobil

**Request body**

```json
{
  "namaMobil": "Toyota Calya",
  "nomorPolisi": "D 1111 AA",
  "merk": "Toyota",
  "tahun": 2021,
  "hargaSewa": 280000,
  "status": "TERSEDIA"
}
```

> `status` opsional saat POST; jika tidak dikirim, default `TERSEDIA`.

**Response 201 Created**

```json
{
  "idMobil": 7,
  "namaMobil": "Toyota Calya",
  "nomorPolisi": "D 1111 AA",
  "merk": "Toyota",
  "tahun": 2021,
  "hargaSewa": 280000,
  "status": "TERSEDIA",
  "statusLabel": "Tersedia"
}
```

**Response 409 Conflict — nomor polisi duplikat**

```json
{
  "timestamp": "2026-12-17T12:32:09.533076",
  "status": 409,
  "error": "Conflict",
  "message": "Nomor polisi D 1111 AA sudah terdaftar",
  "path": "/api/mobil",
  "errors": null
}
```

**Response 400 Bad Request — validasi gagal**

```json
{
  "timestamp": "2026-12-17T12:32:09.460794",
  "status": 400,
  "error": "Bad Request",
  "message": "Validasi input gagal",
  "path": "/api/mobil",
  "errors": {
    "namaMobil": "Nama mobil wajib diisi",
    "nomorPolisi": "Format nomor polisi tidak valid (contoh: B 1234 XYZ)",
    "merk": "Merk wajib diisi",
    "tahun": "Tahun minimal 1980",
    "hargaSewa": "Harga sewa harus lebih dari 0"
  }
}
```

### GET `/api/mobil` — Daftar Mobil

**Response 200 OK**

```json
[
  {
    "idMobil": 1,
    "namaMobil": "Toyota Avanza",
    "nomorPolisi": "B 1234 XYZ",
    "merk": "Toyota",
    "tahun": 2022,
    "hargaSewa": 350000.00,
    "status": "TERSEDIA",
    "statusLabel": "Tersedia"
  }
]
```

### GET `/api/mobil/{id}` — Detail Mobil

**Response 200 OK** — satu objek `MobilResponse` (sama seperti elemen di atas).

**Response 404 Not Found**

```json
{
  "timestamp": "2026-12-17T12:32:09.504781",
  "status": 404,
  "error": "Not Found",
  "message": "Mobil dengan id 9999 tidak ditemukan",
  "path": "/api/mobil/9999",
  "errors": null
}
```

### PUT `/api/mobil/{id}` — Ubah Mobil

**Request body**

```json
{
  "namaMobil": "Toyota Calya Facelift",
  "nomorPolisi": "D 1111 AA",
  "merk": "Toyota",
  "tahun": 2021,
  "hargaSewa": 300000,
  "status": "TERSEDIA"
}
```

**Response 200 OK**

```json
{
  "idMobil": 7,
  "namaMobil": "Toyota Calya Facelift",
  "nomorPolisi": "D 1111 AA",
  "merk": "Toyota",
  "tahun": 2021,
  "hargaSewa": 300000,
  "status": "TERSEDIA",
  "statusLabel": "Tersedia"
}
```

### DELETE `/api/mobil/{id}` — Hapus Mobil

**Response 204 No Content** (body kosong).

**Response 409 Conflict** — jika mobil masih disewa atau punya riwayat penyewaan:

```json
{
  "status": 409,
  "error": "Conflict",
  "message": "Mobil Toyota Avanza memiliki riwayat penyewaan sehingga tidak dapat dihapus",
  "path": "/api/mobil/1",
  "errors": null
}
```

---

## 3. Master Data Pelanggan

| Method | URL | Fungsi | Sukses | Error |
|---|---|---|---|---|
| GET | `/api/pelanggan` | Daftar pelanggan | 200 | — |
| GET | `/api/pelanggan/{id}` | Detail pelanggan | 200 | 404 |
| POST | `/api/pelanggan` | Tambah pelanggan | 201 | 400 |
| PUT | `/api/pelanggan/{id}` | Ubah pelanggan | 200 | 400, 404 |
| DELETE | `/api/pelanggan/{id}` | Hapus pelanggan | 204 | 404, 409 |

### POST `/api/pelanggan` — Tambah Pelanggan

**Request body**

```json
{
  "namaPelanggan": "Rina Marlina",
  "alamat": "Jl. Braga No. 5, Bandung",
  "noTelepon": "087712345678"
}
```

**Response 201 Created**

```json
{
  "idPelanggan": 5,
  "namaPelanggan": "Rina Marlina",
  "alamat": "Jl. Braga No. 5, Bandung",
  "noTelepon": "087712345678"
}
```

**Response 400 Bad Request** (contoh nomor telepon tidak valid)

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validasi input gagal",
  "path": "/api/pelanggan",
  "errors": {
    "noTelepon": "Nomor telepon harus 8-20 digit (boleh diawali +, spasi, atau -)"
  }
}
```

### PUT `/api/pelanggan/{id}` — Ubah Pelanggan

**Request body**

```json
{
  "namaPelanggan": "Rina Marlina",
  "alamat": "Jl. Braga No. 8, Bandung",
  "noTelepon": "087712345678"
}
```

**Response 200 OK** — objek pelanggan yang sudah diperbarui.

### GET `/api/pelanggan` — Response 200 OK

```json
[
  {
    "idPelanggan": 1,
    "namaPelanggan": "Budi Santoso",
    "alamat": "Jl. Merdeka No. 10, Jakarta",
    "noTelepon": "081234567890"
  }
]
```

### DELETE `/api/pelanggan/{id}`

- **204 No Content** jika berhasil.
- **409 Conflict** jika pelanggan memiliki riwayat penyewaan:
  `"Pelanggan Budi Santoso memiliki riwayat penyewaan sehingga tidak dapat dihapus"`.

---

## 4. Master Data Karyawan

| Method | URL | Fungsi | Sukses | Error |
|---|---|---|---|---|
| GET | `/api/karyawan` | Daftar karyawan | 200 | — |
| GET | `/api/karyawan/{id}` | Detail karyawan | 200 | 404 |
| POST | `/api/karyawan` | Tambah karyawan | 201 | 400 |
| PUT | `/api/karyawan/{id}` | Ubah karyawan | 200 | 400, 404 |
| DELETE | `/api/karyawan/{id}` | Hapus karyawan | 204 | 404, 409 |

### POST `/api/karyawan` — Tambah Karyawan

**Request body**

```json
{
  "namaKaryawan": "Slamet Riyadi",
  "jabatan": "Staf Gudang",
  "noTelepon": "089900112233"
}
```

**Response 201 Created**

```json
{
  "idKaryawan": 4,
  "namaKaryawan": "Slamet Riyadi",
  "jabatan": "Staf Gudang",
  "noTelepon": "089900112233"
}
```

### PUT `/api/karyawan/{id}` — Ubah Karyawan

**Request body**

```json
{
  "namaKaryawan": "Slamet Riyadi",
  "jabatan": "Kepala Gudang",
  "noTelepon": "089900112233"
}
```

**Response 200 OK**

```json
{
  "idKaryawan": 4,
  "namaKaryawan": "Slamet Riyadi",
  "jabatan": "Kepala Gudang",
  "noTelepon": "089900112233"
}
```

### GET `/api/karyawan` — Response 200 OK

```json
[
  {
    "idKaryawan": 1,
    "namaKaryawan": "Rudi Hartono",
    "jabatan": "Manajer Operasional",
    "noTelepon": "081111222333"
  }
]
```

### DELETE `/api/karyawan/{id}`

- **204 No Content** jika berhasil.
- **409 Conflict** jika karyawan memiliki riwayat penyewaan.

---

## 5. Transaksi Penyewaan

| Method | URL | Fungsi | Sukses | Error |
|---|---|---|---|---|
| GET | `/api/penyewaan` | Daftar penyewaan | 200 | — |
| GET | `/api/penyewaan/{id}` | Detail penyewaan | 200 | 404 |
| POST | `/api/penyewaan` | Buat penyewaan | 201 | 400, 404, 409 |
| PUT | `/api/penyewaan/{id}` | Ubah penyewaan | 200 | 400, 404, 409 |
| DELETE | `/api/penyewaan/{id}` | Hapus penyewaan | 204 | 404, 409 |

### POST `/api/penyewaan` — Buat Penyewaan

**Request body** (relasi memakai ID hasil dropdown / data yang sudah ada)

```json
{
  "mobilId": 2,
  "pelangganId": 3,
  "karyawanId": 3,
  "tanggalSewa": "2026-12-18",
  "tanggalRencanaKembali": "2026-12-21"
}
```

**Response 201 Created**

```json
{
  "idPenyewaan": 3,
  "nomorPenyewaan": "SVY-20261217-0003",
  "tanggalSewa": "2026-12-18",
  "tanggalRencanaKembali": "2026-12-21",
  "totalHarga": 900000.00,
  "jumlahHari": 3,
  "mobilId": 2,
  "namaMobil": "Honda Brio",
  "nomorPolisi": "B 5678 ABC",
  "pelangganId": 3,
  "namaPelanggan": "Andi Wijaya",
  "karyawanId": 3,
  "namaKaryawan": "Fajar Nugroho",
  "sudahDikembalikan": false
}
```

Yang terjadi di database:
- `nomorPenyewaan` dibuat otomatis (`SVY-yyyyMMdd-0001` urut per hari).
- `totalHarga` = `hargaSewa` mobil × `jumlahHari` (`300.000 × 3 = 900.000`).
- Status mobil `idMobil=2` berubah menjadi **DISEWA**.
  Cek dengan `GET /api/mobil/2`.

**Response 409 Conflict — mobil tidak tersedia (masih disewa / perawatan)**

```json
{
  "status": 409,
  "error": "Conflict",
  "message": "Mobil Honda Brio (B 5678 ABC) tidak dapat disewakan karena statusnya Disewa",
  "path": "/api/penyewaan",
  "errors": null
}
```

**Response 409 Conflict — tanggal tidak valid**

```json
{
  "status": 409,
  "error": "Conflict",
  "message": "Tanggal rencana kembali harus setelah tanggal sewa",
  "path": "/api/penyewaan",
  "errors": null
}
```

**Response 400 Bad Request — field kosong**

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validasi input gagal",
  "path": "/api/penyewaan",
  "errors": {
    "mobilId": "Mobil wajib dipilih",
    "pelangganId": "Pelanggan wajib dipilih",
    "karyawanId": "Karyawan wajib dipilih",
    "tanggalSewa": "Tanggal sewa wajib diisi",
    "tanggalRencanaKembali": "Tanggal rencana kembali wajib diisi"
  }
}
```

**Response 404 Not Found** — jika `mobilId` / `pelangganId` / `karyawanId` tidak ada:
`"Mobil dengan id 99 tidak ditemukan"`.

### GET `/api/penyewaan` — Response 200 OK

```json
[
  {
    "idPenyewaan": 1,
    "nomorPenyewaan": "SVY-20261217-0001",
    "tanggalSewa": "2026-12-15",
    "tanggalRencanaKembali": "2026-12-20",
    "totalHarga": 2000000.00,
    "jumlahHari": 5,
    "mobilId": 6,
    "namaMobil": "Honda HR-V",
    "nomorPolisi": "B 2345 MNO",
    "pelangganId": 1,
    "namaPelanggan": "Budi Santoso",
    "karyawanId": 2,
    "namaKaryawan": "Maya Sari",
    "sudahDikembalikan": false
  }
]
```

### PUT `/api/penyewaan/{id}` — Ubah Penyewaan

**Request body**

```json
{
  "mobilId": 2,
  "pelangganId": 3,
  "karyawanId": 3,
  "tanggalSewa": "2026-12-18",
  "tanggalRencanaKembali": "2026-12-22"
}
```

**Response 200 OK** — total harga dihitung ulang (`4 hari × 300.000 = 1.200.000`).

Aturan tambahan:
- Jika mengganti `mobilId`, mobil baru harus TERSEDIA; mobil lama otomatis kembali TERSEDIA.
- Jika penyewaan sudah punya data pengembalian → **409 Conflict**
  `"Penyewaan SVY-... sudah dikembalikan sehingga tidak dapat diubah"`.

### DELETE `/api/penyewaan/{id}` — Hapus / Batalkan Penyewaan

- **204 No Content** jika berhasil; status mobil otomatis kembali **TERSEDIA**.
- **409 Conflict** jika penyewaan sudah dikembalikan:
  `"Penyewaan SVY-... sudah memiliki data pengembalian sehingga tidak dapat dihapus"`.

---

## 6. Transaksi Pengembalian

| Method | URL | Fungsi | Sukses | Error |
|---|---|---|---|---|
| GET | `/api/pengembalian` | Daftar pengembalian | 200 | — |
| GET | `/api/pengembalian/{id}` | Detail pengembalian | 200 | 404 |
| POST | `/api/pengembalian` | Catat pengembalian | 201 | 400, 404, 409 |
| PUT | `/api/pengembalian/{id}` | Ubah pengembalian | 200 | 400, 404, 409 |
| DELETE | `/api/pengembalian/{id}` | Hapus pengembalian | 204 | 404 |

### POST `/api/pengembalian` — Catat Pengembalian

**Request body**

```json
{
  "penyewaanId": 3,
  "tanggalKembali": "2026-12-19",
  "kondisiMobil": "RUSAK_RINGAN"
}
```

**Response 201 Created**

```json
{
  "idPengembalian": 2,
  "nomorPengembalian": "PGB-20261217-0002",
  "tanggalKembali": "2026-12-19",
  "kondisiMobil": "RUSAK_RINGAN",
  "kondisiMobilLabel": "Rusak Ringan",
  "penyewaanId": 3,
  "nomorPenyewaan": "SVY-20261217-0003",
  "namaPelanggan": "Andi Wijaya",
  "namaMobil": "Honda Brio",
  "nomorPolisi": "B 5678 ABC"
}
```

Efek ke status mobil:
- `RUSAK_RINGAN` / `RUSAK_BERAT` → status mobil menjadi **PERAWATAN**.
- `BAIK` → status mobil menjadi **TERSEDIA**.

**Response 409 Conflict — penyewaan sudah pernah dikembalikan**

```json
{
  "status": 409,
  "error": "Conflict",
  "message": "Penyewaan SVY-20261217-0003 sudah memiliki data pengembalian",
  "path": "/api/pengembalian",
  "errors": null
}
```

**Response 409 Conflict — tanggal kembali sebelum tanggal sewa**

```json
{
  "status": 409,
  "error": "Conflict",
  "message": "Tanggal kembali tidak boleh sebelum tanggal sewa (2026-12-18)",
  "path": "/api/pengembalian",
  "errors": null
}
```

**Response 400 Bad Request — field kosong**

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validasi input gagal",
  "path": "/api/pengembalian",
  "errors": {
    "penyewaanId": "Penyewaan wajib dipilih",
    "tanggalKembali": "Tanggal kembali wajib diisi",
    "kondisiMobil": "Kondisi mobil wajib dipilih"
  }
}
```

### PUT `/api/pengembalian/{id}` — Ubah Pengembalian

**Request body**

```json
{
  "penyewaanId": 3,
  "tanggalKembali": "2026-12-19",
  "kondisiMobil": "BAIK"
}
```

**Response 200 OK** — `kondisiMobil` berubah menjadi `BAIK`, status mobil kembali **TERSEDIA**.

### GET `/api/pengembalian` — Response 200 OK

```json
[
  {
    "idPengembalian": 1,
    "nomorPengembalian": "PGB-20261217-0001",
    "tanggalKembali": "2026-12-11",
    "kondisiMobil": "BAIK",
    "kondisiMobilLabel": "Baik",
    "penyewaanId": 2,
    "nomorPenyewaan": "SVY-20261217-0002",
    "namaPelanggan": "Siti Aminah",
    "namaMobil": "Toyota Avanza",
    "nomorPolisi": "B 1234 XYZ"
  }
]
```

### DELETE `/api/pengembalian/{id}`

- **204 No Content**; status mobil otomatis kembali menjadi **DISEWA**
  (transaksi sewanya dianggap masih aktif).

---

## 7. Urutan Pengujian di Koleksi Postman

Koleksi menjalankan skenario berikut secara berurutan:

| # | Folder / Request | Method & URL | Ekspektasi |
|---|---|---|---|
| 1 | Dashboard | `GET /api/dashboard/summary` | 200 |
| 2 | Tambah Mobil | `POST /api/mobil` → simpan `mobilId` | 201 |
| 3 | Daftar Mobil | `GET /api/mobil` | 200 |
| 4 | Detail Mobil | `GET /api/mobil/{{mobilId}}` | 200 |
| 5 | Ubah Mobil | `PUT /api/mobil/{{mobilId}}` | 200 |
| 6 | Mobil Duplikat | `POST /api/mobil` (nopol sama) | 409 |
| 7 | Tambah Pelanggan | `POST /api/pelanggan` → simpan `pelangganId` | 201 |
| 8 | Daftar Pelanggan | `GET /api/pelanggan` | 200 |
| 9 | Detail Pelanggan | `GET /api/pelanggan/{{pelangganId}}` | 200 |
| 10 | Ubah Pelanggan | `PUT /api/pelanggan/{{pelangganId}}` | 200 |
| 11 | Pelanggan Tidak Valid | `POST /api/pelanggan` (noTelepon salah) | 400 |
| 12 | Tambah Karyawan | `POST /api/karyawan` → simpan `karyawanId` | 201 |
| 13 | Daftar Karyawan | `GET /api/karyawan` | 200 |
| 14 | Detail Karyawan | `GET /api/karyawan/{{karyawanId}}` | 200 |
| 15 | Ubah Karyawan | `PUT /api/karyawan/{{karyawanId}}` | 200 |
| 16 | Karyawan Tidak Ditemukan | `GET /api/karyawan/99999` | 404 |
| 17 | Tambah Penyewaan | `POST /api/penyewaan` → simpan `penyewaanId` | 201 |
| 18 | Daftar Penyewaan | `GET /api/penyewaan` | 200 |
| 19 | Detail Penyewaan | `GET /api/penyewaan/{{penyewaanId}}` | 200 |
| 20 | Ubah Penyewaan | `PUT /api/penyewaan/{{penyewaanId}}` | 200 |
| 21 | Sewa Mobil yang Sama | `POST /api/penyewaan` (mobil sama) | 409 |
| 22 | Tanggal Tidak Valid | `POST /api/penyewaan` (kembali ≤ sewa) | 409 |
| 23 | Tambah Pengembalian | `POST /api/pengembalian` → simpan `pengembalianId` | 201 |
| 24 | Daftar Pengembalian | `GET /api/pengembalian` | 200 |
| 25 | Detail Pengembalian | `GET /api/pengembalian/{{pengembalianId}}` | 200 |
| 26 | Ubah Pengembalian | `PUT /api/pengembalian/{{pengembalianId}}` (BAIK) | 200 |
| 27 | Pengembalian Duplikat | `POST /api/pengembalian` (penyewaan sama) | 409 |
| 28 | Cek Status Mobil | `GET /api/mobil/{{mobilId}}` | 200, status `TERSEDIA` |
| 29 | Hapus Pengembalian | `DELETE /api/pengembalian/{{pengembalianId}}` | 204 |
| 30 | Cek Status Mobil | `GET /api/mobil/{{mobilId}}` | 200, status `DISEWA` |
| 31 | Hapus Penyewaan | `DELETE /api/penyewaan/{{penyewaanId}}` | 204 |
| 32 | Cek Status Mobil | `GET /api/mobil/{{mobilId}}` | 200, status `TERSEDIA` |
| 33 | Hapus Mobil | `DELETE /api/mobil/{{mobilId}}` | 204 |
| 34 | Hapus Pelanggan | `DELETE /api/pelanggan/{{pelangganId}}` | 204 |
| 35 | Hapus Karyawan | `DELETE /api/karyawan/{{karyawanId}}` | 204 |
| 36 | Mobil Terhapus | `GET /api/mobil/{{mobilId}}` | 404 |
| 37 | Dashboard Akhir | `GET /api/dashboard/summary` | 200 |

> Catatan: setelah koleksi dijalankan, data uji sudah dihapus kembali sehingga
> database bersih; auto-increment ID tetap naik (normal pada MySQL).

---

## 8. Ringkasan Status Code

| Status | Arti di aplikasi ini | Contoh |
|---|---|---|
| 200 OK | Request berhasil | GET list/detail, PUT |
| 201 Created | Data berhasil dibuat | POST semua resource |
| 204 No Content | Data berhasil dihapus (tanpa body) | DELETE semua resource |
| 400 Bad Request | Validasi gagal / format JSON salah | field kosong, harga negatif, tanggal bukan `yyyy-MM-dd` |
| 404 Not Found | Data tidak ditemukan | `GET /api/mobil/9999` |
| 409 Conflict | Melanggar aturan bisnis / duplikat | mobil tidak tersedia, nopol duplikat, sudah dikembalikan, masih direferensikan |
| 500 Internal Server Error | Kesalahan tak terduga di server | bug / database down |
