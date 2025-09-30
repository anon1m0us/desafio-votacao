package com.example.votacao.repository;

import com.example.votacao.model.Voto;
import com.example.votacao.model.Pauta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface VotoRepository extends JpaRepository<Voto, Long> {
    boolean existsByPautaAndAssociadoId(Pauta pauta, String associadoId);

    @Query("select count(v) from Voto v where v.pauta = ?1 and v.voto = 'SIM'")
    long countSimByPauta(Pauta pauta);

    @Query("select count(v) from Voto v where v.pauta = ?1 and v.voto = 'NAO'")
    long countNaoByPauta(Pauta pauta);
}
