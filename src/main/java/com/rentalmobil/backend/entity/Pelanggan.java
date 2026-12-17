package com.rentalmobil.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entity untuk tabel master data Pelanggan.
 */
@Entity
@Table(name = "Pelanggan")
public class Pelanggan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPelanggan")
    private Long idPelanggan;

    @Column(name = "namaPelanggan", nullable = false, length = 100)
    private String namaPelanggan;

    @Column(name = "alamat", nullable = false, length = 255)
    private String alamat;

    @Column(name = "noTelepon", nullable = false, length = 20)
    private String noTelepon;

    public Pelanggan() {
    }

    public Pelanggan(String namaPelanggan, String alamat, String noTelepon) {
        this.namaPelanggan = namaPelanggan;
        this.alamat = alamat;
        this.noTelepon = noTelepon;
    }

    public Long getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(Long idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }
}
