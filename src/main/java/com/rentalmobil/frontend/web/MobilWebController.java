package com.rentalmobil.frontend.web;

import com.rentalmobil.backend.dto.MobilResponse;
import com.rentalmobil.frontend.client.ApiClientException;
import com.rentalmobil.frontend.client.MobilApiClient;
import com.rentalmobil.frontend.dto.MobilForm;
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
 * Controller halaman Data Mobil.
 * Tidak mengakses database langsung, melainkan lewat MobilApiClient (RestTemplate).
 */
@Controller
@RequestMapping("/mobil")
public class MobilWebController {

    private final MobilApiClient mobilApiClient;

    public MobilWebController(MobilApiClient mobilApiClient) {
        this.mobilApiClient = mobilApiClient;
    }

    @GetMapping
    public String list(Model model) {
        try {
            model.addAttribute("mobilList", mobilApiClient.findAll());
        } catch (ApiClientException ex) {
            model.addAttribute("mobilList", List.of());
            model.addAttribute("error", ex.getMessage());
        }
        return "mobil/list";
    }

    @GetMapping("/tambah")
    public String formTambah(Model model) {
        model.addAttribute("mobilForm", new MobilForm());
        model.addAttribute("editMode", false);
        return "mobil/form";
    }

    @GetMapping("/edit/{id}")
    public String formEdit(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("mobilForm", MobilForm.from(mobilApiClient.findById(id)));
            model.addAttribute("editMode", true);
            return "mobil/form";
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/mobil";
        }
    }

    @PostMapping("/simpan")
    public String simpan(@Valid @ModelAttribute("mobilForm") MobilForm form, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", false);
            return "mobil/form";
        }
        try {
            MobilResponse created = mobilApiClient.create(form.toRequest());
            redirectAttributes.addFlashAttribute("success",
                    "Mobil " + created.getNamaMobil() + " (" + created.getNomorPolisi() + ") berhasil ditambahkan");
            return "redirect:/mobil";
        } catch (ApiClientException ex) {
            bindingResult.addError(new ObjectError(bindingResult.getObjectName(), ex.getMessage()));
            model.addAttribute("editMode", false);
            return "mobil/form";
        }
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("mobilForm") MobilForm form, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (form.getIdMobil() == null) {
            redirectAttributes.addFlashAttribute("error", "ID mobil tidak ditemukan");
            return "redirect:/mobil";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", true);
            return "mobil/form";
        }
        try {
            MobilResponse updated = mobilApiClient.update(form.getIdMobil(), form.toRequest());
            redirectAttributes.addFlashAttribute("success",
                    "Data mobil " + updated.getNamaMobil() + " berhasil diperbarui");
            return "redirect:/mobil";
        } catch (ApiClientException ex) {
            bindingResult.addError(new ObjectError(bindingResult.getObjectName(), ex.getMessage()));
            model.addAttribute("editMode", true);
            return "mobil/form";
        }
    }

    @PostMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            mobilApiClient.delete(id);
            redirectAttributes.addFlashAttribute("success", "Mobil berhasil dihapus");
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/mobil";
    }
}
