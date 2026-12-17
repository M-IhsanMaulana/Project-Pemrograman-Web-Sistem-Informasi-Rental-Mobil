package com.rentalmobil.backend.dto;

import com.rentalmobil.backend.entity.Pengembalian;

import java.time.LocalDate;

/**
 * DTO response transaksi pengembalian mobil.
 */
public class PengembalianResponse {

    private Long idPengembalian;
    private String nomorPengembalian;
    private LocalDate tanggalKembali;
    private String kondisiMobil;
    private String kondisiMobilLabel;
    private Long penyewaanId;
    private String nomorPenyewaan;
    private String namaPelanggan;
    private String namaMobil;
    private String nomorPolisi;

    public PengembalianResponse() {
    }

    public static PengembalianResponse from(Pengembalian pg) {
        PengembalianResponse dto = new PengembalianResponse();
        dto.idPengembalian = pg.getIdPengembalian();
        dto.nomorPengembalian = pg.getNomorPengembalian();
        dto.tanggalKembali = pg.getTanggalKembali();
        dto.kondisiMobil = pg.getKondisiMobil().name();
        dto.kondisiMobilLabel = pg.getKondisiMobil().getLabel();
        dto.penyewaanId = pg.getPenyewaan().getIdPenyewaan();
        dto.nomorPenyewaan = pg.getPenyewaan().getNomorPenyewaan();
        dto.namaPelanggan = pg.getPenyewaan().getPelanggan().getNamaPelanggan();
        dto.namaMobil = pg.getPenyewaan().getMobil().getNamaMobil();
        dto.nomorPolisi = pg.getPenyewaan().getMobil().getNomorPolisi();
        return dto;
    }

    public Long getIdPengembalian() {
        return idPengembalian;
    }

    public String getNomorPengembalian() {
        return nomorPengembalian;
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    public String getKondisiMobil() {
        return kondisiMobil;
    }

    public String getKondisiMobilLabel() {
        return kondisiMobilLabel;
    }

    public Long getPenyewaanId() {
        return penyewaanId;
    }

    public String getNomorPenyewaan() {
        return nomorPenyewaan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getNamaMobil() {
        return namaMobil;
    }

    public String getNomorPolisi() {
        return nomorPolisi;
    }
}
