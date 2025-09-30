package com.example.votacao.controller;

import com.example.votacao.model.Pauta;
import com.example.votacao.model.Sessao;
import com.example.votacao.service.PautaService;
import com.example.votacao.service.SessaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/pautas/{pautaId}/sessao")
public class SessaoController {
    private final PautaService pautaService;
    private final SessaoService sessaoService;

    public SessaoController(PautaService pautaService, SessaoService sessaoService) {
        this.pautaService = pautaService;
        this.sessaoService = sessaoService;
    }

    @PostMapping
    public ResponseEntity<?> abrir(@PathVariable Long pautaId, @RequestParam(required = false) Long duracao) {
        Optional<Pauta> p = pautaService.findById(pautaId);
        if (p.isEmpty()) return ResponseEntity.notFound().build();
        long d = (duracao == null ? 1 : duracao);
        Sessao s = sessaoService.abrir(p.get(), d);
        return ResponseEntity.ok(s);
    }
}
