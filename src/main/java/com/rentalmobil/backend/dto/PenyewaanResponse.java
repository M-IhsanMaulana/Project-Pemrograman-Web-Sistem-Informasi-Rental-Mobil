package com.rentalmobil.backend.dto;

import com.rentalmobil.backend.entity.Penyewaan;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * DTO response transaksi penyewaan.
 * Berisi data relasi yang sudah diratakan (nama mobil, pelanggan, karyawan)
 * agar frontend tidak perlu melakukan request tambahan.
 */
public class PenyewaanResponse {

    private Long idPenyewaan;
    private String nomorPenyewaan;
    private LocalDate tanggalSewa;
    private LocalDate tanggalRencanaKembali;
    private BigDecimal totalHarga;
    private long jumlahHari;
    private Long mobilId;
    private String namaMobil;
    private String nomorPolisi;
    private Long pelangganId;
    private String namaPelanggan;
    private Long karyawanId;
    private String namaKaryawan;
    private boolean sudahDikembalikan;

    public PenyewaanResponse() {
    }

    public static PenyewaanResponse from(Penyewaan p, boolean sudahDikembalikan) {
        PenyewaanResponse dto = new PenyewaanResponse();
        dto.idPenyewaan = p.getIdPenyewaan();
        dto.nomorPenyewaan = p.getNomorPenyewaan();
        dto.tanggalSewa = p.getTanggalSewa();
        dto.tanggalRencanaKembali = p.getTanggalRencanaKembali();
        dto.totalHarga = p.getTotalHarga();
        dto.jumlahHari = ChronoUnit.DAYS.between(p.getTanggalSewa(), p.getTanggalRencanaKembali());
        dto.mobilId = p.getMobil().getIdMobil();
        dto.namaMobil = p.getMobil().getNamaMobil();
        dto.nomorPolisi = p.getMobil().getNomorPolisi();
        dto.pelangganId = p.getPelanggan().getIdPelanggan();
        dto.namaPelanggan = p.getPelanggan().getNamaPelanggan();
        dto.karyawanId = p.getKaryawan().getIdKaryawan();
        dto.namaKaryawan = p.getKaryawan().getNamaKaryawan();
        dto.sudahDikembalikan = sudahDikembalikan;
        return dto;
    }

    public Long getIdPenyewaan() {
        return idPenyewaan;
    }

    public String getNomorPenyewaan() {
        return nomorPenyewaan;
    }

    public LocalDate getTanggalSewa() {
        return tanggalSewa;
    }

    public LocalDate getTanggalRencanaKembali() {
        return tanggalRencanaKembali;
    }

    public BigDecimal getTotalHarga() {
        return totalHarga;
    }

    public long getJumlahHari() {
        return jumlahHari;
    }

    public Long getMobilId() {
        return mobilId;
    }

    public String getNamaMobil() {
        return namaMobil;
    }

    public String getNomorPolisi() {
        return nomorPolisi;
    }

    public Long getPelangganId() {
        return pelangganId;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public Long getKaryawanId() {
        return karyawanId;
    }

    public String getNamaKaryawan() {
        return namaKaryawan;
    }

    public boolean isSudahDikembalikan() {
        return sudahDikembalikan;
    }
}
