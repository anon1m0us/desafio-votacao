package com.example.votacao.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(indexes = {
        @Index(columnList = "pauta_id"),
        @Index(columnList = "associadoId")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Voto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String associadoId;

    @Enumerated(EnumType.STRING)
    private OpcaoVoto voto;

    @ManyToOne
    private Pauta pauta;
}
