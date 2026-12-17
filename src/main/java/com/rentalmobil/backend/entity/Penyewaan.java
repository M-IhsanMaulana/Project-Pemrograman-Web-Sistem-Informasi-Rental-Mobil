package com.rentalmobil.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entity untuk tabel transaksi Penyewaan.
 *
 * Relasi:
 * - ManyToOne ke Mobil     (satu mobil bisa disewa berkali-kali)
 * - ManyToOne ke Pelanggan (satu pelanggan bisa menyewa berkali-kali)
 * - ManyToOne ke Karyawan  (satu karyawan melayani banyak penyewaan)
 */
@Entity
@Table(name = "Penyewaan")
public class Penyewaan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPenyewaan")
    private Long idPenyewaan;

    @Column(name = "nomorPenyewaan", nullable = false, unique = true, length = 30)
    private String nomorPenyewaan;

    @Column(name = "tanggalSewa", nullable = false)
    private LocalDate tanggalSewa;

    @Column(name = "tanggalRencanaKembali", nullable = false)
    private LocalDate tanggalRencanaKembali;

    @Column(name = "totalHarga", nullable = false, precision = 15, scale = 2)
    private BigDecimal totalHarga;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idMobil", nullable = false)
    private Mobil mobil;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idPelanggan", nullable = false)
    private Pelanggan pelanggan;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idKaryawan", nullable = false)
    private Karyawan karyawan;

    public Penyewaan() {
    }

    public Long getIdPenyewaan() {
        return idPenyewaan;
    }

    public void setIdPenyewaan(Long idPenyewaan) {
        this.idPenyewaan = idPenyewaan;
    }

    public String getNomorPenyewaan() {
        return nomorPenyewaan;
    }

    public void setNomorPenyewaan(String nomorPenyewaan) {
        this.nomorPenyewaan = nomorPenyewaan;
    }

    public LocalDate getTanggalSewa() {
        return tanggalSewa;
    }

    public void setTanggalSewa(LocalDate tanggalSewa) {
        this.tanggalSewa = tanggalSewa;
    }

    public LocalDate getTanggalRencanaKembali() {
        return tanggalRencanaKembali;
    }

    public void setTanggalRencanaKembali(LocalDate tanggalRencanaKembali) {
        this.tanggalRencanaKembali = tanggalRencanaKembali;
    }

    public BigDecimal getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(BigDecimal totalHarga) {
        this.totalHarga = totalHarga;
    }

    public Mobil getMobil() {
        return mobil;
    }

    public void setMobil(Mobil mobil) {
        this.mobil = mobil;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    public Karyawan getKaryawan() {
        return karyawan;
    }

    public void setKaryawan(Karyawan karyawan) {
        this.karyawan = karyawan;
    }
}
