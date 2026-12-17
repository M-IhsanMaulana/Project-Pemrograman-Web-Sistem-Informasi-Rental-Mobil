package com.rentalmobil.frontend.web;

import com.rentalmobil.backend.dto.PelangganResponse;
import com.rentalmobil.frontend.client.ApiClientException;
import com.rentalmobil.frontend.client.PelangganApiClient;
import com.rentalmobil.frontend.dto.PelangganForm;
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
 * Controller halaman Data Pelanggan.
 */
@Controller
@RequestMapping("/pelanggan")
public class PelangganWebController {

    private final PelangganApiClient pelangganApiClient;

    public PelangganWebController(PelangganApiClient pelangganApiClient) {
        this.pelangganApiClient = pelangganApiClient;
    }

    @GetMapping
    public String list(Model model) {
        try {
            model.addAttribute("pelangganList", pelangganApiClient.findAll());
        } catch (ApiClientException ex) {
            model.addAttribute("pelangganList", List.of());
            model.addAttribute("error", ex.getMessage());
        }
        return "pelanggan/list";
    }

    @GetMapping("/tambah")
    public String formTambah(Model model) {
        model.addAttribute("pelangganForm", new PelangganForm());
        model.addAttribute("editMode", false);
        return "pelanggan/form";
    }

    @GetMapping("/edit/{id}")
    public String formEdit(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("pelangganForm", PelangganForm.from(pelangganApiClient.findById(id)));
            model.addAttribute("editMode", true);
            return "pelanggan/form";
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/pelanggan";
        }
    }

    @PostMapping("/simpan")
    public String simpan(@Valid @ModelAttribute("pelangganForm") PelangganForm form, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", false);
            return "pelanggan/form";
        }
        try {
            PelangganResponse created = pelangganApiClient.create(form.toRequest());
            redirectAttributes.addFlashAttribute("success",
                    "Pelanggan " + created.getNamaPelanggan() + " berhasil ditambahkan");
            return "redirect:/pelanggan";
        } catch (ApiClientException ex) {
            bindingResult.addError(new ObjectError(bindingResult.getObjectName(), ex.getMessage()));
            model.addAttribute("editMode", false);
            return "pelanggan/form";
        }
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("pelangganForm") PelangganForm form, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (form.getIdPelanggan() == null) {
            redirectAttributes.addFlashAttribute("error", "ID pelanggan tidak ditemukan");
            return "redirect:/pelanggan";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", true);
            return "pelanggan/form";
        }
        try {
            PelangganResponse updated = pelangganApiClient.update(form.getIdPelanggan(), form.toRequest());
            redirectAttributes.addFlashAttribute("success",
                    "Data pelanggan " + updated.getNamaPelanggan() + " berhasil diperbarui");
            return "redirect:/pelanggan";
        } catch (ApiClientException ex) {
            bindingResult.addError(new ObjectError(bindingResult.getObjectName(), ex.getMessage()));
            model.addAttribute("editMode", true);
            return "pelanggan/form";
        }
    }

    @PostMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            pelangganApiClient.delete(id);
            redirectAttributes.addFlashAttribute("success", "Pelanggan berhasil dihapus");
        } catch (ApiClientException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/pelanggan";
    }
}
