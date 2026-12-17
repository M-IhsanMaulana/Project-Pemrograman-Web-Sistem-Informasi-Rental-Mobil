package com.rentalmobil.backend.service;

import com.rentalmobil.backend.dto.PelangganRequest;
import com.rentalmobil.backend.dto.PelangganResponse;
import com.rentalmobil.backend.entity.Pelanggan;
import com.rentalmobil.backend.exception.BusinessException;
import com.rentalmobil.backend.exception.ResourceNotFoundException;
import com.rentalmobil.backend.repository.PelangganRepository;
import com.rentalmobil.backend.repository.PenyewaanRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service master data Pelanggan.
 */
@Service
@Transactional(readOnly = true)
public class PelangganService {

    private final PelangganRepository pelangganRepository;
    private final PenyewaanRepository penyewaanRepository;

    public PelangganService(PelangganRepository pelangganRepository,
                            PenyewaanRepository penyewaanRepository) {
        this.pelangganRepository = pelangganRepository;
        this.penyewaanRepository = penyewaanRepository;
    }

    public List<PelangganResponse> findAll() {
        return pelangganRepository.findAll(Sort.by(Sort.Direction.ASC, "idPelanggan"))
                .stream()
                .map(PelangganResponse::from)
                .toList();
    }

    public PelangganResponse findById(Long id) {
        return PelangganResponse.from(getEntity(id));
    }

    @Transactional
    public PelangganResponse create(PelangganRequest request) {
        Pelanggan pelanggan = new Pelanggan();
        applyRequest(pelanggan, request);
        return PelangganResponse.from(pelangganRepository.save(pelanggan));
    }

    @Transactional
    public PelangganResponse update(Long id, PelangganRequest request) {
        Pelanggan pelanggan = getEntity(id);
        applyRequest(pelanggan, request);
        return PelangganResponse.from(pelangganRepository.save(pelanggan));
    }

    @Transactional
    public void delete(Long id) {
        Pelanggan pelanggan = getEntity(id);

        if (penyewaanRepository.existsByPelangganIdPelanggan(id)) {
            throw new BusinessException("Pelanggan " + pelanggan.getNamaPelanggan()
                    + " memiliki riwayat penyewaan sehingga tidak dapat dihapus");
        }

        pelangganRepository.delete(pelanggan);
    }

    public Pelanggan getEntity(Long id) {
        return pelangganRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pelanggan dengan id " + id + " tidak ditemukan"));
    }

    private void applyRequest(Pelanggan pelanggan, PelangganRequest request) {
        pelanggan.setNamaPelanggan(request.getNamaPelanggan().trim());
        pelanggan.setAlamat(request.getAlamat().trim());
        pelanggan.setNoTelepon(request.getNoTelepon().trim());
    }
}
