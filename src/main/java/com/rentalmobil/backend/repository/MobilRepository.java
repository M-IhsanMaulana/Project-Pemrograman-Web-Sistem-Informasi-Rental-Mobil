package com.rentalmobil.backend.repository;

import com.rentalmobil.backend.entity.Mobil;
import com.rentalmobil.backend.entity.StatusMobil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MobilRepository extends JpaRepository<Mobil, Long> {

    boolean existsByNomorPolisiIgnoreCase(String nomorPolisi);

    boolean existsByNomorPolisiIgnoreCaseAndIdMobilNot(String nomorPolisi, Long idMobil);

    long countByStatus(StatusMobil status);

    List<Mobil> findByStatusOrderByNamaMobilAsc(StatusMobil status);
}
