# Sistem Informasi Rental Mobil Berbasis Web

Project Ujian Akhir Semester (UAS) **Pemrograman Java Web dan Enterprise**.
Aplikasi web untuk mengelola penyewaan mobil: data mobil, pelanggan, karyawan,
transaksi penyewaan, dan transaksi pengembalian mobil.

| Item | Keterangan |
|---|---|
| Nama aplikasi | Sistem Informasi Rental Mobil |
| Group Maven | `com.rentalmobil` |
| Artifact | `rental-mobil` |
| Package utama | `com.rentalmobil` |
| Database | `db_rental_mobil` (MySQL) |
| Java | 21 |
| Spring Boot | 3.5.16 (Spring Framework 6.2, Hibernate 6.6) |
| Frontend | Thymeleaf + Bootstrap 5.3.3 + Bootstrap Icons 1.11.3 (offline / webjars) |
| Integrasi | `RestTemplate` (GET, POST, PUT, DELETE) |

> **Prinsip arsitektur:** Frontend **tidak pernah** mengakses database langsung.
> Semua data diambil dan dikirim melalui REST API backend menggunakan `RestTemplate`.

```
Thymeleaf  ->  Frontend Controller  ->  RestTemplate  ->  Backend REST Controller
                                                              ->  Service
                                                              ->  Repository (Spring Data JPA)
                                                              ->  MySQL (db_rental_mobil)
```

---

## Daftar Isi

