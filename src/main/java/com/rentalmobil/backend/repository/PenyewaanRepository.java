package com.rentalmobil.backend.repository;

import com.rentalmobil.backend.entity.Penyewaan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface PenyewaanRepository extends JpaRepository<Penyewaan, Long> {

    List<Penyewaan> findAllByOrderByIdPenyewaanDesc();

    Optional<Penyewaan> findTopByNomorPenyewaanStartingWithOrderByNomorPenyewaanDesc(String prefix);

    boolean existsByMobilIdMobil(Long idMobil);

    boolean existsByPelangganIdPelanggan(Long idPelanggan);

    boolean existsByKaryawanIdKaryawan(Long idKaryawan);

    @Query("SELECT COALESCE(SUM(p.totalHarga), 0) FROM Penyewaan p")
    BigDecimal sumTotalHarga();
}
