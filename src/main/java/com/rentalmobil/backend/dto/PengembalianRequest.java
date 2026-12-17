package com.rentalmobil.backend.dto;

import com.rentalmobil.backend.entity.KondisiMobil;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * DTO untuk membuat / mengubah transaksi pengembalian mobil.
 */
public class PengembalianRequest {

    @NotNull(message = "Penyewaan wajib dipilih")
    private Long penyewaanId;

    @NotNull(message = "Tanggal kembali wajib diisi")
    private LocalDate tanggalKembali;

    @NotNull(message = "Kondisi mobil wajib dipilih")
    private KondisiMobil kondisiMobil;

    public Long getPenyewaanId() {
        return penyewaanId;
    }

    public void setPenyewaanId(Long penyewaanId) {
        this.penyewaanId = penyewaanId;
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
}
