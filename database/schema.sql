-- =====================================================================
-- SISTEM INFORMASI RENTAL MOBIL
-- Skema Database MySQL: db_rental_mobil
--
-- Catatan:
-- - Aplikasi sudah membuat tabel otomatis lewat Hibernate
--   (spring.jpa.hibernate.ddl-auto=update).
-- - File ini disediakan untuk dokumentasi ERD dan backup struktur.
--   Bisa dijalankan manual jika ingin membuat database dari nol.
-- - Nama tabel & kolom sengaja memakai camelCase (idMobil, namaMobil,
--   nomorPolisi, ...) agar sama persis dengan rancangan di soal UAS.
-- =====================================================================

CREATE DATABASE IF NOT EXISTS db_rental_mobil
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE db_rental_mobil;

-- ---------------------------------------------------------------------
-- 1. MASTER DATA: Mobil
-- ---------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Mobil (
    idMobil      BIGINT       NOT NULL AUTO_INCREMENT,
    namaMobil    VARCHAR(100) NOT NULL,
    nomorPolisi  VARCHAR(15)  NOT NULL,
    merk         VARCHAR(50)  NOT NULL,
    tahun        INT          NOT NULL,
    hargaSewa    DECIMAL(15,2) NOT NULL,
    status       VARCHAR(20)  NOT NULL DEFAULT 'TERSEDIA',
    PRIMARY KEY (idMobil),
    UNIQUE KEY uk_mobil_nomor_polisi (nomorPolisi),
    CONSTRAINT chk_mobil_status CHECK (status IN ('TERSEDIA', 'DISEWA', 'PERAWATAN'))
) ENGINE = InnoDB;

-- ---------------------------------------------------------------------
-- 2. MASTER DATA: Pelanggan
-- ---------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Pelanggan (
    idPelanggan   BIGINT       NOT NULL AUTO_INCREMENT,
    namaPelanggan VARCHAR(100) NOT NULL,
    alamat        VARCHAR(255) NOT NULL,
    noTelepon     VARCHAR(20)  NOT NULL,
    PRIMARY KEY (idPelanggan)
) ENGINE = InnoDB;

-- ---------------------------------------------------------------------
-- 3. MASTER DATA: Karyawan
-- ---------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Karyawan (
    idKaryawan   BIGINT       NOT NULL AUTO_INCREMENT,
    namaKaryawan VARCHAR(100) NOT NULL,
    jabatan      VARCHAR(50)  NOT NULL,
    noTelepon    VARCHAR(20)  NOT NULL,
    PRIMARY KEY (idKaryawan)
) ENGINE = InnoDB;

-- ---------------------------------------------------------------------
-- 4. TRANSAKSI: Penyewaan
--    Relasi: ManyToOne ke Mobil, Pelanggan, Karyawan
-- ---------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Penyewaan (
    idPenyewaan           BIGINT       NOT NULL AUTO_INCREMENT,
    nomorPenyewaan        VARCHAR(30)  NOT NULL,
    tanggalSewa           DATE         NOT NULL,
    tanggalRencanaKembali DATE         NOT NULL,
    totalHarga            DECIMAL(15,2) NOT NULL,
    idMobil               BIGINT       NOT NULL,
    idPelanggan           BIGINT       NOT NULL,
    idKaryawan            BIGINT       NOT NULL,
    PRIMARY KEY (idPenyewaan),
    UNIQUE KEY uk_penyewaan_nomor (nomorPenyewaan),
    KEY idx_penyewaan_mobil (idMobil),
    KEY idx_penyewaan_pelanggan (idPelanggan),
    KEY idx_penyewaan_karyawan (idKaryawan),
    CONSTRAINT fk_penyewaan_mobil
        FOREIGN KEY (idMobil) REFERENCES Mobil (idMobil),
    CONSTRAINT fk_penyewaan_pelanggan
        FOREIGN KEY (idPelanggan) REFERENCES Pelanggan (idPelanggan),
    CONSTRAINT fk_penyewaan_karyawan
        FOREIGN KEY (idKaryawan) REFERENCES Karyawan (idKaryawan)
) ENGINE = InnoDB;

-- ---------------------------------------------------------------------
-- 5. TRANSAKSI: Pengembalian
--    Relasi: OneToOne ke Penyewaan
-- ---------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Pengembalian (
    idPengembalian   BIGINT      NOT NULL AUTO_INCREMENT,
    nomorPengembalian VARCHAR(30) NOT NULL,
    tanggalKembali   DATE        NOT NULL,
    kondisiMobil     VARCHAR(20) NOT NULL,
    idPenyewaan      BIGINT      NOT NULL,
    PRIMARY KEY (idPengembalian),
    UNIQUE KEY uk_pengembalian_nomor (nomorPengembalian),
    UNIQUE KEY uk_pengembalian_penyewaan (idPenyewaan),
    CONSTRAINT fk_pengembalian_penyewaan
        FOREIGN KEY (idPenyewaan) REFERENCES Penyewaan (idPenyewaan),
    CONSTRAINT chk_pengembalian_kondisi
        CHECK (kondisiMobil IN ('BAIK', 'RUSAK_RINGAN', 'RUSAK_BERAT'))
) ENGINE = InnoDB;

-- =====================================================================
-- CATATAN RELASI (ERD)
--
-- Mobil (1) -----< (N) Penyewaan
-- Pelanggan (1) -< (N) Penyewaan
-- Karyawan (1) --< (N) Penyewaan
-- Penyewaan (1) - (1) Pengembalian
--
-- Satu mobil / pelanggan / karyawan dapat terlibat di banyak penyewaan,
-- sedangkan satu penyewaan hanya memiliki maksimal satu pengembalian.
-- =====================================================================
