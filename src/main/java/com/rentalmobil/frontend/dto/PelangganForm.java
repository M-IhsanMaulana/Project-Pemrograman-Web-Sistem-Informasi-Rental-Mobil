package com.rentalmobil.frontend.dto;

import com.rentalmobil.backend.dto.PelangganRequest;
import com.rentalmobil.backend.dto.PelangganResponse;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Form-backing object untuk halaman Data Pelanggan.
 */
public class PelangganForm {

    private Long idPelanggan;

    @NotBlank(message = "Nama pelanggan wajib diisi")
    @Size(max = 100, message = "Nama pelanggan maksimal 100 karakter")
    private String namaPelanggan;

    @NotBlank(message = "Alamat wajib diisi")
    @Size(max = 255, message = "Alamat maksimal 255 karakter")
    private String alamat;

    @NotBlank(message = "Nomor telepon wajib diisi")
    @Pattern(regexp = "^[0-9+\\-\\s]{8,20}$", message = "Nomor telepon harus 8-20 digit (boleh diawali +, spasi, atau -)")
    private String noTelepon;

    public static PelangganForm from(PelangganResponse response) {
        PelangganForm form = new PelangganForm();
        form.setIdPelanggan(response.getIdPelanggan());
        form.setNamaPelanggan(response.getNamaPelanggan());
        form.setAlamat(response.getAlamat());
        form.setNoTelepon(response.getNoTelepon());
        return form;
    }

    public PelangganRequest toRequest() {
        PelangganRequest request = new PelangganRequest();
        request.setNamaPelanggan(namaPelanggan);
        request.setAlamat(alamat);
        request.setNoTelepon(noTelepon);
        return request;
    }

    public Long getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(Long idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }
}
