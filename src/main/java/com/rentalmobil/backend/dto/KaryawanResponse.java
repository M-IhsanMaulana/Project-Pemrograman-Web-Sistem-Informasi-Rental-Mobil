package com.rentalmobil.backend.dto;

import com.rentalmobil.backend.entity.Karyawan;

public class KaryawanResponse {

    private Long idKaryawan;
    private String namaKaryawan;
    private String jabatan;
    private String noTelepon;

    public KaryawanResponse() {
    }

    public static KaryawanResponse from(Karyawan karyawan) {
        KaryawanResponse dto = new KaryawanResponse();
        dto.idKaryawan = karyawan.getIdKaryawan();
        dto.namaKaryawan = karyawan.getNamaKaryawan();
        dto.jabatan = karyawan.getJabatan();
        dto.noTelepon = karyawan.getNoTelepon();
        return dto;
    }

    public Long getIdKaryawan() {
        return idKaryawan;
    }

    public String getNamaKaryawan() {
        return namaKaryawan;
    }

    public String getJabatan() {
        return jabatan;
    }

    public String getNoTelepon() {
        return noTelepon;
    }
}
