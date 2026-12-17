# Sistem Informasi Rental Mobil Berbasis Web

Project Ujian Akhir Semester (UAS) **Pemrograman Java Web dan Enterprise**.

Aplikasi web untuk mengelola penyewaan mobil, mulai dari data mobil, pelanggan, karyawan, transaksi penyewaan, hingga transaksi pengembalian mobil.

## Informasi Project

| Item | Keterangan |
|---|---|
| Nama aplikasi | Sistem Informasi Rental Mobil |
| Group Maven | `com.rentalmobil` |
| Artifact | `rental-mobil` |
| Package utama | `com.rentalmobil` |
| Database | `db_rental_mobil` (MySQL) |
| Java | 21 |
| Spring Boot | 3.5.16 |
| Frontend | Thymeleaf + Bootstrap 5.3.3 + Bootstrap Icons 1.11.3 |
| Integrasi | `RestTemplate` (GET, POST, PUT, DELETE) |
| Port aplikasi | `8081` |

> **Prinsip arsitektur:** Frontend tidak pernah mengakses database secara langsung. Semua data diambil dan dikirim melalui REST API backend menggunakan `RestTemplate`.

```text
Thymeleaf
    ↓
Frontend Controller
    ↓
RestTemplate
    ↓
Backend REST Controller
    ↓
Service
    ↓
Repository (Spring Data JPA)
    ↓
MySQL (db_rental_mobil)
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
11. [Persiapan Tanya Jawab Dosen](#11-penjelasan-kode-untuk-persiapan-tanya-jawab-dosen)
12. [Troubleshooting](#12-troubleshooting)
13. [Checklist Kesesuaian UAS](#13-checklist-kesesuaian-uas)

---

## 1. Fitur Aplikasi

### Dashboard
Menampilkan ringkasan informasi aplikasi, meliputi:
- Total mobil.
- Jumlah mobil tersedia.
- Jumlah mobil disewa.
- Jumlah mobil dalam perawatan.
- Total pelanggan.
- Total penyewaan.
- Total pengembalian.
- Total pendapatan.
- Lima transaksi penyewaan terbaru.

### Master Data (CRUD Lengkap)

- **Data Mobil:** nama mobil, nomor polisi unik, merek, tahun, harga sewa, dan status.
- **Data Pelanggan:** nama pelanggan, alamat, dan nomor telepon.
- **Data Karyawan:** nama karyawan, jabatan, dan nomor telepon.

### Transaksi

- **Penyewaan Mobil**
  - Memilih mobil, pelanggan, dan karyawan melalui dropdown.
  - Nomor penyewaan dibuat otomatis.
  - Total harga dihitung otomatis.
  - Status mobil berubah menjadi `DISEWA` setelah transaksi berhasil.

- **Pengembalian Mobil**
  - Memilih transaksi penyewaan yang belum dikembalikan melalui dropdown.
  - Nomor pengembalian dibuat otomatis.
  - Kondisi mobil menentukan status mobil setelah dikembalikan, yaitu `TERSEDIA` atau `PERAWATAN`.

- **Detail Penyewaan**
  - Menampilkan informasi transaksi, relasi data, dan status pengembalian.

### REST API
Menyediakan REST API untuk lima tabel utama dan dashboard, dilengkapi validasi input, HTTP status yang sesuai, serta format error JSON yang konsisten.

### Frontend
- Tampilan responsif.
- Sidebar dan topbar.
- Tabel data.
- Form tambah dan edit.
- Modal konfirmasi hapus.
- Notifikasi sukses dan gagal.
- Validasi form di sisi klien dan server.

### Data Contoh (Seed)
Data contoh dibuat otomatis saat aplikasi pertama kali dijalankan apabila tabel mobil masih kosong, sehingga aplikasi siap digunakan untuk demonstrasi.

---

## 2. Struktur Project

```text
rental-mobil
├── pom.xml
├── mvnw
├── mvnw.cmd
├── README.md
├── database/
│   └── schema.sql
├── docs/
│   ├── ERD.md
│   └── POSTMAN.md
├── postman/
│   └── Rental_Mobil_API.postman_collection.json
└── src/
    ├── main/
    │   ├── java/com/rentalmobil/
    │   │   ├── RentalMobilApplication.java
    │   │   ├── backend/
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
    │   │   │   │   ├── MobilRequest.java
    │   │   │   │   ├── MobilResponse.java
    │   │   │   │   ├── PelangganRequest.java
    │   │   │   │   ├── PelangganResponse.java
    │   │   │   │   ├── KaryawanRequest.java
    │   │   │   │   ├── KaryawanResponse.java
    │   │   │   │   ├── PenyewaanRequest.java
    │   │   │   │   ├── PenyewaanResponse.java
    │   │   │   │   ├── PengembalianRequest.java
    │   │   │   │   └── PengembalianResponse.java
    │   │   │   ├── entity/
    │   │   │   │   ├── Mobil.java
    │   │   │   │   ├── Pelanggan.java
    │   │   │   │   ├── Karyawan.java
    │   │   │   │   ├── Penyewaan.java
    │   │   │   │   ├── Pengembalian.java
    │   │   │   │   ├── StatusMobil.java
    │   │   │   │   └── KondisiMobil.java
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
    │   │   └── frontend/
    │   │       ├── client/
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
    │   │       ├── dto/
    │   │       │   ├── MobilForm.java
    │   │       │   ├── PelangganForm.java
    │   │       │   ├── KaryawanForm.java
    │   │       │   ├── PenyewaanForm.java
    │   │       │   └── PengembalianForm.java
    │   │       └── web/
    │   │           ├── DashboardWebController.java
    │   │           ├── MobilWebController.java
    │   │           ├── PelangganWebController.java
    │   │           ├── KaryawanWebController.java
    │   │           ├── PenyewaanWebController.java
    │   │           └── PengembalianWebController.java
    │   └── resources/
    │       ├── application.properties
    │       ├── messages.properties
    │       ├── static/
    │       │   ├── css/app.css
    │       │   └── js/app.js
    │       └── templates/
    │           ├── layout/base.html
    │           ├── dashboard.html
    │           ├── mobil/
    │           │   ├── list.html
    │           │   └── form.html
    │           ├── pelanggan/
    │           │   ├── list.html
    │           │   └── form.html
    │           ├── karyawan/
    │           │   ├── list.html
    │           │   └── form.html
    │           ├── penyewaan/
    │           │   ├── list.html
    │           │   ├── form.html
    │           │   └── detail.html
    │           └── pengembalian/
    │               ├── list.html
    │               └── form.html
    └── test/
        └── java/com/rentalmobil/
            └── RentalMobilApplicationTests.java
