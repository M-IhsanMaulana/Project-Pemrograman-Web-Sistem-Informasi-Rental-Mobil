package com.rentalmobil.frontend.dto;

import com.rentalmobil.backend.dto.MobilRequest;
import com.rentalmobil.backend.dto.MobilResponse;
import com.rentalmobil.backend.entity.StatusMobil;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Form-backing object untuk halaman Data Mobil (Thymeleaf).
 * Validasi di sini mencegah request invalid dikirim ke backend.
 * Setelah valid, form diubah menjadi MobilRequest untuk dikirim lewat RestTemplate.
 */
public class MobilForm {

    private Long idMobil;

    @NotBlank(message = "Nama mobil wajib diisi")
    @Size(max = 100, message = "Nama mobil maksimal 100 karakter")
    private String namaMobil;

    @NotBlank(message = "Nomor polisi wajib diisi")
    @Pattern(regexp = "^[A-Za-z]{1,2}[\\s-]?\\d{1,4}[\\s-]?[A-Za-z]{0,3}$",
            message = "Format nomor polisi tidak valid (contoh: B 1234 XYZ)")
    private String nomorPolisi;

    @NotBlank(message = "Merk wajib diisi")
    @Size(max = 50, message = "Merk maksimal 50 karakter")
    private String merk;

    @NotNull(message = "Tahun wajib diisi")
    @Min(value = 1980, message = "Tahun minimal 1980")
    @Max(value = 2100, message = "Tahun maksimal 2100")
    private Integer tahun;

    @NotNull(message = "Harga sewa wajib diisi")
    @DecimalMin(value = "0.0", inclusive = false, message = "Harga sewa harus lebih dari 0")
    private BigDecimal hargaSewa;

    @NotNull(message = "Status wajib dipilih")
    private StatusMobil status = StatusMobil.TERSEDIA;

    public static MobilForm from(MobilResponse response) {
        MobilForm form = new MobilForm();
        form.setIdMobil(response.getIdMobil());
        form.setNamaMobil(response.getNamaMobil());
        form.setNomorPolisi(response.getNomorPolisi());
        form.setMerk(response.getMerk());
        form.setTahun(response.getTahun());
        form.setHargaSewa(response.getHargaSewa());
        form.setStatus(StatusMobil.valueOf(response.getStatus()));
        return form;
    }

    public MobilRequest toRequest() {
        MobilRequest request = new MobilRequest();
        request.setNamaMobil(namaMobil);
        request.setNomorPolisi(nomorPolisi);
        request.setMerk(merk);
        request.setTahun(tahun);
        request.setHargaSewa(hargaSewa);
        request.setStatus(status);
        return request;
    }

    public Long getIdMobil() {
        return idMobil;
    }

    public void setIdMobil(Long idMobil) {
        this.idMobil = idMobil;
    }

    public String getNamaMobil() {
        return namaMobil;
    }

    public void setNamaMobil(String namaMobil) {
        this.namaMobil = namaMobil;
    }

    public String getNomorPolisi() {
        return nomorPolisi;
    }

    public void setNomorPolisi(String nomorPolisi) {
        this.nomorPolisi = nomorPolisi;
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public Integer getTahun() {
        return tahun;
    }

    public void setTahun(Integer tahun) {
        this.tahun = tahun;
    }

    public BigDecimal getHargaSewa() {
        return hargaSewa;
    }

    public void setHargaSewa(BigDecimal hargaSewa) {
        this.hargaSewa = hargaSewa;
    }

    public StatusMobil getStatus() {
        return status;
    }

    public void setStatus(StatusMobil status) {
        this.status = status;
    }
}
