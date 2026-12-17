package com.rentalmobil.frontend.dto;

import com.rentalmobil.backend.dto.PenyewaanRequest;
import com.rentalmobil.backend.dto.PenyewaanResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * Form-backing object untuk transaksi Penyewaan.
 * Relasi (mobil, pelanggan, karyawan) dipilih lewat dropdown berisi ID.
 */
public class PenyewaanForm {

    private Long idPenyewaan;

    @NotNull(message = "Mobil wajib dipilih")
    private Long mobilId;

    @NotNull(message = "Pelanggan wajib dipilih")
    private Long pelangganId;

    @NotNull(message = "Karyawan wajib dipilih")
    private Long karyawanId;

    @NotNull(message = "Tanggal sewa wajib diisi")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate tanggalSewa;

    @NotNull(message = "Tanggal rencana kembali wajib diisi")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate tanggalRencanaKembali;

    public static PenyewaanForm from(PenyewaanResponse response) {
        PenyewaanForm form = new PenyewaanForm();
        form.setIdPenyewaan(response.getIdPenyewaan());
        form.setMobilId(response.getMobilId());
        form.setPelangganId(response.getPelangganId());
        form.setKaryawanId(response.getKaryawanId());
        form.setTanggalSewa(response.getTanggalSewa());
        form.setTanggalRencanaKembali(response.getTanggalRencanaKembali());
        return form;
    }

    public PenyewaanRequest toRequest() {
        PenyewaanRequest request = new PenyewaanRequest();
        request.setMobilId(mobilId);
        request.setPelangganId(pelangganId);
        request.setKaryawanId(karyawanId);
        request.setTanggalSewa(tanggalSewa);
        request.setTanggalRencanaKembali(tanggalRencanaKembali);
        return request;
    }

    public Long getIdPenyewaan() {
        return idPenyewaan;
    }

    public void setIdPenyewaan(Long idPenyewaan) {
        this.idPenyewaan = idPenyewaan;
    }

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