```

---

## 3. Cara Menjalankan Project

### 3.1 Prasyarat

| Software | Versi yang digunakan | Keterangan |
|---|---|---|
| JDK | Java 21 (Temurin) | Java Development Kit |
| Eclipse IDE | Eclipse IDE for Enterprise Java and Web Developers | Untuk membuka project |
| MySQL | 8.x / 9.x | Database di localhost:3306 |
| Maven | 3.9+ | Untuk menjalankan dan membangun project |

### 3.2 Menyiapkan Database MySQL

Aplikasi menggunakan database `db_rental_mobil`.

Database dapat dibuat otomatis melalui konfigurasi `createDatabaseIfNotExist=true`, sedangkan tabel dibuat oleh Hibernate melalui konfigurasi:

```properties
spring.jpa.hibernate.ddl-auto=update
```

Jika ingin membuat database secara manual, jalankan:

```bash
mysql -u root -p < database/schema.sql
```

Sesuaikan konfigurasi database pada file:

`src/main/resources/application.properties`

Contoh konfigurasi:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/db_rental_mobil?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

> **Penting:** Ganti `YOUR_MYSQL_PASSWORD` dengan password MySQL masing-masing. Jangan mengunggah password asli ke GitHub.

### 3.3 Menjalankan Melalui Eclipse IDE

1. Buka Eclipse.
2. Pilih **File → Import**.
3. Pilih **Maven → Existing Maven Projects**, lalu klik **Next**.
4. Klik **Browse**, pilih folder `rental-mobil`, lalu klik **Finish**.
5. Tunggu Maven mengunduh seluruh dependency.
6. Pastikan JDK 21 sudah terpasang melalui **Window → Preferences → Java → Installed JREs**.
7. Klik kanan project `rental-mobil`.
8. Pilih **Maven → Update Project** jika diperlukan.
9. Klik kanan project, lalu pilih **Run As → Spring Boot App**.
10. Tunggu sampai aplikasi berhasil dijalankan.

Jika berhasil, Console akan menampilkan log seperti:

```text
Started RentalMobilApplication in ... seconds
Data awal (seed) berhasil dibuat: ...
```

### 3.4 Menjalankan Melalui Terminal

Pastikan Java 21 sudah digunakan oleh terminal.

Pada macOS dengan Temurin 21:

```bash
cd ~/rental-mobil

export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home

