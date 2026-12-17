package com.rentalmobil.backend.dto;

import com.rentalmobil.backend.entity.Mobil;

import java.math.BigDecimal;

/**
 * DTO untuk mengirim data mobil ke frontend / Postman (response JSON).
 * Dipisahkan dari entity agar relasi JPA tidak ikut ter-serialisasi.
 */
public class MobilResponse {

    private Long idMobil;
    private String namaMobil;
    private String nomorPolisi;
    private String merk;
    private Integer tahun;
    private BigDecimal hargaSewa;
    private String status;
    private String statusLabel;

    public MobilResponse() {
    }

    public static MobilResponse from(Mobil mobil) {
        MobilResponse dto = new MobilResponse();
        dto.idMobil = mobil.getIdMobil();
        dto.namaMobil = mobil.getNamaMobil();
        dto.nomorPolisi = mobil.getNomorPolisi();
        dto.merk = mobil.getMerk();
        dto.tahun = mobil.getTahun();
        dto.hargaSewa = mobil.getHargaSewa();
        dto.status = mobil.getStatus().name();
        dto.statusLabel = mobil.getStatus().getLabel();
        return dto;
    }

    public Long getIdMobil() {
        return idMobil;
    }

    public String getNamaMobil() {
        return namaMobil;
    }

    public String getNomorPolisi() {
        return nomorPolisi;
    }

    public String getMerk() {
        return merk;
    }

    public Integer getTahun() {
        return tahun;
    }

    public BigDecimal getHargaSewa() {
        return hargaSewa;
    }

    public String getStatus() {
        return status;
    }

    public String getStatusLabel() {
        return statusLabel;
    }
}
