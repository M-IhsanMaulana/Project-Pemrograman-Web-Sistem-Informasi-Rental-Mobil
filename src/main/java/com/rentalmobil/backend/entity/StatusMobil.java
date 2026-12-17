package com.rentalmobil.backend.entity;

/**
 * Status operasional sebuah mobil.
 * Disimpan di database sebagai teks (EnumType.STRING) agar mudah dibaca.
 */
public enum StatusMobil {

    TERSEDIA("Tersedia"),
    DISEWA("Disewa"),
    PERAWATAN("Perawatan");

    private final String label;

    StatusMobil(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
