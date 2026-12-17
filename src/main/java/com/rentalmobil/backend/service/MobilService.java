package com.rentalmobil.backend.service;

import com.rentalmobil.backend.dto.MobilRequest;
import com.rentalmobil.backend.dto.MobilResponse;
import com.rentalmobil.backend.entity.Mobil;
import com.rentalmobil.backend.entity.StatusMobil;
import com.rentalmobil.backend.exception.BusinessException;
import com.rentalmobil.backend.exception.ResourceNotFoundException;
import com.rentalmobil.backend.repository.MobilRepository;
import com.rentalmobil.backend.repository.PenyewaanRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service master data Mobil.
 * Semua aturan bisnis mobil (validasi nomor polisi, status, dll) ada di sini.
 */
@Service
@Transactional(readOnly = true)
public class MobilService {

    private final MobilRepository mobilRepository;
    private final PenyewaanRepository penyewaanRepository;

    public MobilService(MobilRepository mobilRepository, PenyewaanRepository penyewaanRepository) {
        this.mobilRepository = mobilRepository;
        this.penyewaanRepository = penyewaanRepository;
    }

    public List<MobilResponse> findAll() {
        return mobilRepository.findAll(Sort.by(Sort.Direction.ASC, "idMobil"))
                .stream()
                .map(MobilResponse::from)
                .toList();
    }

    public MobilResponse findById(Long id) {
        return MobilResponse.from(getEntity(id));
    }

    public List<MobilResponse> findTersedia() {
        return mobilRepository.findByStatusOrderByNamaMobilAsc(StatusMobil.TERSEDIA)
                .stream()
                .map(MobilResponse::from)
                .toList();
    }

    @Transactional
    public MobilResponse create(MobilRequest request) {
        String nomorPolisi = request.getNomorPolisi().trim().toUpperCase();
        if (mobilRepository.existsByNomorPolisiIgnoreCase(nomorPolisi)) {
            throw new BusinessException("Nomor polisi " + nomorPolisi + " sudah terdaftar");
        }

        Mobil mobil = new Mobil();
        applyRequest(mobil, request);
        mobil.setNomorPolisi(nomorPolisi);
        mobil.setStatus(request.getStatus() == null ? StatusMobil.TERSEDIA : request.getStatus());

        return MobilResponse.from(mobilRepository.save(mobil));
    }

    @Transactional
    public MobilResponse update(Long id, MobilRequest request) {
        Mobil mobil = getEntity(id);

        String nomorPolisi = request.getNomorPolisi().trim().toUpperCase();
        if (mobilRepository.existsByNomorPolisiIgnoreCaseAndIdMobilNot(nomorPolisi, id)) {
            throw new BusinessException("Nomor polisi " + nomorPolisi + " sudah dipakai mobil lain");
        }

        // Mobil yang sedang disewa tidak boleh diubah statusnya secara manual.
        if (mobil.getStatus() == StatusMobil.DISEWA && request.getStatus() != null
                && request.getStatus() != StatusMobil.DISEWA) {
            throw new BusinessException("Mobil sedang disewa. Selesaikan transaksi pengembalian terlebih dahulu.");
        }

        applyRequest(mobil, request);
        mobil.setNomorPolisi(nomorPolisi);
        if (request.getStatus() != null) {
            mobil.setStatus(request.getStatus());
        }

        return MobilResponse.from(mobilRepository.save(mobil));
    }

    @Transactional
    public void delete(Long id) {
        Mobil mobil = getEntity(id);

        if (mobil.getStatus() == StatusMobil.DISEWA) {
            throw new BusinessException("Mobil " + mobil.getNamaMobil() + " sedang disewa dan tidak dapat dihapus");
        }
        if (penyewaanRepository.existsByMobilIdMobil(id)) {
            throw new BusinessException("Mobil " + mobil.getNamaMobil()
                    + " memiliki riwayat penyewaan sehingga tidak dapat dihapus");
        }

        mobilRepository.delete(mobil);
    }

    public Mobil getEntity(Long id) {
        return mobilRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mobil dengan id " + id + " tidak ditemukan"));
    }

    private void applyRequest(Mobil mobil, MobilRequest request) {
        mobil.setNamaMobil(request.getNamaMobil().trim());
        mobil.setMerk(request.getMerk().trim());
        mobil.setTahun(request.getTahun());
        mobil.setHargaSewa(request.getHargaSewa());
    }
}
