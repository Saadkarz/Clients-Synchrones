package com.example.client.feign;

import com.example.client.dto.VoitureDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "service-voiture", fallback = VoitureFeignClientFallback.class)
public interface VoitureFeignClient {

    @GetMapping("/voitures")
    List<VoitureDTO> getAllVoitures();

    @GetMapping("/voitures/{id}")
    VoitureDTO getVoitureById(@PathVariable("id") Long id);

    @GetMapping("/voitures/client/{clientId}")
    List<VoitureDTO> getVoituresByClientId(@PathVariable("clientId") Long clientId);

    @PostMapping("/voitures")
    VoitureDTO createVoiture(@RequestBody VoitureDTO voiture);

    @PutMapping("/voitures/{id}")
    VoitureDTO updateVoiture(@PathVariable("id") Long id, @RequestBody VoitureDTO voiture);

    @DeleteMapping("/voitures/{id}")
    void deleteVoiture(@PathVariable("id") Long id);
}
