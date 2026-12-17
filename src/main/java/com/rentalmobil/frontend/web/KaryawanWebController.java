package com.rentalmobil.frontend.web;

import com.rentalmobil.backend.dto.KaryawanResponse;
import com.rentalmobil.frontend.client.ApiClientException;
import com.rentalmobil.frontend.client.KaryawanApiClient;
import com.rentalmobil.frontend.dto.KaryawanForm;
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

import java.util.List;

/**
 * Controller halaman Data Karyawan.
 */
@Controller
@RequestMapping("/karyawan")
public class KaryawanWebController {

    private final KaryawanApiClient karyawanApiClient;

    public KaryawanWebController(KaryawanApiClient karyawanApiClient) {
        this.karyawanApiClient = karyawanApiClient;
    }

    @GetMapping
    public String list(Model model) {
        try {
            model.addAttribute("karyawanList", karyawanApiClient.findAll());
        } catch (ApiClientException ex) {
            model.addAttribute("karyawanList", List.of());
            model.addAttribute("error", ex.getMessage());
        }
        return "karyawan/list";
    }

    @GetMapping("/tambah")
    public String formTambah(Model model) {
        model.addAttribute("karyawanForm", new KaryawanForm());
        model.addAttribute("editMode", false);
        return "karyawan/form";
    }

    @GetMapping("/edit/{id}")
    public String formEdit(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("karyawanForm", KaryawanForm.from(karyawanApiClient.findById(id)));
            model.addAttribute("editMode", true);
            return "karyawan/form";
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/karyawan";
        }
    }

    @PostMapping("/simpan")
    public String simpan(@Valid @ModelAttribute("karyawanForm") KaryawanForm form, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", false);
            return "karyawan/form";
        }
        try {
            KaryawanResponse created = karyawanApiClient.create(form.toRequest());
            redirectAttributes.addFlashAttribute("success",
                    "Karyawan " + created.getNamaKaryawan() + " berhasil ditambahkan");
            return "redirect:/karyawan";
        } catch (ApiClientException ex) {
            bindingResult.addError(new ObjectError(bindingResult.getObjectName(), ex.getMessage()));
            model.addAttribute("editMode", false);
            return "karyawan/form";
        }
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("karyawanForm") KaryawanForm form, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (form.getIdKaryawan() == null) {
            redirectAttributes.addFlashAttribute("error", "ID karyawan tidak ditemukan");
            return "redirect:/karyawan";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", true);
            return "karyawan/form";
        }
        try {
            KaryawanResponse updated = karyawanApiClient.update(form.getIdKaryawan(), form.toRequest());
            redirectAttributes.addFlashAttribute("success",
                    "Data karyawan " + updated.getNamaKaryawan() + " berhasil diperbarui");
            return "redirect:/karyawan";
        } catch (ApiClientException ex) {
            bindingResult.addError(new ObjectError(bindingResult.getObjectName(), ex.getMessage()));
            model.addAttribute("editMode", true);
            return "karyawan/form";
        }
    }

    @PostMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            karyawanApiClient.delete(id);
            redirectAttributes.addFlashAttribute("success", "Karyawan berhasil dihapus");
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/karyawan";
    }
}
