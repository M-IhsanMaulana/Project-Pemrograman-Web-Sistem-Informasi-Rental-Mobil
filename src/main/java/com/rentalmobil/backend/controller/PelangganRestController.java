package com.rentalmobil.backend.controller;

import com.rentalmobil.backend.dto.PelangganRequest;
import com.rentalmobil.backend.dto.PelangganResponse;
import com.rentalmobil.backend.service.PelangganService;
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
 * REST API master data Pelanggan.
 */
@RestController
@RequestMapping("/api/pelanggan")
public class PelangganRestController {

    private final PelangganService pelangganService;

    public PelangganRestController(PelangganService pelangganService) {
        this.pelangganService = pelangganService;
    }

    @GetMapping
    public List<PelangganResponse> findAll() {
        return pelangganService.findAll();
    }

    @GetMapping("/{id}")
    public PelangganResponse findById(@PathVariable Long id) {
        return pelangganService.findById(id);
    }

    @PostMapping
    public ResponseEntity<PelangganResponse> create(@Valid @RequestBody PelangganRequest request) {
        PelangganResponse created = pelangganService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public PelangganResponse update(@PathVariable Long id, @Valid @RequestBody PelangganRequest request) {
        return pelangganService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        pelangganService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
