package com.rentalmobil.frontend.web;

import com.rentalmobil.backend.dto.PengembalianResponse;
import com.rentalmobil.frontend.client.ApiClientException;
import com.rentalmobil.frontend.client.PengembalianApiClient;
import com.rentalmobil.frontend.client.PenyewaanApiClient;
import com.rentalmobil.frontend.dto.PengembalianForm;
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
 * Controller halaman transaksi Pengembalian.
 * Dropdown penyewaan hanya menampilkan penyewaan yang belum dikembalikan
 * (ditambah penyewaan terpilih saat mode edit).
 */
@Controller
@RequestMapping("/pengembalian")
public class PengembalianWebController {

    private final PengembalianApiClient pengembalianApiClient;
    private final PenyewaanApiClient penyewaanApiClient;

    public PengembalianWebController(PengembalianApiClient pengembalianApiClient,
                                     PenyewaanApiClient penyewaanApiClient) {
        this.pengembalianApiClient = pengembalianApiClient;
        this.penyewaanApiClient = penyewaanApiClient;
    }

    @GetMapping
    public String list(Model model) {
        try {
            model.addAttribute("pengembalianList", pengembalianApiClient.findAll());
        } catch (ApiClientException ex) {
            model.addAttribute("pengembalianList", List.of());
            model.addAttribute("error", ex.getMessage());
        }
        return "pengembalian/list";
    }

    @GetMapping("/tambah")
    public String formTambah(Model model, RedirectAttributes redirectAttributes) {
        try {
            PengembalianForm form = new PengembalianForm();
            form.setTanggalKembali(LocalDate.now());
            model.addAttribute("pengembalianForm", form);
            model.addAttribute("editMode", false);
            loadOptions(model, null);
            return "pengembalian/form";
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/pengembalian";
        }
    }

    @GetMapping("/edit/{id}")
    public String formEdit(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            PengembalianForm form = PengembalianForm.from(pengembalianApiClient.findById(id));
            model.addAttribute("pengembalianForm", form);
            model.addAttribute("editMode", true);
            loadOptions(model, form.getPenyewaanId());
            return "pengembalian/form";
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/pengembalian";
        }
    }

    @PostMapping("/simpan")
    public String simpan(@Valid @ModelAttribute("pengembalianForm") PengembalianForm form,
                         BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", false);
            loadOptions(model, form.getPenyewaanId());
            return "pengembalian/form";
        }
        try {
            PengembalianResponse created = pengembalianApiClient.create(form.toRequest());
            redirectAttributes.addFlashAttribute("success",
                    "Pengembalian " + created.getNomorPengembalian()
                            + " berhasil disimpan. Status mobil telah diperbarui otomatis.");
            return "redirect:/pengembalian";
        } catch (ApiClientException ex) {
            bindingResult.addError(new ObjectError(bindingResult.getObjectName(), ex.getMessage()));
            model.addAttribute("editMode", false);
            loadOptions(model, form.getPenyewaanId());
            return "pengembalian/form";
        }
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("pengembalianForm") PengembalianForm form,
                         BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (form.getIdPengembalian() == null) {
            redirectAttributes.addFlashAttribute("error", "ID pengembalian tidak ditemukan");
            return "redirect:/pengembalian";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", true);
            loadOptions(model, form.getPenyewaanId());
            return "pengembalian/form";
        }
        try {
            PengembalianResponse updated = pengembalianApiClient.update(form.getIdPengembalian(), form.toRequest());
            redirectAttributes.addFlashAttribute("success",
                    "Pengembalian " + updated.getNomorPengembalian() + " berhasil diperbarui");
            return "redirect:/pengembalian";
        } catch (ApiClientException ex) {
            bindingResult.addError(new ObjectError(bindingResult.getObjectName(), ex.getMessage()));
            model.addAttribute("editMode", true);
            loadOptions(model, form.getPenyewaanId());
            return "pengembalian/form";
        }
    }

    @PostMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            pengembalianApiClient.delete(id);
            redirectAttributes.addFlashAttribute("success",
                    "Pengembalian berhasil dihapus dan status mobil kembali Disewa");
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/pengembalian";
    }

    private void loadOptions(Model model, Long selectedPenyewaanId) {
        model.addAttribute("penyewaanList", penyewaanApiClient.findAll().stream()
                .filter(p -> !p.isSudahDikembalikan() || Objects.equals(p.getIdPenyewaan(), selectedPenyewaanId))
                .toList());
    }
}
