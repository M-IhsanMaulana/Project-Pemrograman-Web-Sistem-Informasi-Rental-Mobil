package com.rentalmobil.frontend.dto;

import com.rentalmobil.backend.dto.PengembalianRequest;
import com.rentalmobil.backend.dto.PengembalianResponse;
import com.rentalmobil.backend.entity.KondisiMobil;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * Form-backing object untuk transaksi Pengembalian.
 */
public class PengembalianForm {

    private Long idPengembalian;

    @NotNull(message = "Penyewaan wajib dipilih")
    private Long penyewaanId;

    @NotNull(message = "Tanggal kembali wajib diisi")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate tanggalKembali;

    @NotNull(message = "Kondisi mobil wajib dipilih")
    private KondisiMobil kondisiMobil = KondisiMobil.BAIK;

    public static PengembalianForm from(PengembalianResponse response) {
        PengembalianForm form = new PengembalianForm();
        form.setIdPengembalian(response.getIdPengembalian());
        form.setPenyewaanId(response.getPenyewaanId());
        form.setTanggalKembali(response.getTanggalKembali());
        form.setKondisiMobil(KondisiMobil.valueOf(response.getKondisiMobil()));
        return form;
    }

    public PengembalianRequest toRequest() {
        PengembalianRequest request = new PengembalianRequest();
        request.setPenyewaanId(penyewaanId);
        request.setTanggalKembali(tanggalKembali);
        request.setKondisiMobil(kondisiMobil);
        return request;
    }

    public Long getIdPengembalian() {
        return idPengembalian;
    }

    public void setIdPengembalian(Long idPengembalian) {
        this.idPengembalian = idPengembalian;
    }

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
