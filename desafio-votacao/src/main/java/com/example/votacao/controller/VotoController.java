package com.example.votacao.controller;

import com.example.votacao.model.*;
import com.example.votacao.service.PautaService;
import com.example.votacao.service.VotoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class VotoController {
    private final VotoService votoService;
    private final PautaService pautaService;

    public VotoController(VotoService votoService, PautaService pautaService) {
        this.votoService = votoService;
        this.pautaService = pautaService;
    }

    public static record VotoReq(@NotNull Long pautaId, @NotNull String associadoId, @NotNull OpcaoVoto voto) {}

    @PostMapping("/votos")
    public ResponseEntity<?> votar(@RequestBody @Valid VotoReq req) {
        Optional<Pauta> p = pautaService.findById(req.pautaId());
        if (p.isEmpty()) return ResponseEntity.notFound().build();
        try {
            Voto v = votoService.votar(p.get(), req.associadoId(), req.voto());
            return ResponseEntity.ok(Map.of("status","OK","votoId", v.getId()));
        } catch (IllegalStateException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }

    @GetMapping("/pautas/{pautaId}/resultado")
    public ResponseEntity<?> resultado(@PathVariable Long pautaId) {
        Optional<Pauta> p = pautaService.findById(pautaId);
        if (p.isEmpty()) return ResponseEntity.notFound().build();
        long sim = votoService.countSim(p.get());
        long nao = votoService.countNao(p.get());
        String resultado = sim > nao ? "APROVADA" : (sim < nao ? "REJEITADA" : "EMPATE");
        return ResponseEntity.ok(Map.of("pautaId", pautaId, "titulo", p.get().getTitulo(), "totalSim", sim, "totalNao", nao, "resultado", resultado));
    }
}
