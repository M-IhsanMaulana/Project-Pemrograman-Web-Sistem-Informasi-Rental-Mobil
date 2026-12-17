package com.rentalmobil.backend.controller;

import com.rentalmobil.backend.dto.MobilRequest;
import com.rentalmobil.backend.dto.MobilResponse;
import com.rentalmobil.backend.service.MobilService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST API master data Mobil.
 *
 * GET    /api/mobil        -> daftar mobil
 * GET    /api/mobil/{id}   -> detail mobil
 * POST   /api/mobil        -> tambah mobil (201)
 * PUT    /api/mobil/{id}   -> ubah mobil (200)
 * DELETE /api/mobil/{id}   -> hapus mobil (204)
 */
@RestController
@RequestMapping("/api/mobil")
public class MobilRestController {

    private final MobilService mobilService;

    public MobilRestController(MobilService mobilService) {
        this.mobilService = mobilService;
    }

    @GetMapping
    public List<MobilResponse> findAll() {
        return mobilService.findAll();
    }

    @GetMapping("/{id}")
    public MobilResponse findById(@PathVariable Long id) {
        return mobilService.findById(id);
    }

    @PostMapping
    public ResponseEntity<MobilResponse> create(@Valid @RequestBody MobilRequest request) {
        MobilResponse created = mobilService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public MobilResponse update(@PathVariable Long id, @Valid @RequestBody MobilRequest request) {
        return mobilService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        mobilService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
