package com.example.votacao;

import com.example.votacao.model.Pauta;
import com.example.votacao.model.Sessao;
import com.example.votacao.repository.PautaRepository;
import com.example.votacao.repository.SessaoRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@SpringBootApplication
public class VotacaoApplication {
    @Value("${app.autocreate.session:true}")
    private boolean autoCreate;

    @Value("${app.autocreate.session.duration:2}")
    private long durationMinutes;

    public static void main(String[] args) {
        SpringApplication.run(VotacaoApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(PautaRepository pautaRepo, SessaoRepository sessaoRepo) {
        return args -> {
            if (!autoCreate) return;
            Optional<Pauta> p = pautaRepo.findById(1L);
            if (p.isPresent()) {
                boolean has = sessaoRepo.findByPauta(p.get()).isPresent();
                if (!has) {
                    Sessao s = new Sessao();
                    s.setPauta(p.get());
                    s.setInicio(Instant.now());
                    s.setFim(Instant.now().plus(durationMinutes, ChronoUnit.MINUTES));
                    sessaoRepo.save(s);
                    System.out.println("Sessão automática criada para pauta 1 por " + durationMinutes + " minutos");
                }
            }
        };
    }
}
