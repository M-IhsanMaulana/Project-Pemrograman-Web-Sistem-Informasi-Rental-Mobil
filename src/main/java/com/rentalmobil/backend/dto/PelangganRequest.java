package com.rentalmobil.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * DTO untuk menerima data pelanggan dari REST API.
 */
public class PelangganRequest {

    @NotBlank(message = "Nama pelanggan wajib diisi")
    @Size(max = 100, message = "Nama pelanggan maksimal 100 karakter")
    private String namaPelanggan;

    @NotBlank(message = "Alamat wajib diisi")
    @Size(max = 255, message = "Alamat maksimal 255 karakter")
    private String alamat;

    @NotBlank(message = "Nomor telepon wajib diisi")
    @Pattern(regexp = "^[0-9+\\-\\s]{8,20}$", message = "Nomor telepon harus 8-20 digit (boleh diawali +, spasi, atau -)")
    private String noTelepon;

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
