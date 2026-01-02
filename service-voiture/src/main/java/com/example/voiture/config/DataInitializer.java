package com.example.voiture.config;

import com.example.voiture.model.Voiture;
import com.example.voiture.repository.VoitureRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final VoitureRepository voitureRepository;

    @Override
    public void run(String... args) {
        if (voitureRepository.count() == 0) {
            log.info("Initialisation des données de test...");

            voitureRepository.save(Voiture.builder()
                    .marque("Tesla").modele("Model 3").annee(2024)
                    .couleur("Blanc").prix(45000.0).clientId(1L)
                    .status(Voiture.StatusVoiture.DISPONIBLE).build());

            voitureRepository.save(Voiture.builder()
                    .marque("BMW").modele("Serie 5").annee(2023)
                    .couleur("Noir").prix(55000.0).clientId(1L)
                    .status(Voiture.StatusVoiture.LOUEE).build());

            voitureRepository.save(Voiture.builder()
                    .marque("Mercedes").modele("Classe C").annee(2024)
                    .couleur("Gris").prix(48000.0).clientId(2L)
                    .status(Voiture.StatusVoiture.DISPONIBLE).build());

            voitureRepository.save(Voiture.builder()
                    .marque("Audi").modele("A4").annee(2023)
                    .couleur("Bleu").prix(42000.0).clientId(2L)
                    .status(Voiture.StatusVoiture.EN_MAINTENANCE).build());

            voitureRepository.save(Voiture.builder()
                    .marque("Porsche").modele("911").annee(2024)
                    .couleur("Rouge").prix(120000.0).clientId(3L)
                    .status(Voiture.StatusVoiture.DISPONIBLE).build());

            log.info("✅ {} voitures créées", voitureRepository.count());
        }
    }
}
