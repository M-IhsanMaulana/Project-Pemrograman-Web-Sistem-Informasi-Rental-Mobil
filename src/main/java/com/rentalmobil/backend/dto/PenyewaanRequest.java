package com.rentalmobil.backend.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * DTO untuk membuat / mengubah transaksi penyewaan.
 * Relasi memakai ID (dipilih lewat dropdown di frontend), bukan input manual.
 */
public class PenyewaanRequest {

    @NotNull(message = "Mobil wajib dipilih")
    private Long mobilId;

    @NotNull(message = "Pelanggan wajib dipilih")
    private Long pelangganId;

    @NotNull(message = "Karyawan wajib dipilih")
    private Long karyawanId;

    @NotNull(message = "Tanggal sewa wajib diisi")
    private LocalDate tanggalSewa;

    @NotNull(message = "Tanggal rencana kembali wajib diisi")
    private LocalDate tanggalRencanaKembali;

    public Long getMobilId() {
        return mobilId;
    }

    public void setMobilId(Long mobilId) {
        this.mobilId = mobilId;
    }

    public Long getPelangganId() {
        return pelangganId;
    }

    public void setPelangganId(Long pelangganId) {
        this.pelangganId = pelangganId;
    }

    public Long getKaryawanId() {
        return karyawanId;
    }

    public void setKaryawanId(Long karyawanId) {
        this.karyawanId = karyawanId;
    }

    public LocalDate getTanggalSewa() {
        return tanggalSewa;
    }

    public void setTanggalSewa(LocalDate tanggalSewa) {
        this.tanggalSewa = tanggalSewa;
    }

    public LocalDate getTanggalRencanaKembali() {
        return tanggalRencanaKembali;
    }

    public void setTanggalRencanaKembali(LocalDate tanggalRencanaKembali) {
        this.tanggalRencanaKembali = tanggalRencanaKembali;
    }
}