mvn spring-boot:run
```

Jika ingin membangun project menjadi file JAR:

```bash
mvn clean package -DskipTests
```

Kemudian jalankan:

```bash
java -jar target/rental-mobil-1.0.0.jar
```

---

## 4. Cara Mengakses Aplikasi

Setelah aplikasi berhasil dijalankan, buka browser dan akses alamat berikut.

| Halaman | URL |
|---|---|
| Dashboard | http://localhost:8081/ |
| Data Mobil | http://localhost:8081/mobil |
| Tambah Mobil | http://localhost:8081/mobil/tambah |
| Data Pelanggan | http://localhost:8081/pelanggan |
| Data Karyawan | http://localhost:8081/karyawan |
| Data Penyewaan | http://localhost:8081/penyewaan |
| Tambah Penyewaan | http://localhost:8081/penyewaan/tambah |
| Data Pengembalian | http://localhost:8081/pengembalian |
| Catat Pengembalian | http://localhost:8081/pengembalian/tambah |
| REST API | http://localhost:8081/api/... |

### Data Contoh

Data contoh yang otomatis dibuat saat pertama kali aplikasi dijalankan:

- 6 mobil:
  - 4 mobil berstatus Tersedia.
  - 1 mobil berstatus Disewa: Honda HR-V.
  - 1 mobil berstatus Perawatan: Daihatsu Terios.
- 4 pelanggan.
- 3 karyawan.
- 2 transaksi penyewaan:
  - 1 transaksi masih aktif.
  - 1 transaksi sudah dikembalikan.
- 1 transaksi pengembalian dengan kondisi Baik.

Data seed hanya dibuat jika tabel `Mobil` masih kosong.

Untuk mengulang data dari awal, kosongkan database terlebih dahulu, kemudian jalankan kembali aplikasi.

---

## 5. Struktur Database dan ERD

Database yang digunakan adalah **`db_rental_mobil`**, dengan lima tabel utama yang terdiri dari tiga tabel master dan dua tabel transaksi.

Detail diagram ERD tersedia pada file [`docs/ERD.md`](docs/ERD.md).

### 5.1 Diagram ERD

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
        varchar status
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
        varchar kondisiMobil
        bigint idPenyewaan FK, UK
    }
```

### 5.2 Relasi Antar Tabel

| Relasi | Anotasi | Keterangan |
|---|---|---|
| Penyewaan → Mobil | `@ManyToOne` | Banyak transaksi penyewaan dapat menggunakan satu mobil pada waktu berbeda. |
| Penyewaan → Pelanggan | `@ManyToOne` | Satu pelanggan dapat memiliki banyak transaksi penyewaan. |
| Penyewaan → Karyawan | `@ManyToOne` | Satu karyawan dapat melayani banyak transaksi penyewaan. |
| Pengembalian → Penyewaan | `@OneToOne` | Satu transaksi penyewaan maksimal memiliki satu pengembalian. |

### 5.3 Pemetaan Nama Tabel dan Kolom

Konfigurasi berikut digunakan agar nama tabel dan kolom pada MySQL sama dengan nama entity:

```properties
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
```

Dengan konfigurasi tersebut, nama tabel dan kolom mengikuti rancangan seperti `Mobil`, `idMobil`, `namaMobil`, dan `nomorPolisi`.

---

## 6. Fungsi Setiap Package

### 6.1 Backend — `com.rentalmobil.backend`

| Package | Fungsi |
|---|---|
| `entity` | Kelas yang dipetakan ke tabel database menggunakan JPA, seperti `Mobil`, `Pelanggan`, `Karyawan`, `Penyewaan`, dan `Pengembalian`. Mengatur kolom, primary key, unique, serta relasi antar tabel. |
| `repository` | Interface turunan `JpaRepository` untuk operasi database seperti `save`, `findAll`, `findById`, `delete`, dan `count`, termasuk query turunan. |
| `service` | Menangani business logic, transaksi database dengan `@Transactional`, validasi aturan bisnis, nomor otomatis, total harga, serta konversi Entity dan DTO. |
| `controller` | REST Controller (`@RestController`) yang mendefinisikan endpoint `/api/...`, menerima request JSON, memanggil service, dan mengembalikan response JSON. |
| `dto` | Data Transfer Object untuk input API (`Request`), output API (`Response`), format error (`ApiError`), dan data dashboard. |
| `exception` | Menangani exception seperti `ResourceNotFoundException`, `BusinessException`, dan `GlobalExceptionHandler` untuk menghasilkan response error JSON. |
| `config` | Berisi `DataInitializer` yang mengisi data contoh ketika database masih kosong. |

### 6.2 Frontend — `com.rentalmobil.frontend`

