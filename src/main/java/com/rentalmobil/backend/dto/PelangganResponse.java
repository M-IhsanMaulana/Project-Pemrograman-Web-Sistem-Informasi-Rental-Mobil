package com.rentalmobil.backend.dto;

import com.rentalmobil.backend.entity.Pelanggan;

public class PelangganResponse {

    private Long idPelanggan;
    private String namaPelanggan;
    private String alamat;
    private String noTelepon;

    public PelangganResponse() {
    }

    public static PelangganResponse from(Pelanggan pelanggan) {
        PelangganResponse dto = new PelangganResponse();
        dto.idPelanggan = pelanggan.getIdPelanggan();
        dto.namaPelanggan = pelanggan.getNamaPelanggan();
        dto.alamat = pelanggan.getAlamat();
        dto.noTelepon = pelanggan.getNoTelepon();
        return dto;
    }

    public Long getIdPelanggan() {
        return idPelanggan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getNoTelepon() {
        return noTelepon;
    }
}
