package com.example.client.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VoitureDTO {
    private Long id;
    private String marque;
    private String modele;
    private Integer annee;
    private String couleur;
    private Double prix;
    private Long clientId;
    private String status;
}