| Package | Fungsi |
|---|---|
| `config` | Berisi `RestTemplateConfig` untuk membuat bean `RestTemplate`, mengatur root URI, dan timeout koneksi serta pembacaan. |
| `client` | Pembungkus `RestTemplate` untuk setiap resource, seperti `MobilApiClient`, `PelangganApiClient`, dan client lainnya. Menangani pemanggilan GET, POST, PUT, DELETE serta error API. |
| `dto` | Form-backing object untuk halaman Thymeleaf, seperti `MobilForm`, `PelangganForm`, dan form lainnya. Berisi validasi dan konversi data. |
| `web` | Controller halaman (`@Controller`) yang menerima request browser, memanggil API client, mengisi `Model`, dan mengembalikan halaman Thymeleaf. |

### 6.3 Resources

| Path | Fungsi |
|---|---|
| `templates/layout/base.html` | Fragment layout yang berisi head, sidebar, topbar, alert, modal, dan scripts. |
| `templates/` | Menyimpan halaman Thymeleaf untuk setiap fitur aplikasi. |
| `static/css/app.css` | Mengatur desain dashboard, sidebar, kartu statistik, tabel, badge, form, dan tampilan responsif. |
| `static/js/app.js` | Mengatur interaksi UI seperti toggle sidebar mobile, modal konfirmasi hapus, notifikasi, dan estimasi total harga. |
| `messages.properties` | Menyimpan pesan validasi tipe data form dalam Bahasa Indonesia. |

---

## 7. Alur Kerja CRUD

CRUD merupakan singkatan dari **Create, Read, Update, dan Delete**.

Contoh alur berikut menggunakan fitur Tambah Mobil. Pola yang sama digunakan pada master data lainnya.

### 7.1 Alur Tambah Mobil

1. User membuka `GET /mobil/tambah`.
2. `MobilWebController.formTambah()` mengirim `MobilForm` kosong ke template `mobil/form.html`.
3. User mengisi form dan menekan tombol **Simpan**.
4. Browser mengirim request `POST /mobil/simpan`.
5. `MobilWebController.simpan()` memvalidasi `MobilForm` menggunakan `@Valid`.
6. Jika valid, `form.toRequest()` mengubah data menjadi `MobilRequest`.
7. `mobilApiClient.create(request)` memanggil REST API menggunakan `RestTemplate.postForObject("/api/mobil", ...)`.
8. `MobilRestController.create()` menerima JSON dan memanggil `MobilService.create()`.
9. `MobilService` mengecek duplikasi nomor polisi dan menyimpan data melalui `MobilRepository.save()`.
10. Backend mengembalikan response `201 Created` beserta JSON data mobil.
11. Frontend menambahkan notifikasi sukses dan mengarahkan user kembali ke halaman `/mobil`.

Jika validasi gagal atau nomor polisi sudah digunakan, pesan error akan ditampilkan pada form.

### 7.2 Alur Edit Mobil

```text
GET /mobil/edit/{id}
        ↓
Mengambil data melalui GET /api/mobil/{id}
        ↓
User mengubah data
        ↓
POST /mobil/update
        ↓
PUT /api/mobil/{id}
        ↓
Redirect ke halaman daftar mobil
```

### 7.3 Alur Hapus Mobil

```text
User menekan tombol Hapus
        ↓
Modal konfirmasi ditampilkan
        ↓
User mengonfirmasi penghapusan
        ↓
POST /mobil/hapus/{id}
        ↓
DELETE /api/mobil/{id}
        ↓
Redirect dan notifikasi hasil
```

### 7.4 Ringkasan Operasi CRUD

| Operasi | Web (Thymeleaf) | REST API Backend | RestTemplate |
|---|---|---|---|
| List | `GET /{resource}` | `GET /api/{resource}` | `getForObject` |
| Detail/Edit form | `GET /{resource}/edit/{id}` | `GET /api/{resource}/{id}` | `getForObject` |
| Tambah | `POST /{resource}/simpan` | `POST /api/{resource}` | `postForObject` |
| Ubah | `POST /{resource}/update` | `PUT /api/{resource}/{id}` | `exchange` |
| Hapus | `POST /{resource}/hapus/{id}` | `DELETE /api/{resource}/{id}` | `delete` |

Keterangan: `{resource}` dapat berupa `mobil`, `pelanggan`, `karyawan`, `penyewaan`, atau `pengembalian`.

---

## 8. Alur Integrasi RestTemplate

Bagian ini menjelaskan salah satu inti persyaratan UAS, yaitu **frontend mengakses backend REST API menggunakan RestTemplate**.

### 8.1 Diagram Integrasi

```mermaid
sequenceDiagram
    participant B as Browser (Thymeleaf)
    participant W as Frontend Controller
    participant C as API Client (RestTemplate)
    participant R as Backend REST Controller
    participant S as Service
    participant DB as MySQL

    B->>W: GET /mobil
    W->>C: mobilApiClient.findAll()
    C->>R: GET /api/mobil
    R->>S: mobilService.findAll()
    S->>DB: SELECT * FROM Mobil
    DB-->>S: Hasil query
    S-->>R: List MobilResponse
    R-->>C: JSON array (HTTP 200)
    C-->>W: List MobilResponse
    W-->>B: Render mobil/list.html
```

