package com.rentalmobil.frontend.dto;

import com.rentalmobil.backend.dto.KaryawanRequest;
import com.rentalmobil.backend.dto.KaryawanResponse;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Form-backing object untuk halaman Data Karyawan.
 */
public class KaryawanForm {

    private Long idKaryawan;

    @NotBlank(message = "Nama karyawan wajib diisi")
    @Size(max = 100, message = "Nama karyawan maksimal 100 karakter")
    private String namaKaryawan;

    @NotBlank(message = "Jabatan wajib diisi")
    @Size(max = 50, message = "Jabatan maksimal 50 karakter")
    private String jabatan;

    @NotBlank(message = "Nomor telepon wajib diisi")
    @Pattern(regexp = "^[0-9+\\-\\s]{8,20}$", message = "Nomor telepon harus 8-20 digit (boleh diawali +, spasi, atau -)")
    private String noTelepon;

    public static KaryawanForm from(KaryawanResponse response) {
        KaryawanForm form = new KaryawanForm();
        form.setIdKaryawan(response.getIdKaryawan());
        form.setNamaKaryawan(response.getNamaKaryawan());
        form.setJabatan(response.getJabatan());
        form.setNoTelepon(response.getNoTelepon());
        return form;
    }

    public KaryawanRequest toRequest() {
        KaryawanRequest request = new KaryawanRequest();
        request.setNamaKaryawan(namaKaryawan);
        request.setJabatan(jabatan);
        request.setNoTelepon(noTelepon);
        return request;
    }

    public Long getIdKaryawan() {
        return idKaryawan;
    }

    public void setIdKaryawan(Long idKaryawan) {
        this.idKaryawan = idKaryawan;
    }

    public String getNamaKaryawan() {
        return namaKaryawan;
    }

    public void setNamaKaryawan(String namaKaryawan) {
        this.namaKaryawan = namaKaryawan;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }
}
