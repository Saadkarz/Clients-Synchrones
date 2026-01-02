package com.example.client.config;

import com.example.client.model.Client;
import com.example.client.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final ClientRepository clientRepository;

    @Override
    public void run(String... args) {
        if (clientRepository.count() == 0) {
            log.info("Initialisation des données clients...");

            clientRepository.save(Client.builder()
                    .nom("Dupont").prenom("Jean")
                    .email("jean.dupont@email.com")
                    .telephone("+33612345678").build());

            clientRepository.save(Client.builder()
                    .nom("Martin").prenom("Marie")
                    .email("marie.martin@email.com")
                    .telephone("+33698765432").build());

            clientRepository.save(Client.builder()
                    .nom("Bernard").prenom("Pierre")
                    .email("pierre.bernard@email.com")
                    .telephone("+33655555555").build());

            log.info("✅ {} clients créés", clientRepository.count());
        }
    }
}