### 8.2 Konfigurasi RestTemplate

File konfigurasi:

`frontend/config/RestTemplateConfig.java`

Contoh konfigurasi:

```java
@Bean
public RestTemplate restTemplate(
        RestTemplateBuilder builder,
        @Value("${server.port:8081}") int port) {

    return builder
            .rootUri("http://localhost:" + port)
            .connectTimeout(Duration.ofSeconds(5))
            .readTimeout(Duration.ofSeconds(15))
            .build();
}
```

Backend dan frontend berjalan dalam satu proses Spring Boot. `RestTemplate` digunakan untuk memanggil REST API melalui HTTP pada port aplikasi yang sama, yaitu `8081`.

Dengan konfigurasi tersebut, pemanggilan API menggunakan alamat seperti:

```text
http://localhost:8081/api/mobil
```

### 8.3 Implementasi GET, POST, PUT, dan DELETE

Contoh pemanggilan API dari `frontend/client/MobilApiClient.java`:

**GET — Mengambil seluruh data mobil**

```java
MobilResponse[] result =
        restTemplate.getForObject(
                "/api/mobil",
                MobilResponse[].class
        );
```

**GET — Mengambil data berdasarkan ID**

```java
restTemplate.getForObject(
        "/api/mobil/{id}",
        MobilResponse.class,
        id
);
```

**POST — Menambahkan data mobil**

```java
restTemplate.postForObject(
        "/api/mobil",
        request,
        MobilResponse.class
);
```

**PUT — Mengubah data mobil**

```java
restTemplate.exchange(
        "/api/mobil/{id}",
        HttpMethod.PUT,
        new HttpEntity<>(request),
        MobilResponse.class,
        id
);
```

**DELETE — Menghapus data mobil**

```java
restTemplate.delete("/api/mobil/{id}", id);
```

### 8.4 Penanganan Error

Pemanggilan API ditangani menggunakan `try-catch` terhadap `RestClientException`.

Jika backend mengembalikan error, `ApiErrorParser` membaca response JSON `ApiError`, kemudian API client mengubahnya menjadi `ApiClientException`.

Dengan begitu, frontend dapat menampilkan pesan error yang lebih mudah dipahami oleh pengguna.

### 8.5 Bukti Alur Integrasi

Seluruh aksi pada UI, seperti menyimpan, mengedit, menghapus master data, membuat penyewaan, mencatat pengembalian, dan mengambil data dashboard, menggunakan `RestTemplate`.

Frontend controller tidak mengakses `Repository` atau `Service` backend secara langsung.

---

## 9. Aturan Bisnis Transaksi

Aturan bisnis digunakan untuk menjaga agar proses penyewaan dan pengembalian berjalan sesuai ketentuan aplikasi.

| No. | Aturan | Lokasi Kode |
|---|---|---|
| 1 | Nomor penyewaan dibuat otomatis dengan format `SVY-yyyyMMdd-0001`. | `PenyewaanService.generateNomor()` |
| 2 | Nomor pengembalian dibuat otomatis dengan format `PGB-yyyyMMdd-0001`. | `PengembalianService.generateNomor()` |
| 3 | Total harga dihitung otomatis berdasarkan harga sewa dikalikan jumlah hari. | `PenyewaanService.hitungTotal()` |
| 4 | Tanggal rencana kembali harus setelah tanggal sewa. | `PenyewaanService.validateTanggal()` |
| 5 | Mobil hanya dapat disewa jika statusnya `TERSEDIA`. | `PenyewaanService.ensureMobilTersedia()` |
| 6 | Setelah penyewaan berhasil, status mobil berubah menjadi `DISEWA`. | `PenyewaanService.create()` |
| 7 | Satu transaksi penyewaan hanya boleh memiliki satu pengembalian. | `PengembalianService.create()` |
| 8 | Tanggal kembali tidak boleh sebelum tanggal sewa. | `PengembalianService.validateTanggal()` |
| 9 | Kondisi `BAIK` membuat status mobil menjadi `TERSEDIA`, sedangkan `RUSAK_RINGAN` atau `RUSAK_BERAT` membuat status menjadi `PERAWATAN`. | `PengembalianService.perbaruiStatusMobil()` |
| 10 | Menghapus pengembalian membuat status mobil kembali menjadi `DISEWA`. | `PengembalianService.delete()` |
| 11 | Menghapus penyewaan yang belum memiliki pengembalian membuat status mobil kembali menjadi `TERSEDIA`. | `PenyewaanService.delete()` |
| 12 | Penyewaan yang sudah dikembalikan tidak dapat diubah atau dihapus. | `PenyewaanService.update()` dan `delete()` |
| 13 | Mobil berstatus `DISEWA` tidak dapat dihapus atau diubah statusnya secara manual. | `MobilService.update()` dan `delete()` |
| 14 | Jika mobil pada transaksi penyewaan diganti, mobil lama kembali menjadi `TERSEDIA` dan mobil baru menjadi `DISEWA`, dengan syarat mobil baru tersedia. | `PenyewaanService.update()` |
| 15 | Nomor polisi bersifat unik, tidak peka huruf besar/kecil, dan disimpan dalam format uppercase. | `MobilService.create()` dan `update()` |
| 16 | Master data yang memiliki riwayat penyewaan tidak dapat dihapus. | `MobilService`, `PelangganService`, dan `KaryawanService` |

