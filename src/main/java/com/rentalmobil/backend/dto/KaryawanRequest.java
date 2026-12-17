package com.rentalmobil.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * DTO untuk menerima data karyawan dari REST API.
 */
public class KaryawanRequest {

    @NotBlank(message = "Nama karyawan wajib diisi")
    @Size(max = 100, message = "Nama karyawan maksimal 100 karakter")
    private String namaKaryawan;

    @NotBlank(message = "Jabatan wajib diisi")
    @Size(max = 50, message = "Jabatan maksimal 50 karakter")
    private String jabatan;

    @NotBlank(message = "Nomor telepon wajib diisi")
    @Pattern(regexp = "^[0-9+\\-\\s]{8,20}$", message = "Nomor telepon harus 8-20 digit (boleh diawali +, spasi, atau -)")
    private String noTelepon;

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
