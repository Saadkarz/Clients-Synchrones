package com.example.voiture.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "voitures")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Voiture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String marque;

    @Column(nullable = false)
    private String modele;

    private Integer annee;

    private String couleur;

    private Double prix;

    @Column(name = "client_id")
    private Long clientId;

    @Enumerated(EnumType.STRING)
    private StatusVoiture status;

    public enum StatusVoiture {
        DISPONIBLE, LOUEE, EN_MAINTENANCE, VENDUE
    }
}
