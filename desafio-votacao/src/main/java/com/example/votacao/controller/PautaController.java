package com.example.votacao.controller;

import com.example.votacao.model.Pauta;
import com.example.votacao.service.PautaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/pautas")
public class PautaController {
    private final PautaService service;

    public PautaController(PautaService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Pauta> criar(@RequestBody Pauta pauta) {
        return ResponseEntity.ok(service.criar(pauta));
    }
}
