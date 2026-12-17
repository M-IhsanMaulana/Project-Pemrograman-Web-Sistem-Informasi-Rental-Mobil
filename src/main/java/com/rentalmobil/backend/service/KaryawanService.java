package com.rentalmobil.backend.service;

import com.rentalmobil.backend.dto.KaryawanRequest;
import com.rentalmobil.backend.dto.KaryawanResponse;
import com.rentalmobil.backend.entity.Karyawan;
import com.rentalmobil.backend.exception.BusinessException;
import com.rentalmobil.backend.exception.ResourceNotFoundException;
import com.rentalmobil.backend.repository.KaryawanRepository;
import com.rentalmobil.backend.repository.PenyewaanRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service master data Karyawan.
 */
@Service
@Transactional(readOnly = true)
public class KaryawanService {

    private final KaryawanRepository karyawanRepository;
    private final PenyewaanRepository penyewaanRepository;

    public KaryawanService(KaryawanRepository karyawanRepository,
                           PenyewaanRepository penyewaanRepository) {
        this.karyawanRepository = karyawanRepository;
        this.penyewaanRepository = penyewaanRepository;
    }

    public List<KaryawanResponse> findAll() {
        return karyawanRepository.findAll(Sort.by(Sort.Direction.ASC, "idKaryawan"))
                .stream()
                .map(KaryawanResponse::from)
                .toList();
    }

    public KaryawanResponse findById(Long id) {
        return KaryawanResponse.from(getEntity(id));
    }

    @Transactional
    public KaryawanResponse create(KaryawanRequest request) {
        Karyawan karyawan = new Karyawan();
        applyRequest(karyawan, request);
        return KaryawanResponse.from(karyawanRepository.save(karyawan));
    }

    @Transactional
    public KaryawanResponse update(Long id, KaryawanRequest request) {
        Karyawan karyawan = getEntity(id);
        applyRequest(karyawan, request);
        return KaryawanResponse.from(karyawanRepository.save(karyawan));
    }

    @Transactional
    public void delete(Long id) {
        Karyawan karyawan = getEntity(id);

        if (penyewaanRepository.existsByKaryawanIdKaryawan(id)) {
            throw new BusinessException("Karyawan " + karyawan.getNamaKaryawan()
                    + " memiliki riwayat penyewaan sehingga tidak dapat dihapus");
        }

        karyawanRepository.delete(karyawan);
    }

    public Karyawan getEntity(Long id) {
        return karyawanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Karyawan dengan id " + id + " tidak ditemukan"));
    }

    private void applyRequest(Karyawan karyawan, KaryawanRequest request) {
        karyawan.setNamaKaryawan(request.getNamaKaryawan().trim());
        karyawan.setJabatan(request.getJabatan().trim());
        karyawan.setNoTelepon(request.getNoTelepon().trim());
    }
}