1. [Fitur Aplikasi](#1-fitur-aplikasi)
2. [Struktur Project](#2-struktur-project)
3. [Cara Menjalankan Project](#3-cara-menjalankan-project)
4. [Cara Mengakses Aplikasi](#4-cara-mengakses-aplikasi)
5. [Struktur Database dan ERD](#5-struktur-database-dan-erd)
6. [Fungsi Setiap Package](#6-fungsi-setiap-package)
7. [Alur Kerja CRUD](#7-alur-kerja-crud)
8. [Alur Integrasi RestTemplate](#8-alur-integrasi-resttemplate)
9. [Aturan Bisnis Transaksi](#9-aturan-bisnis-transaksi)
10. [Daftar Endpoint dan Pengujian Postman](#10-daftar-endpoint-dan-pengujian-postman)
11. [Penjelasan Kode untuk Persiapan Tanya Jawab Dosen](#11-penjelasan-kode-untuk-persiapan-tanya-jawab-dosen)
12. [Troubleshooting](#12-troubleshooting)
13. [Checklist Kesesuaian UAS](#13-checklist-kesesuaian-uas)

---

## 1. Fitur Aplikasi

- **Dashboard** berisi ringkasan: total mobil, mobil tersedia, mobil disewa,
  mobil perawatan, total pelanggan, total penyewaan, total pengembalian, total
  pendapatan, dan 5 transaksi penyewaan terbaru.
- **Master data (CRUD lengkap):**
  - Data Mobil (`namaMobil`, `nomorPolisi` unik, `merk`, `tahun`, `hargaSewa`, `status`)
  - Data Pelanggan (`namaPelanggan`, `alamat`, `noTelepon`)
  - Data Karyawan (`namaKaryawan`, `jabatan`, `noTelepon`)
- **Transaksi:**
  - Data Penyewaan: pilih mobil/pelanggan/karyawan lewat **dropdown** (bukan input ID manual),
    nomor penyewaan otomatis, total harga otomatis, status mobil berubah menjadi **Disewa**.
  - Data Pengembalian: pilih penyewaan yang belum kembali lewat dropdown, nomor otomatis,
    kondisi mobil menentukan status mobil (**Tersedia** atau **Perawatan**).
  - Halaman **detail penyewaan** menampilkan relasi dan status pengembalian.
- **REST API** untuk kelima tabel + dashboard dengan validasi, status HTTP yang tepat,
  dan format error JSON yang konsisten.
- **Frontend** responsif (sidebar + topbar + tabel + form + modal konfirmasi hapus +
  notifikasi sukses/gagal + validasi form di sisi klien dan server).
- **Data contoh (seed)** otomatis dibuat saat pertama kali dijalankan agar siap didemokan.

---

## 2. Struktur Project

```
rental-mobil
├── pom.xml
├── mvnw / mvnw.cmd
├── README.md
├── database/
│   └── schema.sql                       <- DDL database untuk dokumentasi/backup
├── docs/
│   ├── ERD.md                           <- ERD + penjelasan relasi tabel
│   └── POSTMAN.md                       <- Daftar endpoint + contoh request/response
├── postman/
│   └── Rental_Mobil_API.postman_collection.json
└── src
    ├── main
    │   ├── java/com/rentalmobil
    │   │   ├── RentalMobilApplication.java
    │   │   ├── backend                          <- BACKEND (REST API)
    │   │   │   ├── config/
    │   │   │   │   └── DataInitializer.java
    │   │   │   ├── controller/
    │   │   │   │   ├── DashboardRestController.java
    │   │   │   │   ├── MobilRestController.java
    │   │   │   │   ├── PelangganRestController.java
    │   │   │   │   ├── KaryawanRestController.java
    │   │   │   │   ├── PenyewaanRestController.java
    │   │   │   │   └── PengembalianRestController.java
    │   │   │   ├── dto/
    │   │   │   │   ├── ApiError.java
    │   │   │   │   ├── DashboardResponse.java
    │   │   │   │   ├── MobilRequest.java / MobilResponse.java
    │   │   │   │   ├── PelangganRequest.java / PelangganResponse.java
    │   │   │   │   ├── KaryawanRequest.java / KaryawanResponse.java
    │   │   │   │   ├── PenyewaanRequest.java / PenyewaanResponse.java
    │   │   │   │   └── PengembalianRequest.java / PengembalianResponse.java
    │   │   │   ├── entity/
    │   │   │   │   ├── Mobil.java
    │   │   │   │   ├── Pelanggan.java
    │   │   │   │   ├── Karyawan.java
    │   │   │   │   ├── Penyewaan.java
    │   │   │   │   ├── Pengembalian.java
    │   │   │   │   ├── StatusMobil.java         (enum TERSEDIA, DISEWA, PERAWATAN)
    │   │   │   │   └── KondisiMobil.java        (enum BAIK, RUSAK_RINGAN, RUSAK_BERAT)
    │   │   │   ├── exception/
    │   │   │   │   ├── ResourceNotFoundException.java
    │   │   │   │   ├── BusinessException.java
    │   │   │   │   └── GlobalExceptionHandler.java
    │   │   │   ├── repository/
    │   │   │   │   ├── MobilRepository.java
    │   │   │   │   ├── PelangganRepository.java
    │   │   │   │   ├── KaryawanRepository.java
    │   │   │   │   ├── PenyewaanRepository.java
    │   │   │   │   └── PengembalianRepository.java
    │   │   │   └── service/
    │   │   │       ├── MobilService.java
    │   │   │       ├── PelangganService.java
    │   │   │       ├── KaryawanService.java
    │   │   │       ├── PenyewaanService.java
    │   │   │       ├── PengembalianService.java
    │   │   │       └── DashboardService.java
    │   │   └── frontend                         <- FRONTEND (Thymeleaf + RestTemplate)
    │   │       ├── client/                      <- pembungkus RestTemplate per resource
    │   │       │   ├── ApiClientException.java
    │   │       │   ├── ApiErrorParser.java
    │   │       │   ├── DashboardApiClient.java
    │   │       │   ├── MobilApiClient.java
    │   │       │   ├── PelangganApiClient.java
    │   │       │   ├── KaryawanApiClient.java
    │   │       │   ├── PenyewaanApiClient.java
    │   │       │   └── PengembalianApiClient.java
    │   │       ├── config/
    │   │       │   └── RestTemplateConfig.java
    │   │       ├── dto/                         <- form object + validasi form
    │   │       │   ├── MobilForm.java
    │   │       │   ├── PelangganForm.java
    │   │       │   ├── KaryawanForm.java
    │   │       │   ├── PenyewaanForm.java
    │   │       │   └── PengembalianForm.java
    │   │       └── web/                         <- halaman controller (Model + view)
    │   │           ├── DashboardWebController.java
    │   │           ├── MobilWebController.java
    │   │           ├── PelangganWebController.java
    │   │           ├── KaryawanWebController.java
    │   │           ├── PenyewaanWebController.java
    │   │           └── PengembalianWebController.java
    │   └── resources
    │       ├── application.properties
    │       ├── messages.properties              <- pesan error tipe data form
    │       ├── static/
    │       │   ├── css/app.css
    │       │   └── js/app.js
    │       └── templates/
    │           ├── layout/base.html             <- fragment layout (head, sidebar, topbar, alert, modal)
    │           ├── dashboard.html
    │           ├── mobil/{list,form}.html
    │           ├── pelanggan/{list,form}.html
    │           ├── karyawan/{list,form}.html
    │           ├── penyewaan/{list,form,detail}.html
    │           └── pengembalian/{list,form}.html
    └── test/java/com/rentalmobil/RentalMobilApplicationTests.java
```

---

## 3. Cara Menjalankan Project

### 3.1 Prasyarat

| Software | Versi yang dipakai | Keterangan |
|---|---|---|
| JDK | **Java 21** (Temurin) | `java -version` harus 21 |
| Eclipse IDE | Eclipse IDE for Enterprise Java and Web Developers | untuk membuka project |
| MySQL | 8.x / 9.x | berjalan di `localhost:3306` |
| Maven | 3.9+ | sudah dibundel di Eclipse; bisa juga pakai `./mvnw` |

### 3.2 Siapkan Database MySQL

Aplikasi memakai database `db_rental_mobil`. Database **dibuat otomatis**
(`createDatabaseIfNotExist=true`) dan tabel dibuat otomatis oleh Hibernate
(`spring.jpa.hibernate.ddl-auto=update`) saat aplikasi pertama kali start.

Jika ingin membuat manual:

```bash
mysql -u root -p < database/schema.sql
```

Sesuaikan username & password MySQL pada file
`src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/db_rental_mobil?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta
spring.datasource.username=root
spring.datasource.password=REDACTED<=
```

> Catatan: pada komputer ini password MySQL sudah diisi `REDACTED<=`.
> Jika project dijalankan di komputer lain, ganti dengan password MySQL masing-masing.

### 3.3 Menjalankan di Eclipse IDE

1. Buka Eclipse → **File → Import → Maven → Existing Maven Projects → Next**.
2. Klik **Browse**, pilih folder `rental-mobil`, klik **Finish**.
3. Tunggu Maven men-download dependency (lihat progress di pojok kanan bawah).
4. Pastikan JDK 21 terpasang di Eclipse:
   **Window → Preferences → Java → Installed JREs → Add → Standard VM** →
   arahkan ke JDK 21 (`/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home`).
5. Klik kanan project `rental-mobil` → **Maven → Update Project** (centang *Force Update*)
   → **OK**. Pastikan *JRE System Library* di project memakai JavaSE-21.
6. Klik kanan project → **Run As → Spring Boot App** (atau **Java Application** →
   pilih main class `com.rentalmobil.RentalMobilApplication`).
7. Tunggu log di Console:
   ```
   Started RentalMobilApplication in ... seconds
   Data awal (seed) berhasil dibuat: ...
   ```

### 3.4 Menjalankan dari Terminal

> Di komputer ini perintah `mvn` bawaan Homebrew memakai JDK lain (27),
> sehingga `JAVA_HOME` perlu diarahkan ke JDK 21 terlebih dahulu.

```bash
cd rental-mobil
export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home
mvn spring-boot:run
```

Atau build lalu jalankan JAR:

```bash
mvn clean package -DskipTests
java -jar target/rental-mobil-1.0.0.jar
```

---

## 4. Cara Mengakses Aplikasi

Setelah aplikasi berjalan, buka browser:

| Halaman | URL |
|---|---|
| Dashboard | http://localhost:8080/ |
| Data Mobil | http://localhost:8080/mobil |
| Tambah Mobil | http://localhost:8080/mobil/tambah |
| Data Pelanggan | http://localhost:8080/pelanggan |
| Data Karyawan | http://localhost:8080/karyawan |
| Data Penyewaan | http://localhost:8080/penyewaan |
| Tambah Penyewaan | http://localhost:8080/penyewaan/tambah |
| Data Pengembalian | http://localhost:8080/pengembalian |
| Catat Pengembalian | http://localhost:8080/pengembalian/tambah |
| REST API (Postman) | http://localhost:8080/api/... |

**Data contoh yang otomatis dibuat saat pertama kali dijalankan:**

- 6 mobil (4 Tersedia, 1 Disewa: Honda HR-V, 1 Perawatan: Daihatsu Terios)
- 4 pelanggan, 3 karyawan
- 2 penyewaan (1 masih aktif/berjalan, 1 sudah dikembalikan)
- 1 pengembalian (kondisi Baik)

Data seed hanya dibuat jika tabel `Mobil` masih kosong. Untuk mengulang dari nol,
kosongkan database lalu jalankan ulang aplikasi.

---

## 5. Struktur Database dan ERD

Database: **`db_rental_mobil`** — 3 tabel master + 2 tabel transaksi.
Detail lengkap (diagram Mermaid + ASCII) ada di [`docs/ERD.md`](docs/ERD.md).

```mermaid
erDiagram
    Mobil ||--o{ Penyewaan : "disewa dalam"
    Pelanggan ||--o{ Penyewaan : "menyewa"
    Karyawan ||--o{ Penyewaan : "melayani"
    Penyewaan ||--o| Pengembalian : "dikembalikan"

    Mobil {
        bigint idMobil PK
        varchar namaMobil
        varchar nomorPolisi UK
        varchar merk
        int tahun
        decimal hargaSewa
        varchar status "TERSEDIA / DISEWA / PERAWATAN"
    }
    Pelanggan {
        bigint idPelanggan PK
        varchar namaPelanggan
        varchar alamat
        varchar noTelepon
    }
    Karyawan {
        bigint idKaryawan PK
        varchar namaKaryawan
        varchar jabatan
        varchar noTelepon
    }
    Penyewaan {
        bigint idPenyewaan PK
        varchar nomorPenyewaan UK
        date tanggalSewa
        date tanggalRencanaKembali
        decimal totalHarga
        bigint idMobil FK
        bigint idPelanggan FK
        bigint idKaryawan FK
    }
    Pengembalian {
        bigint idPengembalian PK
        varchar nomorPengembalian UK
        date tanggalKembali
        varchar kondisiMobil "BAIK / RUSAK_RINGAN / RUSAK_BERAT"
        bigint idPenyewaan FK, UK
    }
```

**Relasi JPA/Hibernate:**

| Relasi | Anotasi | Arah |
|---|---|---|
| Penyewaan → Mobil | `@ManyToOne` | banyak penyewaan untuk 1 mobil |
| Penyewaan → Pelanggan | `@ManyToOne` | banyak penyewaan untuk 1 pelanggan |
| Penyewaan → Karyawan | `@ManyToOne` | banyak penyewaan untuk 1 karyawan |
| Pengembalian → Penyewaan | `@OneToOne` + `unique = true` pada `idPenyewaan` | 1 penyewaan maksimal 1 pengembalian |

**Pemetaan nama tabel/kolom:** konfigurasi
`spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl`
membuat nama tabel & kolom di MySQL sama persis dengan nama entity
(`Mobil`, `idMobil`, `namaMobil`, `nomorPolisi`, ...) sesuai rancangan soal UAS.

---

## 6. Fungsi Setiap Package

### Backend — `com.rentalmobil.backend`

| Package | Fungsi |
|---|---|
| `entity` | Kelas yang dipetakan ke tabel database (JPA entity): `Mobil`, `Pelanggan`, `Karyawan`, `Penyewaan`, `Pengembalian`, enum `StatusMobil` & `KondisiMobil`. Mengatur kolom, primary key, unique, dan relasi antar tabel. |
| `repository` | Interface turunan `JpaRepository` untuk operasi database (save, findAll, findById, delete, count) + query turunan seperti `existsByNomorPolisiIgnoreCase`, `findByStatusOrderByNamaMobilAsc`, `countByStatus`, `sumTotalHarga`. |
| `service` | Business logic dan transaksi database (`@Transactional`). Validasi aturan bisnis (status mobil, tanggal, duplikat, nomor otomatis, total harga) dilakukan di sini. Service juga mengubah Entity ↔ DTO. |
| `controller` | REST Controller (`@RestController`) yang mendefinisikan endpoint `/api/...`, menerima request JSON, memanggil service, dan mengembalikan response JSON dengan HTTP status yang sesuai. |
| `dto` | Data Transfer Object: `*Request` (input API + anotasi validasi), `*Response` (output API, sudah diratakan agar tidak memicu lazy-loading / rekursi JSON), `ApiError` (format error standar), `DashboardResponse`. |
| `exception` | `ResourceNotFoundException` (→ HTTP 404), `BusinessException` (→ HTTP 409), dan `GlobalExceptionHandler` (`@RestControllerAdvice`) yang mengubah exception menjadi response JSON `ApiError`. |
| `config` | `DataInitializer` (`CommandLineRunner`) untuk mengisi data contoh saat database masih kosong. |

### Frontend — `com.rentalmobil.frontend`

| Package | Fungsi |
|---|---|
| `config` | `RestTemplateConfig`: membuat bean `RestTemplate` dengan `rootUri` ke `http://localhost:${server.port}` serta timeout koneksi/baca. |
| `client` | Pembungkus `RestTemplate` per resource (`MobilApiClient`, ..., `DashboardApiClient`). Berisi pemanggilan GET, POST, PUT, DELETE ke REST API backend dan mengubah error HTTP menjadi `ApiClientException` dengan pesan yang ramah (`ApiErrorParser`). |
| `dto` | Form-backing object untuk halaman Thymeleaf (`MobilForm`, ..., `PengembalianForm`) berisi validasi `jakarta.validation`, konversi `from(response)` dan `toRequest()`. |
| `web` | Controller halaman (`@Controller`): menerima request browser, memanggil `*ApiClient` (via `RestTemplate`), mengisi `Model`, mengembalikan nama template Thymeleaf, dan mengirim notifikasi flash (`success` / `error`). |

### Resources

| Path | Fungsi |
|---|---|
| `templates/layout/base.html` | Fragment layout: `head`, `sidebar`, `topbar`, `alerts`, `deleteModal`, `scripts`. |
| `templates/*` | Halaman Thymeleaf per fitur. |
| `static/css/app.css` | Desain dashboard (sidebar gelap, kartu statistik, tabel, badge, form, responsif). |
| `static/js/app.js` | Interaksi UI: toggle sidebar mobile, modal konfirmasi hapus, auto-dismiss notifikasi, estimasi total harga di form penyewaan. **Tidak mengambil data dari API.** |
| `messages.properties` | Pesan validasi tipe data (misal tahun/harga bukan angka) dalam Bahasa Indonesia. |

---

## 7. Alur Kerja CRUD

Contoh alur **Tambah Mobil** (pola yang sama untuk semua master data):

1. User membuka `GET /mobil/tambah` → `MobilWebController.formTambah()` mengirim
   `MobilForm` kosong ke template `mobil/form.html`.
2. User mengisi form dan klik **Simpan** → browser mengirim `POST /mobil/simpan`.
3. `MobilWebController.simpan()` memvalidasi `MobilForm` dengan `@Valid`.
   - Jika tidak valid → kembali ke form dengan pesan error per kolom (tanpa memanggil API).
4. Jika valid → `form.toRequest()` diubah menjadi `MobilRequest`, lalu
   `mobilApiClient.create(request)` memanggil `RestTemplate.postForObject("/api/mobil", ...)`.
5. `MobilRestController.create()` menerima JSON, memvalidasi `@Valid MobilRequest`,
   memanggil `MobilService.create()`.
6. `MobilService` mengecek duplikat `nomorPolisi`, menyimpan entity lewat
   `MobilRepository.save()` (Hibernate → MySQL), lalu mengembalikan `MobilResponse`.
7. Backend membalas `201 Created` + JSON data mobil baru.
8. `MobilWebController` menambahkan flash attribute `success`, lalu **redirect** ke
   `GET /mobil` (pola *Post/Redirect/Get* agar refresh tidak mengirim data ganda).
9. Halaman `/mobil` memanggil `mobilApiClient.findAll()` → `GET /api/mobil` →
   ditampilkan di tabel beserta notifikasi sukses. Jika API menolak (misal nomor
   polisi duplikat), pesan error dari `ApiError` ditampilkan di form.

Alur **Edit**: `GET /mobil/edit/{id}` (ambil data via `GET /api/mobil/{id}`) →
`POST /mobil/update` → `PUT /api/mobil/{id}` → redirect.
Alur **Hapus**: tombol hapus membuka modal konfirmasi → form `POST /mobil/hapus/{id}`
→ `DELETE /api/mobil/{id}` → redirect + notifikasi.

Ringkasan operasi per resource:

| Operasi | Web (Thymeleaf) | REST API Backend | RestTemplate |
|---|---|---|---|
| List | `GET /{resource}` | `GET /api/{resource}` | `getForObject` |
| Detail/Edit form | `GET /{resource}/edit/{id}` | `GET /api/{resource}/{id}` | `getForObject` |
| Tambah | `POST /{resource}/simpan` | `POST /api/{resource}` | `postForObject` |
| Ubah | `POST /{resource}/update` | `PUT /api/{resource}/{id}` | `exchange(..., HttpMethod.PUT, ...)` |
| Hapus | `POST /{resource}/hapus/{id}` | `DELETE /api/{resource}/{id}` | `delete` |

(`{resource}` = `mobil`, `pelanggan`, `karyawan`, `penyewaan`, `pengembalian`)

---

## 8. Alur Integrasi RestTemplate

Ini bagian inti persyaratan UAS: **frontend mengakses backend REST API memakai RestTemplate**.

```mermaid
sequenceDiagram
    participant B as Browser (Thymeleaf)
    participant W as Frontend Controller (web)
    participant C as API Client (RestTemplate)
    participant R as Backend REST Controller
    participant S as Service (@Transactional)
    participant DB as MySQL

    B->>W: GET /mobil
    W->>C: mobilApiClient.findAll()
    C->>R: GET http://localhost:8080/api/mobil (RestTemplate)
    R->>S: mobilService.findAll()
    S->>DB: SELECT * FROM Mobil
    DB-->>S: hasil query
    S-->>R: List<MobilResponse>
    R-->>C: JSON array (HTTP 200)
    C-->>W: List<MobilResponse>
    W-->>B: render mobil/list.html
```

### 8.1 Konfigurasi RestTemplate

`frontend/config/RestTemplateConfig.java`:

```java
@Bean
public RestTemplate restTemplate(RestTemplateBuilder builder,
                                 @Value("${server.port:8080}") int port) {
    return builder
            .rootUri("http://localhost:" + port)
            .connectTimeout(Duration.ofSeconds(5))
            .readTimeout(Duration.ofSeconds(15))
            .build();
}
```

Karena aplikasi backend dan frontend berjalan dalam **satu proses Spring Boot**
(port 8080), `RestTemplate` memanggil dirinya sendiri melalui HTTP
(`http://localhost:8080/api/...`). Tomcat memiliki thread pool sehingga aman
untuk request bersarang ini.

### 8.2 Implementasi GET, POST, PUT, DELETE

Contoh dari `frontend/client/MobilApiClient.java`:

```java
// GET list
MobilResponse[] result = restTemplate.getForObject("/api/mobil", MobilResponse[].class);

// GET by id
restTemplate.getForObject("/api/mobil/{id}", MobilResponse.class, id);

// POST
restTemplate.postForObject("/api/mobil", request, MobilResponse.class);

// PUT
restTemplate.exchange("/api/mobil/{id}", HttpMethod.PUT,
        new HttpEntity<>(request), MobilResponse.class, id);

// DELETE
restTemplate.delete("/api/mobil/{id}", id);
```

Semua panggilan dibungkus `try-catch (RestClientException)` dan diubah menjadi
`ApiClientException` membawa pesan dari body `ApiError` backend (dibaca oleh
`ApiErrorParser`), sehingga frontend dapat menampilkan pesan asli seperti
*"Mobil Honda Brio (B 5678 ABC) tidak dapat disewakan karena statusnya Disewa"*.

### 8.3 Bukti alur berjalan

Semua aksi di UI (simpan/edit/hapus master, buat penyewaan, catat pengembalian,
dashboard) melewati `RestTemplate`. Tidak ada frontend controller yang menyuntikkan
`Repository` atau `Service` backend secara langsung.

---

## 9. Aturan Bisnis Transaksi

| No | Aturan | Lokasi kode |
|---|---|---|
| 1 | Nomor penyewaan otomatis: `SVY-yyyyMMdd-0001` (urutan naik per hari) | `PenyewaanService.generateNomor()` |
| 2 | Nomor pengembalian otomatis: `PGB-yyyyMMdd-0001` | `PengembalianService.generateNomor()` |
| 3 | Total harga dihitung otomatis = `hargaSewa × jumlah hari` (`tanggalRencanaKembali - tanggalSewa`) | `PenyewaanService.hitungTotal()` |
| 4 | Tanggal rencana kembali **harus setelah** tanggal sewa | `PenyewaanService.validateTanggal()` |
| 5 | Mobil hanya bisa disewa jika status **TERSEDIA**; selain itu → HTTP 409 | `PenyewaanService.ensureMobilTersedia()` |
| 6 | Setelah penyewaan berhasil, status mobil otomatis menjadi **DISEWA** | `PenyewaanService.create()` |
| 7 | Satu penyewaan hanya boleh punya **satu** pengembalian | `PengembalianService.create()` |
| 8 | Tanggal kembali tidak boleh sebelum tanggal sewa | `PengembalianService.validateTanggal()` |
| 9 | Kondisi **BAIK** → mobil **TERSEDIA**; **RUSAK_RINGAN / RUSAK_BERAT** → mobil **PERAWATAN** | `PengembalianService.perbaruiStatusMobil()` |
| 10 | Menghapus pengembalian → status mobil kembali **DISEWA** | `PengembalianService.delete()` |
| 11 | Menghapus penyewaan (belum ada pengembalian) → status mobil kembali **TERSEDIA** | `PenyewaanService.delete()` |
| 12 | Penyewaan yang sudah dikembalikan tidak dapat diubah / dihapus | `PenyewaanService.update()`, `delete()` |
| 13 | Mobil berstatus DISEWA tidak dapat dihapus atau diubah statusnya secara manual | `MobilService.update()`, `delete()` |
| 14 | Mengganti mobil pada edit penyewaan: mobil lama → TERSEDIA, mobil baru → DISEWA (harus TERSEDIA) | `PenyewaanService.update()` |
| 15 | `nomorPolisi` unik (tidak peka huruf besar/kecil, disimpan uppercase) | `MobilService.create()`, `update()` |
| 16 | Master data (mobil/pelanggan/karyawan) yang punya riwayat penyewaan tidak bisa dihapus | `MobilService`, `PelangganService`, `KaryawanService` |

Semua pelanggaran aturan bisnis menghasilkan `BusinessException` → **HTTP 409 Conflict**
dengan body `ApiError` berisi pesan yang jelas.

---

## 10. Daftar Endpoint dan Pengujian Postman

Panduan lengkap (contoh request, response, status code) ada di
[`docs/POSTMAN.md`](docs/POSTMAN.md). Koleksi siap impor ada di
[`postman/Rental_Mobil_API.postman_collection.json`](postman/Rental_Mobil_API.postman_collection.json).

### Ringkasan endpoint

| Method | URL | Fungsi | Status sukses |
|---|---|---|---|
| GET | `/api/dashboard/summary` | Ringkasan dashboard | 200 |
| GET | `/api/mobil` | Daftar mobil | 200 |
| GET | `/api/mobil/{id}` | Detail mobil | 200 |
| POST | `/api/mobil` | Tambah mobil | 201 |
| PUT | `/api/mobil/{id}` | Ubah mobil | 200 |
| DELETE | `/api/mobil/{id}` | Hapus mobil | 204 |
| GET | `/api/pelanggan` | Daftar pelanggan | 200 |
| GET | `/api/pelanggan/{id}` | Detail pelanggan | 200 |
| POST | `/api/pelanggan` | Tambah pelanggan | 201 |
| PUT | `/api/pelanggan/{id}` | Ubah pelanggan | 200 |
| DELETE | `/api/pelanggan/{id}` | Hapus pelanggan | 204 |
| GET | `/api/karyawan` | Daftar karyawan | 200 |
| GET | `/api/karyawan/{id}` | Detail karyawan | 200 |
| POST | `/api/karyawan` | Tambah karyawan | 201 |
| PUT | `/api/karyawan/{id}` | Ubah karyawan | 200 |
| DELETE | `/api/karyawan/{id}` | Hapus karyawan | 204 |
| GET | `/api/penyewaan` | Daftar penyewaan | 200 |
| GET | `/api/penyewaan/{id}` | Detail penyewaan | 200 |
| POST | `/api/penyewaan` | Buat penyewaan | 201 |
| PUT | `/api/penyewaan/{id}` | Ubah penyewaan | 200 |
| DELETE | `/api/penyewaan/{id}` | Hapus penyewaan | 204 |
| GET | `/api/pengembalian` | Daftar pengembalian | 200 |
| GET | `/api/pengembalian/{id}` | Detail pengembalian | 200 |
| POST | `/api/pengembalian` | Catat pengembalian | 201 |
| PUT | `/api/pengembalian/{id}` | Ubah pengembalian | 200 |
| DELETE | `/api/pengembalian/{id}` | Hapus pengembalian | 204 |

Status error umum: **400** validasi/format salah, **404** data tidak ditemukan,
**409** melanggar aturan bisnis (misal mobil tidak tersedia / duplikat / masih direferensikan).

### Cara menguji di Postman

1. Buka Postman → **Import** → pilih file
   `postman/Rental_Mobil_API.postman_collection.json`.
2. Pastikan aplikasi berjalan di `http://localhost:8080`
   (variabel koleksi `baseUrl`).
3. Buka menu **Collections → Rental Mobil - UAS → Run** (Collection Runner) lalu
   klik **Run** untuk menjalankan seluruh alur CRUD 3 master data + 2 transaksi
   berurutan (request saling terhubung lewat variabel `mobilId`, `pelangganId`,
   `karyawanId`, `penyewaanId`, `pengembalianId`, serta tanggal dinamis).
4. Atau jalankan request satu per satu sesuai urutan folder.

---

## 11. Penjelasan Kode untuk Persiapan Tanya Jawab Dosen

**T: Mengapa memakai DTO, bukan langsung Entity?**
J: Agar entity JPA tidak diekspos langsung ke luar. Entity punya relasi lazy-loading
yang bisa memicu error serialisasi/loop JSON, dan field yang boleh diisi user berbeda
dengan field database (misal `totalHarga`, `nomorPenyewaan` dihitung sistem, jadi tidak
ada di `PenyewaanRequest`). DTO `Request` juga menjadi tempat validasi input (`@Valid`).

**T: Apa perbedaan `@RestController` dan `@Controller` di project ini?**
J: `backend/controller` memakai `@RestController` karena mengembalikan JSON untuk
`/api/...`. `frontend/web` memakai `@Controller` karena mengembalikan nama view
Thymeleaf (HTML).

**T: Bagaimana RestTemplate terhubung ke backend?**
J: `RestTemplateConfig` membuat bean `RestTemplate` dengan `rootUri`
`http://localhost:${server.port}`. API client memanggil path relatif `/api/...`.
Akses `GET` memakai `getForObject`, `POST` memakai `postForObject`, `PUT` memakai
`exchange(... HttpMethod.PUT ...)`, `DELETE` memakai `delete`. Ini persis alur
`Thymeleaf → Frontend Controller → RestTemplate → Backend REST Controller → Service → Repository → MySQL`.

**T: Bagaimana frontend menampilkan pesan error dari backend?**
J: Saat backend mengembalikan 4xx, `RestTemplate` melempar `HttpClientErrorException`.
`ApiErrorParser` membaca body JSON `ApiError` dan mengambil `message` + `errors`,
lalu API client membungkusnya menjadi `ApiClientException`. Web controller menangkap
exception itu dan menaruhnya di `BindingResult` (error global form) atau flash
attribute `error` untuk ditampilkan sebagai alert Bootstrap.

**T: Mengapa ada validasi di frontend dan backend?**
J: Validasi frontend (`*Form` + `@Valid`) memberi umpan balik cepat di halaman.
Validasi backend (`*Request` + `@Valid`) tetap wajib karena API bisa dipanggil
langsung dari Postman sehingga tidak boleh percaya begitu saja pada input.

**T: Bagaimana nomor transaksi otomatis dibuat?**
J: Prefix berisi tanggal hari ini, misal `SVY-20261217-`. Service mencari nomor
terakhir hari itu dengan `findTopByNomorPenyewaanStartingWithOrderByNomorPenyewaanDesc(prefix)`,
mengambil angka urut terakhir + 1, lalu memformat 4 digit (`%04d`). Contoh hasil:
`SVY-20261217-0001`, `SVY-20261217-0002`, dst.

**T: Bagaimana total harga dihitung?**
J: `ChronoUnit.DAYS.between(tanggalSewa, tanggalRencanaKembali)` dikali `hargaSewa`
mobil memakai `BigDecimal` (aman untuk uang). Frontend hanya menampilkan estimasi,
nilai final selalu dihitung ulang di backend.

**T: Apa fungsi `@Transactional`?**
J: Menjalankan method dalam satu transaksi database; jika terjadi exception,
semua perubahan di-rollback. Penting pada transaksi penyewaan: insert penyewaan +
update status mobil harus berhasil bersama. `readOnly = true` dipakai untuk method baca.

**T: Mengapa status mobil memakai enum `@Enumerated(EnumType.STRING)`?**
J: Agar database menyimpan nama status yang mudah dibaca (`TERSEDIA`, `DISEWA`,
`PERAWATAN`) dan aman jika urutan enum berubah, dibanding menyimpan angka ordinal.

**T: Apa bedanya `@ManyToOne` dan `@OneToOne` di sini?**
J: `Penyewaan` → `Mobil/Pelanggan/Karyawan` adalah `@ManyToOne` karena satu mobil
bisa disewa berkali-kali. `Pengembalian` → `Penyewaan` adalah `@OneToOne` dengan
`unique = true` pada `idPenyewaan`, karena satu penyewaan hanya punya satu pengembalian.

**T: Apa fungsi `@RestControllerAdvice`?**
J: Menangani exception dari semua REST controller di satu tempat
(`GlobalExceptionHandler`), sehingga setiap error dikembalikan dalam format JSON
`ApiError` yang konsisten beserta HTTP status yang tepat (400/404/409/500).

**T: Apa itu `open-in-view=false`?**
J: Mematikan sesi Hibernate di view layer. Semua relasi lazy harus sudah diakses di
dalam `@Transactional` service saat mengubah entity menjadi DTO — ini praktik yang lebih
disarankan agar tidak ada query tak terduga saat rendering.

**T: Apa fungsi `DataInitializer`?**
J: `CommandLineRunner` yang berjalan sekali setelah aplikasi start; jika tabel mobil
masih kosong, ia membuat data contoh untuk demo. Pembuatan transaksi contoh sengaja
memakai service agar aturan bisnis (nomor otomatis, perubahan status mobil) tetap berjalan.

**T: Apa itu `RestTemplateBuilder` dan timeout?**
J: Builder dari Spring Boot untuk membuat `RestTemplate` dengan konfigurasi
`rootUri`, `connectTimeout` 5 detik, dan `readTimeout` 15 detik agar request tidak
menggantung selamanya bila server bermasalah.

**T: Bagaimana jika dua orang menyewa mobil yang sama bersamaan?**
J: Service mengecek status mobil di dalam transaksi sebelum menyimpan. Untuk aplikasi
UAS ini pengecekan sudah memadai; di sistem produksi bisa ditambah *optimistic locking*
(`@Version`) atau constraint agar lebih ketat.

**T: Apa yang terjadi jika pengembalian dihapus?**
J: Data pengembalian dihapus dan status mobil dikembalikan menjadi DISEWA karena
transaksi sewanya dianggap masih berjalan. Jika penyewaan kemudian dihapus (dibatalkan),
status mobil menjadi TERSEDIA.

**T: Keamanan login tidak ada?**
J: Sesuai lingkup soal UAS yang fokus pada CRUD, validasi, relasi, dan integrasi
RestTemplate. Pengembangan lanjutan dapat menambahkan Spring Security.

---

## 12. Troubleshooting

| Gejala | Penyebab & solusi |
|---|---|
| `Access denied for user 'root'@'localhost'` | Password MySQL di `application.properties` salah. Ganti `spring.datasource.password`. |
| `Communications link failure` | MySQL belum berjalan. Jalankan MySQL (`brew services start mysql` di macOS). |
| `Unknown column 'hargaSewa'` / tabel bentrok | Ada tabel lama dengan nama sama (misal `mobil` huruf kecil dari project lama). Hapus/rename tabel lama tersebut, lalu jalankan ulang. |
| `Port 8080 was already in use` | Hentikan aplikasi lain di port 8080 atau ganti `server.port` di `application.properties`. |
| `invalid target release: 21` saat build | Maven/Eclipse memakai JDK selain 21. Set `JAVA_HOME` ke JDK 21 atau ubah JRE System Library project di Eclipse. |
| Halaman error "Gagal mengambil data ... Pastikan server berjalan" | Aplikasi backend belum siap atau `server.port` diubah; pastikan aplikasi berjalan di port yang sama dengan `server.port`. |

---

## 13. Checklist Kesesuaian UAS

- [x] Java 21 + Spring Boot + Maven, group `com.rentalmobil`, artifact `rental-mobil`.
- [x] MySQL `db_rental_mobil` dengan 5 tabel: 3 master (`Mobil`, `Pelanggan`, `Karyawan`) + 2 transaksi (`Penyewaan`, `Pengembalian`).
- [x] Relasi JPA: `@ManyToOne` (Penyewaan → Mobil/Pelanggan/Karyawan) dan `@OneToOne` (Pengembalian → Penyewaan).
- [x] Arsitektur backend: entity, repository, service, controller, dto, exception, config.
- [x] REST API CRUD lengkap (GET, GET by ID, POST, PUT, DELETE) untuk kelima tabel.
- [x] Validasi input, HTTP status sesuai, penanganan error JSON (`ApiError`).
- [x] Nomor transaksi otomatis (`SVY-...`, `PGB-...`), total harga otomatis.
- [x] Aturan status mobil: hanya TERSEDIA yang bisa disewa, DISEWA saat tersewa, TERSEDIA/PERAWATAN setelah pengembalian.
- [x] Frontend Thymeleaf + Bootstrap 5 dengan sidebar 6 menu, tabel, form tambah/edit, tombol hapus + modal konfirmasi, notifikasi, validasi form.
- [x] Dashboard dengan ringkasan mobil/pelanggan/penyewaan/pengembalian.
- [x] Dropdown relasi pada form transaksi (bukan input ID manual).
- [x] Integrasi wajib `RestTemplate` (GET, POST, PUT, DELETE) dengan alur Thymeleaf → Frontend Controller → RestTemplate → Backend REST Controller → Service → Repository → MySQL.
- [x] Struktur folder rapi: backend & frontend dipisah, templates per modul, static CSS/JS.
- [x] Siap diuji di Postman (koleksi + dokumentasi endpoint) dan dijalankan lewat Eclipse.
- [x] Data contoh untuk demo presentasi.
