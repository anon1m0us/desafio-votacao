package com.example.votacao.service;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.votacao.model.Pauta;
import com.example.votacao.model.Sessao;
import com.example.votacao.repository.SessaoRepository;

@Service
public class SessaoService {
    private final SessaoRepository repo;

    public SessaoService(SessaoRepository repo) {
        this.repo = repo;
    }

    public Sessao abrir(Pauta pauta, long duracaoMinutos) {
        if (repo.findByPauta(pauta).isPresent()) {
            throw new IllegalStateException("Já existe uma sessão aberta para a pauta " + pauta.getId());
        }

        Instant now = Instant.now();
        Sessao s = Sessao.builder()
                .pauta(pauta)
                .inicio(now)
                .fim(now.plus(Duration.ofMinutes(duracaoMinutos)))
                .build();

        return repo.save(s);
    }

    public Optional<Sessao> findByPauta(Pauta pauta) {
        return repo.findByPauta(pauta);
    }
}
