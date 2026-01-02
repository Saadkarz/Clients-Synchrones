package com.example.client.controller;

import com.example.client.dto.VoitureDTO;
import com.example.client.feign.VoitureFeignClient;
import com.example.client.service.RestTemplateVoitureService;
import com.example.client.service.WebClientVoitureService;
import io.micrometer.core.annotation.Timed;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
@Slf4j
public class ClientController {

    private final RestTemplateVoitureService restTemplateService;
    private final VoitureFeignClient feignClient;
    private final WebClientVoitureService webClientService;

    // ==========================================
    // RESTTEMPLATE ENDPOINTS
    // ==========================================

    @GetMapping("/rest/voitures")
    @Timed(value = "client.resttemplate.all", description = "RestTemplate - Get all voitures")
    public ResponseEntity<List<VoitureDTO>> getVoituresViaRestTemplate() {
        log.info("🔵 [RestTemplate] Récupération de toutes les voitures");
        return ResponseEntity.ok(restTemplateService.getAllVoitures());
    }

    @GetMapping("/rest/voitures/{id}")
    @Timed(value = "client.resttemplate.byid", description = "RestTemplate - Get voiture by ID")
    public ResponseEntity<VoitureDTO> getVoitureViaRestTemplate(@PathVariable Long id) {
        log.info("🔵 [RestTemplate] Récupération voiture {}", id);
        return ResponseEntity.ok(restTemplateService.getVoitureById(id));
    }

    @GetMapping("/rest/voitures/client/{clientId}")
    @Timed(value = "client.resttemplate.byclient", description = "RestTemplate - Get voitures by client")
    public ResponseEntity<List<VoitureDTO>> getVoituresByClientViaRestTemplate(@PathVariable Long clientId) {
        log.info("🔵 [RestTemplate] Récupération voitures client {}", clientId);
        return ResponseEntity.ok(restTemplateService.getVoituresByClientId(clientId));
    }

    // ==========================================
    // FEIGN ENDPOINTS
    // ==========================================

    @GetMapping("/feign/voitures")
    @Timed(value = "client.feign.all", description = "Feign - Get all voitures")
    public ResponseEntity<List<VoitureDTO>> getVoituresViaFeign() {
        log.info("🟢 [Feign] Récupération de toutes les voitures");
        return ResponseEntity.ok(feignClient.getAllVoitures());
    }

    @GetMapping("/feign/voitures/{id}")
    @Timed(value = "client.feign.byid", description = "Feign - Get voiture by ID")
    public ResponseEntity<VoitureDTO> getVoitureViaFeign(@PathVariable Long id) {
        log.info("🟢 [Feign] Récupération voiture {}", id);
        return ResponseEntity.ok(feignClient.getVoitureById(id));
    }

    @GetMapping("/feign/voitures/client/{clientId}")
    @Timed(value = "client.feign.byclient", description = "Feign - Get voitures by client")
    public ResponseEntity<List<VoitureDTO>> getVoituresByClientViaFeign(@PathVariable Long clientId) {
        log.info("🟢 [Feign] Récupération voitures client {}", clientId);
        return ResponseEntity.ok(feignClient.getVoituresByClientId(clientId));
    }

    // ==========================================
    // WEBCLIENT ENDPOINTS
    // ==========================================

    @GetMapping("/web/voitures")
    @Timed(value = "client.webclient.all", description = "WebClient - Get all voitures")
    public ResponseEntity<List<VoitureDTO>> getVoituresViaWebClient() {
        log.info("🟠 [WebClient] Récupération de toutes les voitures");
        return ResponseEntity.ok(webClientService.getAllVoitures());
    }

    @GetMapping("/web/voitures/{id}")
    @Timed(value = "client.webclient.byid", description = "WebClient - Get voiture by ID")
    public ResponseEntity<VoitureDTO> getVoitureViaWebClient(@PathVariable Long id) {
        log.info("🟠 [WebClient] Récupération voiture {}", id);
        return ResponseEntity.ok(webClientService.getVoitureById(id));
    }

    @GetMapping("/web/voitures/client/{clientId}")
    @Timed(value = "client.webclient.byclient", description = "WebClient - Get voitures by client")
    public ResponseEntity<List<VoitureDTO>> getVoituresByClientViaWebClient(@PathVariable Long clientId) {
        log.info("🟠 [WebClient] Récupération voitures client {}", clientId);
        return ResponseEntity.ok(webClientService.getVoituresByClientId(clientId));
    }

    // ==========================================
    // COMPARAISON ENDPOINT
    // ==========================================

    @GetMapping("/compare/{id}")
    public ResponseEntity<Map<String, Object>> compareClients(@PathVariable Long id) {
        log.info("📊 Comparaison des 3 clients pour voiture {}", id);

        Map<String, Object> result = new HashMap<>();

        // RestTemplate
        long startRest = System.nanoTime();
        VoitureDTO restResult = restTemplateService.getVoitureById(id);
        long restTime = (System.nanoTime() - startRest) / 1_000_000;

        // Feign
        long startFeign = System.nanoTime();
        VoitureDTO feignResult = feignClient.getVoitureById(id);
        long feignTime = (System.nanoTime() - startFeign) / 1_000_000;

        // WebClient
        long startWeb = System.nanoTime();
        VoitureDTO webResult = webClientService.getVoitureById(id);
        long webTime = (System.nanoTime() - startWeb) / 1_000_000;

        result.put("restTemplate", Map.of("result", restResult, "timeMs", restTime));
        result.put("feign", Map.of("result", feignResult, "timeMs", feignTime));
        result.put("webClient", Map.of("result", webResult, "timeMs", webTime));

        return ResponseEntity.ok(result);
    }
}
