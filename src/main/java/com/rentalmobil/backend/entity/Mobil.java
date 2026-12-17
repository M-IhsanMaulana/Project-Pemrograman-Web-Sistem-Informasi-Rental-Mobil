package com.rentalmobil.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

/**
 * Entity untuk tabel master data Mobil.
 */
@Entity
@Table(name = "Mobil")
public class Mobil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMobil")
    private Long idMobil;

    @Column(name = "namaMobil", nullable = false, length = 100)
    private String namaMobil;

    @Column(name = "nomorPolisi", nullable = false, unique = true, length = 15)
    private String nomorPolisi;

    @Column(name = "merk", nullable = false, length = 50)
    private String merk;

    @Column(name = "tahun", nullable = false)
    private Integer tahun;

    @Column(name = "hargaSewa", nullable = false, precision = 15, scale = 2)
    private BigDecimal hargaSewa;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusMobil status = StatusMobil.TERSEDIA;

    public Mobil() {
    }

    public Mobil(String namaMobil, String nomorPolisi, String merk,
                 Integer tahun, BigDecimal hargaSewa, StatusMobil status) {
        this.namaMobil = namaMobil;
        this.nomorPolisi = nomorPolisi;
        this.merk = merk;
        this.tahun = tahun;
        this.hargaSewa = hargaSewa;
        this.status = status;
    }

    public Long getIdMobil() {
        return idMobil;
    }

    public void setIdMobil(Long idMobil) {
        this.idMobil = idMobil;
    }

    public String getNamaMobil() {
        return namaMobil;
    }

    public void setNamaMobil(String namaMobil) {
        this.namaMobil = namaMobil;
    }

    public String getNomorPolisi() {
        return nomorPolisi;
    }

    public void setNomorPolisi(String nomorPolisi) {
        this.nomorPolisi = nomorPolisi;
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public Integer getTahun() {
        return tahun;
    }

    public void setTahun(Integer tahun) {
        this.tahun = tahun;
    }

    public BigDecimal getHargaSewa() {
        return hargaSewa;
    }

    public void setHargaSewa(BigDecimal hargaSewa) {
        this.hargaSewa = hargaSewa;
    }

    public StatusMobil getStatus() {
        return status;
    }

    public void setStatus(StatusMobil status) {
        this.status = status;
    }
}
