package com.rentalmobil.frontend.web;

import com.rentalmobil.backend.dto.PenyewaanResponse;
import com.rentalmobil.frontend.client.ApiClientException;
import com.rentalmobil.frontend.client.KaryawanApiClient;
import com.rentalmobil.frontend.client.MobilApiClient;
import com.rentalmobil.frontend.client.PelangganApiClient;
import com.rentalmobil.frontend.client.PengembalianApiClient;
import com.rentalmobil.frontend.client.PenyewaanApiClient;
import com.rentalmobil.frontend.dto.PenyewaanForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * Controller halaman transaksi Penyewaan.
 *
 * Relasi mobil, pelanggan, dan karyawan dipilih melalui dropdown.
 * Dropdown mobil hanya menampilkan mobil berstatus TERSEDIA
 * (ditambah mobil yang sedang dipakai saat mode edit).
 */
@Controller
@RequestMapping("/penyewaan")
public class PenyewaanWebController {

    private final PenyewaanApiClient penyewaanApiClient;
    private final MobilApiClient mobilApiClient;
    private final PelangganApiClient pelangganApiClient;
    private final KaryawanApiClient karyawanApiClient;
    private final PengembalianApiClient pengembalianApiClient;

    public PenyewaanWebController(PenyewaanApiClient penyewaanApiClient,
                                  MobilApiClient mobilApiClient,
                                  PelangganApiClient pelangganApiClient,
                                  KaryawanApiClient karyawanApiClient,
                                  PengembalianApiClient pengembalianApiClient) {
        this.penyewaanApiClient = penyewaanApiClient;
        this.mobilApiClient = mobilApiClient;
        this.pelangganApiClient = pelangganApiClient;
        this.karyawanApiClient = karyawanApiClient;
        this.pengembalianApiClient = pengembalianApiClient;
    }

    @GetMapping
    public String list(Model model) {
        try {
            model.addAttribute("penyewaanList", penyewaanApiClient.findAll());
        } catch (ApiClientException ex) {
            model.addAttribute("penyewaanList", List.of());
            model.addAttribute("error", ex.getMessage());
        }
        return "penyewaan/list";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            PenyewaanResponse penyewaan = penyewaanApiClient.findById(id);
            model.addAttribute("penyewaan", penyewaan);
            model.addAttribute("pengembalian", pengembalianApiClient.findAll().stream()
                    .filter(p -> id.equals(p.getPenyewaanId()))
                    .findFirst()
                    .orElse(null));
            return "penyewaan/detail";
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/penyewaan";
        }
    }

    @GetMapping("/tambah")
    public String formTambah(Model model, RedirectAttributes redirectAttributes) {
        try {
            PenyewaanForm form = new PenyewaanForm();
            form.setTanggalSewa(LocalDate.now());
            form.setTanggalRencanaKembali(LocalDate.now().plusDays(1));
            model.addAttribute("penyewaanForm", form);
            model.addAttribute("editMode", false);
            loadOptions(model, null);
            return "penyewaan/form";
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/penyewaan";
        }
    }

    @GetMapping("/edit/{id}")
    public String formEdit(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            PenyewaanResponse existing = penyewaanApiClient.findById(id);
            if (existing.isSudahDikembalikan()) {
                redirectAttributes.addFlashAttribute("error",
                        "Penyewaan " + existing.getNomorPenyewaan()
                                + " sudah dikembalikan sehingga tidak dapat diubah");
                return "redirect:/penyewaan";
            }
            PenyewaanForm form = PenyewaanForm.from(existing);
            model.addAttribute("penyewaanForm", form);
            model.addAttribute("editMode", true);
            loadOptions(model, form.getMobilId());
            return "penyewaan/form";
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/penyewaan";
        }
    }

    @PostMapping("/simpan")
    public String simpan(@Valid @ModelAttribute("penyewaanForm") PenyewaanForm form, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", false);
            loadOptions(model, form.getMobilId());
            return "penyewaan/form";
        }
        try {
            PenyewaanResponse created = penyewaanApiClient.create(form.toRequest());
            redirectAttributes.addFlashAttribute("success",
                    "Penyewaan " + created.getNomorPenyewaan() + " berhasil dibuat. Total harga Rp "
                            + created.getTotalHarga() + ". Status mobil kini Disewa.");
            return "redirect:/penyewaan";
        } catch (ApiClientException ex) {
            bindingResult.addError(new ObjectError(bindingResult.getObjectName(), ex.getMessage()));
            model.addAttribute("editMode", false);
            loadOptions(model, form.getMobilId());
            return "penyewaan/form";
        }
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("penyewaanForm") PenyewaanForm form, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (form.getIdPenyewaan() == null) {
            redirectAttributes.addFlashAttribute("error", "ID penyewaan tidak ditemukan");
            return "redirect:/penyewaan";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", true);
            loadOptions(model, form.getMobilId());
            return "penyewaan/form";
        }
        try {
            PenyewaanResponse updated = penyewaanApiClient.update(form.getIdPenyewaan(), form.toRequest());
            redirectAttributes.addFlashAttribute("success",
                    "Penyewaan " + updated.getNomorPenyewaan() + " berhasil diperbarui");
            return "redirect:/penyewaan";
        } catch (ApiClientException ex) {
            bindingResult.addError(new ObjectError(bindingResult.getObjectName(), ex.getMessage()));
            model.addAttribute("editMode", true);
            loadOptions(model, form.getMobilId());
            return "penyewaan/form";
        }
    }

    @PostMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            penyewaanApiClient.delete(id);
            redirectAttributes.addFlashAttribute("success",
                    "Penyewaan berhasil dihapus dan status mobil kembali Tersedia");
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/penyewaan";
    }

    /**
     * Mengisi dropdown: mobil TERSEDIA (+ mobil terpilih saat edit), pelanggan, karyawan.
     */
    private void loadOptions(Model model, Long selectedMobilId) {
        model.addAttribute("mobilList", mobilApiClient.findAll().stream()
                .filter(m -> "TERSEDIA".equals(m.getStatus()) || Objects.equals(m.getIdMobil(), selectedMobilId))
                .toList());
        model.addAttribute("pelangganList", pelangganApiClient.findAll());
        model.addAttribute("karyawanList", karyawanApiClient.findAll());
    }
}
