package com.rentalmobil.backend.controller;

import com.rentalmobil.backend.dto.PenyewaanRequest;
import com.rentalmobil.backend.dto.PenyewaanResponse;
import com.rentalmobil.backend.service.PenyewaanService;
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
 * REST API transaksi Penyewaan.
 */
@RestController
@RequestMapping("/api/penyewaan")
public class PenyewaanRestController {

    private final PenyewaanService penyewaanService;

    public PenyewaanRestController(PenyewaanService penyewaanService) {
        this.penyewaanService = penyewaanService;
    }

    @GetMapping
    public List<PenyewaanResponse> findAll() {
        return penyewaanService.findAll();
    }

    @GetMapping("/{id}")
    public PenyewaanResponse findById(@PathVariable Long id) {
        return penyewaanService.findById(id);
    }

    @PostMapping
    public ResponseEntity<PenyewaanResponse> create(@Valid @RequestBody PenyewaanRequest request) {
        PenyewaanResponse created = penyewaanService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public PenyewaanResponse update(@PathVariable Long id, @Valid @RequestBody PenyewaanRequest request) {
        return penyewaanService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        penyewaanService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
