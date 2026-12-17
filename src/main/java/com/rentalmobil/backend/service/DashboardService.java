package com.rentalmobil.backend.service;

import com.rentalmobil.backend.dto.DashboardResponse;
import com.rentalmobil.backend.entity.StatusMobil;
import com.rentalmobil.backend.repository.KaryawanRepository;
import com.rentalmobil.backend.repository.MobilRepository;
import com.rentalmobil.backend.repository.PelangganRepository;
import com.rentalmobil.backend.repository.PengembalianRepository;
import com.rentalmobil.backend.repository.PenyewaanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * Service untuk ringkasan angka di halaman Dashboard.
 */
@Service
@Transactional(readOnly = true)
public class DashboardService {

    private final MobilRepository mobilRepository;
    private final PelangganRepository pelangganRepository;
    private final KaryawanRepository karyawanRepository;
    private final PenyewaanRepository penyewaanRepository;
    private final PengembalianRepository pengembalianRepository;

    public DashboardService(MobilRepository mobilRepository,
                            PelangganRepository pelangganRepository,
                            KaryawanRepository karyawanRepository,
                            PenyewaanRepository penyewaanRepository,
                            PengembalianRepository pengembalianRepository) {
        this.mobilRepository = mobilRepository;
        this.pelangganRepository = pelangganRepository;
        this.karyawanRepository = karyawanRepository;
        this.penyewaanRepository = penyewaanRepository;
        this.pengembalianRepository = pengembalianRepository;
    }

    public DashboardResponse getRingkasan() {
        DashboardResponse dto = new DashboardResponse();
        dto.setTotalMobil(mobilRepository.count());
        dto.setMobilTersedia(mobilRepository.countByStatus(StatusMobil.TERSEDIA));
        dto.setMobilDisewa(mobilRepository.countByStatus(StatusMobil.DISEWA));
        dto.setMobilPerawatan(mobilRepository.countByStatus(StatusMobil.PERAWATAN));
        dto.setTotalPelanggan(pelangganRepository.count());
        dto.setTotalKaryawan(karyawanRepository.count());
        dto.setTotalPenyewaan(penyewaanRepository.count());
        dto.setTotalPengembalian(pengembalianRepository.count());

        BigDecimal pendapatan = penyewaanRepository.sumTotalHarga();
        dto.setTotalPendapatan(pendapatan == null ? BigDecimal.ZERO : pendapatan);
        return dto;
    }
}
