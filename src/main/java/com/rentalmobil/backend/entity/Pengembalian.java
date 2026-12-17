package com.rentalmobil.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

/**
 * Entity untuk tabel transaksi Pengembalian.
 *
 * Relasi:
 * - OneToOne ke Penyewaan (satu transaksi penyewaan hanya punya satu pengembalian).
 */
@Entity
@Table(name = "Pengembalian")
public class Pengembalian {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPengembalian")
    private Long idPengembalian;

    @Column(name = "nomorPengembalian", nullable = false, unique = true, length = 30)
    private String nomorPengembalian;

    @Column(name = "tanggalKembali", nullable = false)
    private LocalDate tanggalKembali;

    @Enumerated(EnumType.STRING)
    @Column(name = "kondisiMobil", nullable = false, length = 20)
    private KondisiMobil kondisiMobil;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idPenyewaan", nullable = false, unique = true)
    private Penyewaan penyewaan;

    public Pengembalian() {
    }

    public Long getIdPengembalian() {
        return idPengembalian;
    }

    public void setIdPengembalian(Long idPengembalian) {
        this.idPengembalian = idPengembalian;
    }

    public String getNomorPengembalian() {
        return nomorPengembalian;
    }

    public void setNomorPengembalian(String nomorPengembalian) {
        this.nomorPengembalian = nomorPengembalian;
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    public void setTanggalKembali(LocalDate tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    public KondisiMobil getKondisiMobil() {
        return kondisiMobil;
    }

    public void setKondisiMobil(KondisiMobil kondisiMobil) {
        this.kondisiMobil = kondisiMobil;
    }

    public Penyewaan getPenyewaan() {
        return penyewaan;
    }

    public void setPenyewaan(Penyewaan penyewaan) {
        this.penyewaan = penyewaan;
    }
}
