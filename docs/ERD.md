# ERD dan Struktur Database — Sistem Informasi Rental Mobil

Database: **`db_rental_mobil`** (MySQL, InnoDB, utf8mb4)
File DDL lengkap: [`database/schema.sql`](../database/schema.sql)

## 1. Diagram ERD (Mermaid)

```mermaid
erDiagram
    Mobil ||--o{ Penyewaan : "idMobil"
    Pelanggan ||--o{ Penyewaan : "idPelanggan"
    Karyawan ||--o{ Penyewaan : "idKaryawan"
    Penyewaan ||--o| Pengembalian : "idPenyewaan"

    Mobil {
        BIGINT idMobil PK "AUTO_INCREMENT"
        VARCHAR namaMobil "NOT NULL"
        VARCHAR nomorPolisi "NOT NULL, UNIQUE"
        VARCHAR merk "NOT NULL"
        INT tahun "NOT NULL"
        DECIMAL hargaSewa "NOT NULL (15,2)"
        VARCHAR status "TERSEDIA / DISEWA / PERAWATAN"
    }

    Pelanggan {
        BIGINT idPelanggan PK "AUTO_INCREMENT"
        VARCHAR namaPelanggan "NOT NULL"
        VARCHAR alamat "NOT NULL"
        VARCHAR noTelepon "NOT NULL"
    }

    Karyawan {
        BIGINT idKaryawan PK "AUTO_INCREMENT"
        VARCHAR namaKaryawan "NOT NULL"
        VARCHAR jabatan "NOT NULL"
        VARCHAR noTelepon "NOT NULL"
    }

    Penyewaan {
        BIGINT idPenyewaan PK "AUTO_INCREMENT"
        VARCHAR nomorPenyewaan "NOT NULL, UNIQUE"
        DATE tanggalSewa "NOT NULL"
        DATE tanggalRencanaKembali "NOT NULL"
        DECIMAL totalHarga "NOT NULL (15,2)"
        BIGINT idMobil FK "NOT NULL -> Mobil"
        BIGINT idPelanggan FK "NOT NULL -> Pelanggan"
        BIGINT idKaryawan FK "NOT NULL -> Karyawan"
    }

    Pengembalian {
        BIGINT idPengembalian PK "AUTO_INCREMENT"
        VARCHAR nomorPengembalian "NOT NULL, UNIQUE"
        DATE tanggalKembali "NOT NULL"
        VARCHAR kondisiMobil "BAIK / RUSAK_RINGAN / RUSAK_BERAT"
        BIGINT idPenyewaan FK "NOT NULL, UNIQUE -> Penyewaan"
    }
```

## 2. ERD Versi ASCII

```
+---------------------+          +-------------------------+
|        Mobil        |          |       Penyewaan         |
+---------------------+          +-------------------------+
| idMobil        (PK) | 1      N | idPenyewaan        (PK) |
| namaMobil           |----------| nomorPenyewaan   (UK)   |
| nomorPolisi    (UK) |          | tanggalSewa             |
| merk                |          | tanggalRencanaKembali   |
| tahun               |          | totalHarga              |
| hargaSewa           |          | idMobil            (FK) |--+
| status              |          | idPelanggan        (FK) |--+--+
+---------------------+          | idKaryawan         (FK) |--+--+--+
                                 +-------------------------+  |  |  |
                                            1 |                |  |  |
                                              |                |  |  |
                                            0..1               |  |  |
                                 +-------------------------+  |  |  |
                                 |      Pengembalian       |  |  |  |
                                 +-------------------------+  |  |  |
                                 | idPengembalian     (PK) |  |  |  |
                                 | nomorPengembalian (UK)  |  |  |  |
                                 | tanggalKembali          |  |  |  |
                                 | kondisiMobil            |  |  |  |
                                 | idPenyewaan (FK, UK)----+  |  |  |
                                 +-------------------------+  |  |  |
                                                              |  |  |
+---------------------+                                       |  |  |
|      Pelanggan      |                                       |  |  |
+---------------------+                                       |  |  |
| idPelanggan    (PK) | 1 ------------------------------------+  |  |
| namaPelanggan       |    N                                     |  |
| alamat              |                                          |  |
| noTelepon           |                                          |  |
+---------------------+                                          |  |
                                                                 |  |
+---------------------+                                          |  |
|      Karyawan       |                                          |  |
+---------------------+                                          |  |
| idKaryawan     (PK) | 1 ---------------------------------------+  |
| namaKaryawan        |    N                                       |
| jabatan             |                                            |
| noTelepon           |                                            |
+---------------------+                                            |
                                                 (relasi ke Penyewaan)
```

## 3. Detail Tabel

### 3.1 `Mobil` (Master Data)

| Kolom | Tipe | Constraint | Keterangan |
|---|---|---|---|
| `idMobil` | BIGINT | PK, AUTO_INCREMENT | ID mobil |
| `namaMobil` | VARCHAR(100) | NOT NULL | Contoh: Toyota Avanza |
| `nomorPolisi` | VARCHAR(15) | NOT NULL, UNIQUE | Contoh: B 1234 XYZ (unik) |
| `merk` | VARCHAR(50) | NOT NULL | Contoh: Toyota |
| `tahun` | INT | NOT NULL | 1980–2100 |
| `hargaSewa` | DECIMAL(15,2) | NOT NULL | Harga sewa per hari (Rp) |
| `status` | VARCHAR(20) | NOT NULL | `TERSEDIA`, `DISEWA`, `PERAWATAN` |

