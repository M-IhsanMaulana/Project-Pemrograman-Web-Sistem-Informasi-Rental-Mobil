package com.rentalmobil.backend.dto;

import java.math.BigDecimal;

/**
 * Ringkasan data untuk halaman Dashboard.
 */
public class DashboardResponse {

    private long totalMobil;
    private long mobilTersedia;
    private long mobilDisewa;
    private long mobilPerawatan;
    private long totalPelanggan;
    private long totalKaryawan;
    private long totalPenyewaan;
    private long totalPengembalian;
    private BigDecimal totalPendapatan;

    public long getTotalMobil() {
        return totalMobil;
    }

    public void setTotalMobil(long totalMobil) {
        this.totalMobil = totalMobil;
    }

    public long getMobilTersedia() {
        return mobilTersedia;
    }

    public void setMobilTersedia(long mobilTersedia) {
        this.mobilTersedia = mobilTersedia;
    }

    public long getMobilDisewa() {
        return mobilDisewa;
    }

    public void setMobilDisewa(long mobilDisewa) {
        this.mobilDisewa = mobilDisewa;
    }

    public long getMobilPerawatan() {
        return mobilPerawatan;
    }

    public void setMobilPerawatan(long mobilPerawatan) {
        this.mobilPerawatan = mobilPerawatan;
    }

    public long getTotalPelanggan() {
        return totalPelanggan;
    }

    public void setTotalPelanggan(long totalPelanggan) {
        this.totalPelanggan = totalPelanggan;
    }

    public long getTotalKaryawan() {
        return totalKaryawan;
    }

    public void setTotalKaryawan(long totalKaryawan) {
        this.totalKaryawan = totalKaryawan;
    }

    public long getTotalPenyewaan() {
        return totalPenyewaan;
    }

    public void setTotalPenyewaan(long totalPenyewaan) {
        this.totalPenyewaan = totalPenyewaan;
    }

    public long getTotalPengembalian() {
        return totalPengembalian;
    }

    public void setTotalPengembalian(long totalPengembalian) {
        this.totalPengembalian = totalPengembalian;
    }

    public BigDecimal getTotalPendapatan() {
        return totalPendapatan;
    }

    public void setTotalPendapatan(BigDecimal totalPendapatan) {
        this.totalPendapatan = totalPendapatan;
    }
}
