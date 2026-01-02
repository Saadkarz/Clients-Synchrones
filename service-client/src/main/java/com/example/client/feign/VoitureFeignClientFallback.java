package com.example.client.feign;

import com.example.client.dto.VoitureDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
@Slf4j
public class VoitureFeignClientFallback implements VoitureFeignClient {

    @Override
    public List<VoitureDTO> getAllVoitures() {
        log.warn("Fallback: getAllVoitures - service-voiture indisponible");
        return Collections.emptyList();
    }

    @Override
    public VoitureDTO getVoitureById(Long id) {
        log.warn("Fallback: getVoitureById({}) - service-voiture indisponible", id);
        return VoitureDTO.builder()
                .id(id)
                .marque("N/A")
                .modele("Service indisponible")
                .build();
    }

    @Override
    public List<VoitureDTO> getVoituresByClientId(Long clientId) {
        log.warn("Fallback: getVoituresByClientId({}) - service-voiture indisponible", clientId);
        return Collections.emptyList();
    }

    @Override
    public VoitureDTO createVoiture(VoitureDTO voiture) {
        log.warn("Fallback: createVoiture - service-voiture indisponible");
        return null;
    }

    @Override
    public VoitureDTO updateVoiture(Long id, VoitureDTO voiture) {
        log.warn("Fallback: updateVoiture({}) - service-voiture indisponible", id);
        return null;
    }

    @Override
    public void deleteVoiture(Long id) {
        log.warn("Fallback: deleteVoiture({}) - service-voiture indisponible", id);
    }
}
