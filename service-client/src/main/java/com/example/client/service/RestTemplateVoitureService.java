package com.example.client.service;

import com.example.client.dto.VoitureDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RestTemplateVoitureService {

    private final RestTemplate restTemplate;
    private static final String SERVICE_URL = "http://service-voiture";

    public List<VoitureDTO> getAllVoitures() {
        log.info("[RestTemplate] GET /voitures");
        try {
            return restTemplate.exchange(
                    SERVICE_URL + "/voitures",
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<VoitureDTO>>() {
                    }).getBody();
        } catch (Exception e) {
            log.error("[RestTemplate] Erreur: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    public VoitureDTO getVoitureById(Long id) {
        log.info("[RestTemplate] GET /voitures/{}", id);
        try {
            return restTemplate.getForObject(
                    SERVICE_URL + "/voitures/{id}",
                    VoitureDTO.class,
                    id);
        } catch (Exception e) {
            log.error("[RestTemplate] Erreur: {}", e.getMessage());
            return VoitureDTO.builder().id(id).marque("Erreur").modele(e.getMessage()).build();
        }
    }

    public List<VoitureDTO> getVoituresByClientId(Long clientId) {
        log.info("[RestTemplate] GET /voitures/client/{}", clientId);
        try {
            return restTemplate.exchange(
                    SERVICE_URL + "/voitures/client/{clientId}",
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<VoitureDTO>>() {
                    },
                    clientId).getBody();
        } catch (Exception e) {
            log.error("[RestTemplate] Erreur: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    public VoitureDTO createVoiture(VoitureDTO voiture) {
        log.info("[RestTemplate] POST /voitures");
        return restTemplate.postForObject(SERVICE_URL + "/voitures", voiture, VoitureDTO.class);
    }
}
