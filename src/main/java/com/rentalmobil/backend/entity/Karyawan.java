package com.rentalmobil.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entity untuk tabel master data Karyawan.
 */
@Entity
@Table(name = "Karyawan")
public class Karyawan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idKaryawan")
    private Long idKaryawan;

    @Column(name = "namaKaryawan", nullable = false, length = 100)
    private String namaKaryawan;

    @Column(name = "jabatan", nullable = false, length = 50)
    private String jabatan;

    @Column(name = "noTelepon", nullable = false, length = 20)
    private String noTelepon;

    public Karyawan() {
    }

    public Karyawan(String namaKaryawan, String jabatan, String noTelepon) {
        this.namaKaryawan = namaKaryawan;
        this.jabatan = jabatan;
        this.noTelepon = noTelepon;
    }

    public Long getIdKaryawan() {
        return idKaryawan;
    }

    public void setIdKaryawan(Long idKaryawan) {
        this.idKaryawan = idKaryawan;
    }

    public String getNamaKaryawan() {
        return namaKaryawan;
    }

    public void setNamaKaryawan(String namaKaryawan) {
        this.namaKaryawan = namaKaryawan;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }
}
