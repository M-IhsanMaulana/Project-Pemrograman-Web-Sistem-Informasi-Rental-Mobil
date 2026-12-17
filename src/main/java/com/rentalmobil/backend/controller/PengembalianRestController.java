package com.rentalmobil.backend.controller;

import com.rentalmobil.backend.dto.PengembalianRequest;
import com.rentalmobil.backend.dto.PengembalianResponse;
import com.rentalmobil.backend.service.PengembalianService;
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
 * REST API transaksi Pengembalian.
 */
@RestController
@RequestMapping("/api/pengembalian")
public class PengembalianRestController {

    private final PengembalianService pengembalianService;

    public PengembalianRestController(PengembalianService pengembalianService) {
        this.pengembalianService = pengembalianService;
    }

    @GetMapping
    public List<PengembalianResponse> findAll() {
        return pengembalianService.findAll();
    }

    @GetMapping("/{id}")
    public PengembalianResponse findById(@PathVariable Long id) {
        return pengembalianService.findById(id);
    }

    @PostMapping
    public ResponseEntity<PengembalianResponse> create(@Valid @RequestBody PengembalianRequest request) {
        PengembalianResponse created = pengembalianService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public PengembalianResponse update(@PathVariable Long id, @Valid @RequestBody PengembalianRequest request) {
        return pengembalianService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        pengembalianService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
