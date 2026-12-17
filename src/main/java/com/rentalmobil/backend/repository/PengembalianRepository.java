package com.rentalmobil.backend.repository;

import com.rentalmobil.backend.entity.Pengembalian;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PengembalianRepository extends JpaRepository<Pengembalian, Long> {

    List<Pengembalian> findAllByOrderByIdPengembalianDesc();

    boolean existsByPenyewaanIdPenyewaan(Long idPenyewaan);

    Optional<Pengembalian> findTopByNomorPengembalianStartingWithOrderByNomorPengembalianDesc(String prefix);
}
