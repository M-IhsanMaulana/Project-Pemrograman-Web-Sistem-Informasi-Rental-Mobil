package com.rentalmobil.backend.entity;

/**
 * Kondisi mobil saat dikembalikan oleh pelanggan.
 * Jika kondisi bukan BAIK, mobil otomatis masuk status PERAWATAN.
 */
public enum KondisiMobil {

    BAIK("Baik"),
    RUSAK_RINGAN("Rusak Ringan"),
    RUSAK_BERAT("Rusak Berat");

    private final String label;

    KondisiMobil(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    /**
     * @return true jika mobil perlu masuk bengkel (tidak langsung tersedia).
     */
    public boolean perluPerawatan() {
        return this != BAIK;
    }
}
