package com.example.votacao.service;

import com.example.votacao.model.Pauta;
import com.example.votacao.repository.PautaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PautaService {
    private final PautaRepository repo;

    public PautaService(PautaRepository repo) {
        this.repo = repo;
    }

    public Pauta criar(Pauta pauta) {
        return repo.save(pauta);
    }

    public Optional<Pauta> findById(Long id) {
        return repo.findById(id);
    }
}
