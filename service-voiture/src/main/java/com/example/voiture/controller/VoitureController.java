package com.example.voiture.controller;

import com.example.voiture.model.Voiture;
import com.example.voiture.repository.VoitureRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/voitures")
@RequiredArgsConstructor
@Slf4j
public class VoitureController {

    private final VoitureRepository voitureRepository;

    @GetMapping
    public ResponseEntity<List<Voiture>> getAllVoitures() {
        log.info("GET /voitures - Récupération de toutes les voitures");
        return ResponseEntity.ok(voitureRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Voiture> getVoitureById(@PathVariable Long id) {
        log.info("GET /voitures/{} - Récupération d'une voiture", id);
        return voitureRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<Voiture>> getVoituresByClientId(@PathVariable Long clientId) {
        log.info("GET /voitures/client/{} - Récupération des voitures par client", clientId);
        return ResponseEntity.ok(voitureRepository.findByClientId(clientId));
    }

    @PostMapping
    public ResponseEntity<Voiture> createVoiture(@RequestBody Voiture voiture) {
        log.info("POST /voitures - Création d'une voiture: {}", voiture.getMarque());
        Voiture saved = voitureRepository.save(voiture);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Voiture> updateVoiture(@PathVariable Long id, @RequestBody Voiture voiture) {
        log.info("PUT /voitures/{} - Mise à jour d'une voiture", id);
        return voitureRepository.findById(id)
                .map(existing -> {
                    existing.setMarque(voiture.getMarque());
                    existing.setModele(voiture.getModele());
                    existing.setAnnee(voiture.getAnnee());
                    existing.setCouleur(voiture.getCouleur());
                    existing.setPrix(voiture.getPrix());
                    existing.setClientId(voiture.getClientId());
                    existing.setStatus(voiture.getStatus());
                    return ResponseEntity.ok(voitureRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVoiture(@PathVariable Long id) {
        log.info("DELETE /voitures/{} - Suppression d'une voiture", id);
        if (voitureRepository.existsById(id)) {
            voitureRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