### 3.2 `Pelanggan` (Master Data)

| Kolom | Tipe | Constraint | Keterangan |
|---|---|---|---|
| `idPelanggan` | BIGINT | PK, AUTO_INCREMENT | ID pelanggan |
| `namaPelanggan` | VARCHAR(100) | NOT NULL | Nama lengkap |
| `alamat` | VARCHAR(255) | NOT NULL | Alamat |
| `noTelepon` | VARCHAR(20) | NOT NULL | 8–20 digit, boleh +, spasi, - |

### 3.3 `Karyawan` (Master Data)

| Kolom | Tipe | Constraint | Keterangan |
|---|---|---|---|
| `idKaryawan` | BIGINT | PK, AUTO_INCREMENT | ID karyawan |
| `namaKaryawan` | VARCHAR(100) | NOT NULL | Nama lengkap |
| `jabatan` | VARCHAR(50) | NOT NULL | Contoh: Staf Administrasi |
| `noTelepon` | VARCHAR(20) | NOT NULL | 8–20 digit |

### 3.4 `Penyewaan` (Transaksi)

| Kolom | Tipe | Constraint | Keterangan |
|---|---|---|---|
| `idPenyewaan` | BIGINT | PK, AUTO_INCREMENT | ID penyewaan |
| `nomorPenyewaan` | VARCHAR(30) | NOT NULL, UNIQUE | Otomatis: `SVY-yyyyMMdd-0001` |
| `tanggalSewa` | DATE | NOT NULL | Tanggal mulai sewa |
| `tanggalRencanaKembali` | DATE | NOT NULL | Harus setelah `tanggalSewa` |
| `totalHarga` | DECIMAL(15,2) | NOT NULL | Otomatis: `hargaSewa × jumlah hari` |
| `idMobil` | BIGINT | FK → `Mobil.idMobil`, NOT NULL | Mobil yang disewa |
| `idPelanggan` | BIGINT | FK → `Pelanggan.idPelanggan`, NOT NULL | Pelanggan penyewa |
| `idKaryawan` | BIGINT | FK → `Karyawan.idKaryawan`, NOT NULL | Karyawan yang melayani |

### 3.5 `Pengembalian` (Transaksi)

| Kolom | Tipe | Constraint | Keterangan |
|---|---|---|---|
| `idPengembalian` | BIGINT | PK, AUTO_INCREMENT | ID pengembalian |
| `nomorPengembalian` | VARCHAR(30) | NOT NULL, UNIQUE | Otomatis: `PGB-yyyyMMdd-0001` |
| `tanggalKembali` | DATE | NOT NULL | Tidak boleh sebelum `tanggalSewa` |
| `kondisiMobil` | VARCHAR(20) | NOT NULL | `BAIK`, `RUSAK_RINGAN`, `RUSAK_BERAT` |
| `idPenyewaan` | BIGINT | FK → `Penyewaan.idPenyewaan`, NOT NULL, UNIQUE | Satu penyewaan = maksimal satu pengembalian |

## 4. Kardinalitas Relasi

| Relasi | Kardinalitas | Penjelasan |
|---|---|---|
| `Mobil` — `Penyewaan` | 1 : N | Satu mobil bisa muncul di banyak transaksi penyewaan (pada waktu berbeda). Satu penyewaan hanya untuk satu mobil. |
| `Pelanggan` — `Penyewaan` | 1 : N | Satu pelanggan bisa menyewa berkali-kali. |
| `Karyawan` — `Penyewaan` | 1 : N | Satu karyawan bisa melayani banyak penyewaan. |
| `Penyewaan` — `Pengembalian` | 1 : 1 (opsional) | Satu penyewaan maksimal punya satu pengembalian. Penyewaan yang belum dikembalikan belum punya baris di `Pengembalian`. |

## 5. Diagram Alur Status Mobil

```
                  sewa berhasil
   TERSEDIA  ─────────────────────►  DISEWA
      ▲  ▲                             │
      │  │  pengembalian (BAIK)        │
      │  └─────────────────────────────┤
      │                                │ pengembalian (RUSAK_RINGAN / RUSAK_BERAT)
      │        hapus pengembalian      ▼
      │  ◄────── (kembali DISEWA)   PERAWATAN
      │
      └── hapus penyewaan (sebelum dikembalikan) → TERSEDIA
```

## 6. Catatan Normalisasi

- Tabel master (`Mobil`, `Pelanggan`, `Karyawan`) berdiri sendiri; data pelanggan
  tidak disalin ke `Penyewaan`, hanya disimpan `id`-nya sebagai foreign key.
- Data mobil (nama, harga sewa, nomor polisi) juga tidak diduplikasi di transaksi,
  sehingga jika harga sewa berubah, riwayat transaksi lama tetap menyimpan
  `totalHarga` yang dihitung saat transaksi dibuat.
- `Penyewaan` memenuhi bentuk normal ketiga (3NF): semua atribut non-key bergantung
  penuh pada primary key `idPenyewaan`, tidak ada ketergantungan transitif.
