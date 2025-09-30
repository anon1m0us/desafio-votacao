package com.example.votacao.service;

import com.example.votacao.model.*;
import com.example.votacao.repository.VotoRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class VotoService {
    private final VotoRepository repo;
    private final SessaoService sessaoService;

    public VotoService(VotoRepository repo, SessaoService sessaoService) {
        this.repo = repo;
        this.sessaoService = sessaoService;
    }

    public Voto votar(Pauta pauta, String associadoId, OpcaoVoto opcao) {
        var sessOpt = sessaoService.findByPauta(pauta);
        if (sessOpt.isEmpty()) throw new IllegalStateException("Sessão não aberta para essa pauta");
        var sess = sessOpt.get();
        if (Instant.now().isAfter(sess.getFim())) throw new IllegalStateException("Sessão encerrada");
        if (repo.existsByPautaAndAssociadoId(pauta, associadoId)) throw new IllegalStateException("Associado já votou nessa pauta");

        Voto v = Voto.builder().associadoId(associadoId).pauta(pauta).voto(opcao).build();
        return repo.save(v);
    }

    public long countSim(Pauta pauta) { 
    	return repo.countSimByPauta(pauta); 
    	}
    
    public long countNao(Pauta pauta) { 
    	return repo.countNaoByPauta(pauta); 
    	}
}
