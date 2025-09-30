package com.example.votacao.repository;

import com.example.votacao.model.Sessao;
import com.example.votacao.model.Pauta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SessaoRepository extends JpaRepository<Sessao, Long> {
    Optional<Sessao> findByPauta(Pauta pauta);
    Optional<Sessao> findByPautaId(Long pautaId);
}