Pelanggaran aturan bisnis menghasilkan `BusinessException` dengan HTTP status **409 Conflict** dan response `ApiError` berisi pesan yang menjelaskan kesalahan.

---

## 10. Daftar Endpoint dan Pengujian Postman

Dokumentasi lengkap mengenai contoh request, response, dan status code tersedia pada file [`docs/POSTMAN.md`](docs/POSTMAN.md).

Koleksi Postman siap impor tersedia pada:

[`postman/Rental_Mobil_API.postman_collection.json`](postman/Rental_Mobil_API.postman_collection.json)

### 10.1 Ringkasan Endpoint

| Method | URL | Fungsi | Status Sukses |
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

### 10.2 Status Error Umum

| HTTP Status | Keterangan |
|---|---|
| 400 Bad Request | Validasi atau format input salah. |
| 404 Not Found | Data yang dicari tidak ditemukan. |
| 409 Conflict | Terjadi pelanggaran aturan bisnis, seperti mobil tidak tersedia, data duplikat, atau data masih direferensikan. |

### 10.3 Cara Menguji Menggunakan Postman

1. Buka aplikasi Postman.
2. Pilih menu **Import**.
3. Pilih file `postman/Rental_Mobil_API.postman_collection.json`.
4. Pastikan aplikasi berjalan pada alamat `http://localhost:8081`.
5. Pastikan variabel koleksi `baseUrl` menggunakan alamat berikut:

   ```text
   http://localhost:8081
   ```

6. Buka menu **Collections → Rental Mobil - UAS → Run**.
7. Klik **Run** untuk menjalankan seluruh rangkaian pengujian.
8. Pengujian dapat dilakukan satu per satu sesuai urutan folder.

Collection Runner menjalankan alur CRUD untuk tiga master data dan dua transaksi. Request saling terhubung menggunakan variabel seperti `mobilId`, `pelangganId`, `karyawanId`, `penyewaanId`, dan `pengembalianId`.

---

## 11. Penjelasan Kode untuk Persiapan Tanya Jawab Dosen

Bagian ini berisi beberapa pertanyaan yang dapat digunakan untuk memahami struktur dan cara kerja aplikasi.

### 1. Mengapa menggunakan DTO, bukan langsung Entity?

DTO digunakan agar entity JPA tidak diekspos secara langsung ke luar aplikasi. Entity memiliki relasi lazy-loading yang dapat memicu masalah serialisasi atau perulangan JSON.

Selain itu, data yang boleh diisi pengguna berbeda dengan data yang dihitung oleh sistem. Contohnya, `totalHarga` dan `nomorPenyewaan` dihitung otomatis sehingga tidak perlu dimasukkan melalui `PenyewaanRequest`.

### 2. Apa perbedaan `@RestController` dan `@Controller`?

`@RestController` digunakan pada backend karena mengembalikan data dalam bentuk JSON untuk endpoint `/api/...`.

Sementara itu, `@Controller` digunakan pada frontend karena bertugas mengembalikan halaman HTML melalui template Thymeleaf.

### 3. Bagaimana RestTemplate terhubung ke backend?

`RestTemplateConfig` membuat bean `RestTemplate` dengan `rootUri` yang mengarah ke `http://localhost:${server.port}`.

API client menggunakan bean tersebut untuk memanggil endpoint backend.

- GET menggunakan `getForObject`.
- POST menggunakan `postForObject`.
- PUT menggunakan `exchange`.
- DELETE menggunakan `delete`.

Alur komunikasinya adalah:

```text
Thymeleaf
   ↓
Frontend Controller
   ↓
RestTemplate
   ↓
Backend REST Controller
   ↓
Service
   ↓
Repository
   ↓
MySQL
```

