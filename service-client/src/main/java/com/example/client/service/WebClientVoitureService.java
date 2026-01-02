package com.example.client.service;

import com.example.client.dto.VoitureDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class WebClientVoitureService {

    private final WebClient.Builder webClientBuilder;
    private static final String SERVICE_URL = "http://service-voiture";

    public List<VoitureDTO> getAllVoitures() {
        log.info("[WebClient] GET /voitures");
        try {
            return webClientBuilder.build()
                    .get()
                    .uri(SERVICE_URL + "/voitures")
                    .retrieve()
                    .bodyToFlux(VoitureDTO.class)
                    .collectList()
                    .block(); // Comportement synchrone
        } catch (Exception e) {
            log.error("[WebClient] Erreur: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    public VoitureDTO getVoitureById(Long id) {
        log.info("[WebClient] GET /voitures/{}", id);
        try {
            return webClientBuilder.build()
                    .get()
                    .uri(SERVICE_URL + "/voitures/{id}", id)
                    .retrieve()
                    .bodyToMono(VoitureDTO.class)
                    .block(); // Comportement synchrone
        } catch (Exception e) {
            log.error("[WebClient] Erreur: {}", e.getMessage());
            return VoitureDTO.builder().id(id).marque("Erreur").modele(e.getMessage()).build();
        }
    }

    public List<VoitureDTO> getVoituresByClientId(Long clientId) {
        log.info("[WebClient] GET /voitures/client/{}", clientId);
        try {
            return webClientBuilder.build()
                    .get()
                    .uri(SERVICE_URL + "/voitures/client/{clientId}", clientId)
                    .retrieve()
                    .bodyToFlux(VoitureDTO.class)
                    .collectList()
                    .block();
        } catch (Exception e) {
            log.error("[WebClient] Erreur: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    public VoitureDTO createVoiture(VoitureDTO voiture) {
        log.info("[WebClient] POST /voitures");
        return webClientBuilder.build()
                .post()
                .uri(SERVICE_URL + "/voitures")
                .bodyValue(voiture)
                .retrieve()
                .bodyToMono(VoitureDTO.class)
                .block();
    }
}
