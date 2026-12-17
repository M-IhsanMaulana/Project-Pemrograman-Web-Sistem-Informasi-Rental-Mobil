package com.rentalmobil.backend.controller;

import com.rentalmobil.backend.dto.KaryawanRequest;
import com.rentalmobil.backend.dto.KaryawanResponse;
import com.rentalmobil.backend.service.KaryawanService;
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
 * REST API master data Karyawan.
 */
@RestController
@RequestMapping("/api/karyawan")
public class KaryawanRestController {

    private final KaryawanService karyawanService;

    public KaryawanRestController(KaryawanService karyawanService) {
        this.karyawanService = karyawanService;
    }

    @GetMapping
    public List<KaryawanResponse> findAll() {
        return karyawanService.findAll();
    }

    @GetMapping("/{id}")
    public KaryawanResponse findById(@PathVariable Long id) {
        return karyawanService.findById(id);
    }

    @PostMapping
    public ResponseEntity<KaryawanResponse> create(@Valid @RequestBody KaryawanRequest request) {
        KaryawanResponse created = karyawanService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public KaryawanResponse update(@PathVariable Long id, @Valid @RequestBody KaryawanRequest request) {
        return karyawanService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        karyawanService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