### 4. Bagaimana frontend menampilkan pesan error dari backend?

Ketika backend mengembalikan status error 4xx, `RestTemplate` akan menghasilkan exception HTTP.

`ApiErrorParser` membaca body JSON `ApiError`, kemudian API client membungkusnya menjadi `ApiClientException`.

Web controller menangkap exception tersebut dan menampilkan pesan error melalui `BindingResult` atau flash attribute.

### 5. Mengapa ada validasi di frontend dan backend?

Validasi frontend memberikan umpan balik lebih cepat kepada pengguna saat mengisi form.

Validasi backend tetap diperlukan karena REST API dapat dipanggil secara langsung melalui Postman atau aplikasi lain. Oleh karena itu, backend tidak boleh langsung mempercayai data yang dikirim pengguna.

### 6. Bagaimana nomor transaksi dibuat secara otomatis?

Nomor transaksi dibuat berdasarkan prefix dan tanggal saat ini.

Contoh format nomor penyewaan:

```text
SVY-20261217-0001
SVY-20261217-0002
```

Service mencari nomor terakhir pada tanggal tersebut, mengambil angka urut terakhir, menambahkannya satu, kemudian memformatnya menjadi empat digit.

Nomor pengembalian menggunakan prefix `PGB`.

### 7. Bagaimana total harga penyewaan dihitung?

Total harga dihitung berdasarkan harga sewa mobil dikalikan jumlah hari penyewaan.

Perhitungan jumlah hari menggunakan:

```java
ChronoUnit.DAYS.between(
    tanggalSewa,
    tanggalRencanaKembali
)
```

Hasilnya dikalikan dengan `hargaSewa` menggunakan `BigDecimal` agar perhitungan nilai uang lebih tepat.

Frontend hanya menampilkan estimasi. Nilai akhir tetap dihitung ulang oleh backend.

### 8. Apa fungsi `@Transactional`?

`@Transactional` digunakan untuk menjalankan beberapa operasi database dalam satu transaksi.

Jika terjadi kesalahan, perubahan yang sudah dilakukan dapat dibatalkan melalui rollback.

Contohnya pada penyewaan mobil, penyimpanan transaksi dan perubahan status mobil harus berhasil sebagai satu kesatuan.

`readOnly = true` digunakan pada method yang hanya membaca data.

### 9. Mengapa status mobil menggunakan enum `@Enumerated(EnumType.STRING)`?

Enum digunakan agar status mobil hanya memiliki pilihan yang sudah ditentukan.

Contohnya:

- `TERSEDIA`
- `DISEWA`
- `PERAWATAN`

Dengan `EnumType.STRING`, database menyimpan nama status dalam bentuk teks sehingga lebih mudah dibaca dan tidak bergantung pada urutan enum.

### 10. Apa perbedaan `@ManyToOne` dan `@OneToOne`?

`@ManyToOne` digunakan pada relasi penyewaan terhadap mobil, pelanggan, dan karyawan karena banyak transaksi dapat berhubungan dengan satu data master.

`@OneToOne` digunakan pada relasi pengembalian terhadap penyewaan karena satu transaksi penyewaan hanya boleh memiliki satu data pengembalian.

### 11. Apa fungsi `@RestControllerAdvice`?

`@RestControllerAdvice` digunakan untuk menangani exception dari REST controller secara terpusat.

Dalam project ini, `GlobalExceptionHandler` mengubah exception menjadi response JSON `ApiError` dengan HTTP status yang sesuai, seperti 400, 404, 409, atau 500.

### 12. Apa fungsi `open-in-view=false`?

Konfigurasi `open-in-view=false` menonaktifkan sesi Hibernate pada view layer.

Dengan demikian, relasi lazy harus sudah diakses saat proses service berlangsung, terutama ketika entity dikonversi menjadi DTO.

Hal ini membantu menghindari query database yang tidak terduga ketika halaman ditampilkan.

### 13. Apa fungsi `DataInitializer`?

`DataInitializer` merupakan implementasi `CommandLineRunner` yang digunakan untuk membuat data contoh setelah aplikasi berhasil dijalankan.

Jika tabel mobil masih kosong, sistem akan memasukkan data contoh untuk kebutuhan demonstrasi.

Pembuatan transaksi contoh dilakukan melalui service agar aturan bisnis tetap dijalankan.

### 14. Apa fungsi `RestTemplateBuilder` dan timeout?

`RestTemplateBuilder` digunakan untuk membuat dan mengonfigurasi objek `RestTemplate`.

Dalam project ini, konfigurasi mencakup:

- `rootUri`: alamat dasar REST API.
- `connectTimeout`: batas waktu koneksi selama 5 detik.
- `readTimeout`: batas waktu membaca response selama 15 detik.

Timeout membantu mencegah request menunggu terlalu lama ketika server mengalami masalah.

### 15. Bagaimana jika dua orang menyewa mobil yang sama secara bersamaan?

Service melakukan pengecekan status mobil sebelum transaksi disimpan.

Untuk kebutuhan project UAS, pengecekan tersebut digunakan untuk mencegah mobil yang tidak tersedia disewakan kembali.

Pada sistem produksi, mekanisme tambahan seperti optimistic locking menggunakan `@Version` atau constraint database dapat dipertimbangkan untuk menangani kondisi bersamaan dengan lebih ketat.

### 16. Apa yang terjadi jika pengembalian dihapus?

Data pengembalian akan dihapus dan status mobil dikembalikan menjadi `DISEWA`, karena transaksi penyewaan dianggap masih berjalan.

Jika transaksi penyewaan tersebut kemudian dihapus, status mobil akan dikembalikan menjadi `TERSEDIA`.

### 17. Mengapa aplikasi belum memiliki fitur login?

Fitur login belum termasuk dalam lingkup project UAS ini. Fokus aplikasi adalah CRUD, validasi, relasi database, transaksi, dan integrasi `RestTemplate`.

Pengembangan berikutnya dapat menambahkan autentikasi dan otorisasi menggunakan Spring Security.

---

## 12. Troubleshooting

| Gejala | Penyebab dan Solusi |
|---|---|
| `Access denied for user 'root'@'localhost'` | Username atau password MySQL salah. Periksa konfigurasi `spring.datasource.username` dan `spring.datasource.password`. |
| `Communications link failure` | MySQL belum berjalan. Jalankan layanan MySQL terlebih dahulu. Pada macOS dengan Homebrew, dapat menggunakan `brew services start mysql`. |
| `Unknown column 'hargaSewa'` atau tabel bentrok | Kemungkinan terdapat tabel lama dengan struktur berbeda. Periksa database dan tabel yang digunakan sebelum menjalankan ulang aplikasi. |
| `Port 8081 was already in use` | Port 8081 sedang digunakan aplikasi lain. Hentikan aplikasi tersebut atau ubah konfigurasi `server.port`. |
| `invalid target release: 21` | Maven atau Eclipse menggunakan JDK yang bukan versi 21. Atur `JAVA_HOME` dan JRE System Library ke JDK 21. |
| Gagal mengambil data dari API | Pastikan aplikasi berjalan dan nilai `server.port` sesuai dengan konfigurasi `RestTemplateConfig`. |
| Database tidak dapat ditemukan | Pastikan MySQL berjalan dan nama database `db_rental_mobil` sesuai konfigurasi. |

---

## 13. Checklist Kesesuaian UAS

Berikut daftar fitur dan komponen yang didokumentasikan dalam project:

- [x] Menggunakan Java 21, Spring Boot, dan Maven.
- [x] Group Maven `com.rentalmobil`.
- [x] Artifact Maven `rental-mobil`.
- [x] Menggunakan database MySQL `db_rental_mobil`.
- [x] Memiliki lima tabel utama: Mobil, Pelanggan, Karyawan, Penyewaan, dan Pengembalian.
- [x] Menggunakan relasi JPA `@ManyToOne` dan `@OneToOne`.
- [x] Memiliki struktur backend: entity, repository, service, controller, DTO, exception, dan config.
- [x] Menyediakan REST API CRUD untuk lima tabel.
- [x] Menggunakan validasi input dan HTTP status yang sesuai.
- [x] Menangani error menggunakan format JSON `ApiError`.
- [x] Membuat nomor transaksi secara otomatis.
- [x] Menghitung total harga penyewaan secara otomatis.
- [x] Mengatur perubahan status mobil berdasarkan transaksi penyewaan dan pengembalian.
- [x] Menggunakan frontend Thymeleaf dan Bootstrap 5.
- [x] Memiliki sidebar, tabel, form tambah/edit, modal konfirmasi, dan notifikasi.
- [x] Menggunakan dropdown untuk memilih relasi pada form transaksi.
- [x] Mengintegrasikan frontend dan backend menggunakan `RestTemplate`.
- [x] Memisahkan package backend dan frontend.
- [x] Menyediakan dokumentasi ERD dan endpoint API.
- [x] Menyediakan koleksi Postman untuk pengujian.
- [x] Menyediakan data contoh untuk kebutuhan demonstrasi.

---

**Project:** Sistem Informasi Rental Mobil Berbasis Web  
**Mata Kuliah:** Pemrograman Java Web dan Enterprise  
**Tujuan:** Memenuhi kebutuhan Ujian Akhir Semester (UAS).
