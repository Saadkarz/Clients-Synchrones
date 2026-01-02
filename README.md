<div align="center">

# 🚗 Clients Synchrones - RestTemplate vs Feign vs WebClient

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.1-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-2023.0.0-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Eureka](https://img.shields.io/badge/Eureka-FF4405?style=for-the-badge&logo=netflix&logoColor=white)
![Consul](https://img.shields.io/badge/Consul-F24C53?style=for-the-badge&logo=consul&logoColor=white)
![Prometheus](https://img.shields.io/badge/Prometheus-E6522C?style=for-the-badge&logo=prometheus&logoColor=white)
![Grafana](https://img.shields.io/badge/Grafana-F46800?style=for-the-badge&logo=grafana&logoColor=white)

### ✨ Réalisé par **Karzouz Saad** ✨

</div>

---

## 📋 Table des Matières

- [📖 À propos](#-à-propos)
- [🏗️ Architecture](#️-architecture)
- [📁 Structure du Projet](#-structure-du-projet)
- [🚀 Installation](#-installation)
- [📡 API Endpoints](#-api-endpoints)
- [🖼️ Captures d'écran](#️-captures-décran)
- [🔄 Comparaison des Clients](#-comparaison-des-clients)
- [🧪 Tests de Charge](#-tests-de-charge)
- [📊 Monitoring](#-monitoring)
- [📈 Résultats & Analyse](#-résultats--analyse)
- [👨‍💻 Auteur](#-auteur)

---

## 📖 À propos

Ce projet implémente une **architecture microservices** pour comparer les trois principales méthodes de communication synchrone en Spring Cloud :

| Client | Type | Avantages | Inconvénients |
|--------|------|-----------|---------------|
| **RestTemplate** | Blocking I/O | Simple, mature, bien documenté | Blocking, thread par requête |
| **Feign** | Déclaratif | Code minimal, intégration facile | Overhead configuration |
| **WebClient** | Reactive | Non-blocking, performant | Complexité, `.block()` pour sync |

### Objectifs du TP

- ✅ Implémenter 2 microservices : **Service-Voiture** (provider) et **Service-Client** (consumer)
- ✅ Comparer les 3 clients HTTP synchrones
- ✅ Configurer la découverte de services avec **Eureka** et **Consul**
- ✅ Mesurer les performances (latence, throughput)
- ✅ Visualiser les métriques avec **Prometheus** + **Grafana**

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                        CLIENTS / TESTS                          │
│                    (k6 / JMeter / Postman)                      │
└─────────────────────────────────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│             SERVICE-CLIENT (Consumer - Port 8081)               │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐              │
│  │ RestTemplate│  │    Feign    │  │  WebClient  │              │
│  │  /rest/*    │  │  /feign/*   │  │   /web/*    │              │
│  └─────────────┘  └─────────────┘  └─────────────┘              │
└─────────────────────────────────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│                    SERVICE DISCOVERY                            │
│         ┌──────────────┐     ┌──────────────┐                   │
│         │    EUREKA    │ OR  │    CONSUL    │                   │
│         │   :8761      │     │    :8500     │                   │
│         └──────────────┘     └──────────────┘                   │
└─────────────────────────────────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│            SERVICE-VOITURE (Provider - Port 8082)               │
│                    CRUD /voitures/*                             │
│                    Base de données H2                           │
└─────────────────────────────────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│                       MONITORING                                │
│              Prometheus (9090) → Grafana (3000)                 │
└─────────────────────────────────────────────────────────────────┘
```

---

## 📁 Structure du Projet

```
Clients_Synchrones/
├── 📂 discovery-server/              # Eureka Server
│   ├── src/main/java/.../
│   │   └── DiscoveryServerApplication.java
│   ├── src/main/resources/
│   │   └── application.yml
│   ├── Dockerfile
│   └── pom.xml
│
├── 📂 service-voiture/               # Provider (CRUD voitures)
│   ├── src/main/java/.../
│   │   ├── controller/VoitureController.java
│   │   ├── model/Voiture.java
│   │   ├── repository/VoitureRepository.java
│   │   └── config/DataInitializer.java
│   ├── src/main/resources/
│   │   ├── application.yml           # Profil Eureka
│   │   └── application-consul.yml    # Profil Consul
│   ├── Dockerfile
│   └── pom.xml
│
├── 📂 service-client/                # Consumer (3 clients)
│   ├── src/main/java/.../
│   │   ├── controller/ClientController.java
│   │   ├── service/
│   │   │   ├── RestTemplateVoitureService.java
│   │   │   └── WebClientVoitureService.java
│   │   ├── feign/
│   │   │   ├── VoitureFeignClient.java
│   │   │   └── VoitureFeignClientFallback.java
│   │   └── config/ClientConfig.java
│   ├── src/main/resources/
│   │   ├── application.yml
│   │   └── application-consul.yml
│   ├── Dockerfile
│   └── pom.xml
│
├── 📂 monitoring/
│   └── prometheus.yml                # Config Prometheus
│
├── 📂 tests/k6/
│   └── load-test.js                  # Script de test k6
│
├── 📂 Screenshots/                   # Captures d'écran
│
├── docker-compose.yml                # Stack Eureka
├── docker-compose-consul.yml         # Stack Consul
├── .gitignore
└── README.md
```

---

## 🚀 Installation

### Prérequis

- **Java 17+**
- **Docker** et **Docker Compose**
- **Maven** 3.8+
- **k6** (optionnel, pour tests de charge)

### Démarrage avec Eureka

```bash
# 1. Cloner le projet
git clone https://github.com/Saadkarz/Clients-Synchrones.git
cd Clients-Synchrones

# 2. Démarrer les services avec Eureka
docker-compose up -d --build

# 3. Attendre que les services démarrent (environ 2 minutes)
docker-compose ps

# 4. Vérifier la santé des services
curl http://localhost:8081/actuator/health
```

### Démarrage avec Consul

```bash
# Utiliser le fichier docker-compose-consul.yml
docker-compose -f docker-compose-consul.yml up -d --build
```

### URLs d'accès

| Service | URL | Description |
|---------|-----|-------------|
| 🎯 Eureka Dashboard | http://localhost:8761 | Console de découverte |
| 🔍 Consul Dashboard | http://localhost:8500 | (mode Consul) |
| 🚗 Service Voiture | http://localhost:8082/voitures | API Provider |
| 👤 Service Client | http://localhost:8081/client/* | API Consumer |
| 📊 Prometheus | http://localhost:9090 | Métriques |
| 📈 Grafana | http://localhost:3000 | admin / admin123 |

---

## 📡 API Endpoints

### Service Voiture (Provider - Port 8082)

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| `GET` | `/voitures` | Lister toutes les voitures |
| `GET` | `/voitures/{id}` | Récupérer une voiture |
| `GET` | `/voitures/client/{clientId}` | Voitures par client |
| `POST` | `/voitures` | Créer une voiture |
| `PUT` | `/voitures/{id}` | Modifier une voiture |
| `DELETE` | `/voitures/{id}` | Supprimer une voiture |

### Service Client (Consumer - Port 8081)

| Client | Endpoint | Description |
|--------|----------|-------------|
| **RestTemplate** | `/client/rest/voitures/{id}` | Via RestTemplate |
| **Feign** | `/client/feign/voitures/{id}` | Via Feign Client |
| **WebClient** | `/client/web/voitures/{id}` | Via WebClient |
| **Comparaison** | `/client/compare/{id}` | Compare les 3 clients |

### Exemple de réponse `/client/compare/1`

```json
{
  "restTemplate": {
    "result": { "id": 1, "marque": "Tesla", "modele": "Model 3" },
    "timeMs": 9
  },
  "feign": {
    "result": { "id": 1, "marque": "Tesla", "modele": "Model 3" },
    "timeMs": 5
  },
  "webClient": {
    "result": { "id": 1, "marque": "Tesla", "modele": "Model 3" },
    "timeMs": 9
  }
}
```

---

## 🖼️ Captures d'écran

### 📊 Eureka Dashboard - Services Enregistrés

<div align="center">
<img src="Screenshots/01_eureka_dashboard.png" alt="Eureka Dashboard" width="800"/>
<p><em>Dashboard Eureka montrant SERVICE-CLIENT et SERVICE-VOITURE enregistrés et UP</em></p>
</div>

---

### 📈 API Compare - Comparaison des 3 Clients

<div align="center">
<img src="Screenshots/02_api_compare_results.png" alt="API Compare Results" width="800"/>
<p><em>Endpoint /client/compare/1 affichant les temps de réponse pour chaque client</em></p>
</div>

---

### 📊 Prometheus - Targets Monitoring

<div align="center">
<img src="Screenshots/03_prometheus_targets.png" alt="Prometheus Targets" width="800"/>
<p><em>Prometheus scraping les métriques de service-client et service-voiture</em></p>
</div>

---

### 📈 Grafana - Dashboard

<div align="center">
<img src="Screenshots/04_grafana_home.png" alt="Grafana Home" width="800"/>
<p><em>Grafana connecté et prêt pour visualiser les métriques</em></p>
</div>

---

## 🔄 Comparaison des Clients

### Implémentation

#### RestTemplate

```java
@Bean
@LoadBalanced
public RestTemplate restTemplate() {
    return new RestTemplate();
}

// Appel
restTemplate.getForObject("http://service-voiture/voitures/{id}", Voiture.class, id);
```

#### Feign

```java
@FeignClient(name = "service-voiture", fallback = VoitureFeignClientFallback.class)
public interface VoitureFeignClient {
    @GetMapping("/voitures/{id}")
    VoitureDTO getVoitureById(@PathVariable("id") Long id);
}
```

#### WebClient

```java
@Bean
@LoadBalanced
public WebClient.Builder webClientBuilder() {
    return WebClient.builder();
}

// Appel (sync avec block())
webClientBuilder.build()
    .get()
    .uri("http://service-voiture/voitures/{id}", id)
    .retrieve()
    .bodyToMono(VoitureDTO.class)
    .block();
```

### Tableau Comparatif

| Critère | RestTemplate | Feign | WebClient |
|---------|--------------|-------|-----------|
| **Complexité** | ⭐ Simple | ⭐ Très simple | ⭐⭐⭐ Complexe |
| **Performance** | Moyenne | Moyenne | Excellente* |
| **Threads** | 1 par requête | 1 par requête | Pool réactif |
| **Résilience** | Manuelle | Intégrée | Manuelle |
| **Maintenance** | Élevée | Faible | Moyenne |

> *En mode réactif (sans `.block()`)

---

## 🧪 Tests de Charge

### Avec k6

```bash
# Test de charge comparatif
k6 run tests/k6/load-test.js

# Via Docker (si k6 non installé)
docker run --rm -i --network host \
  -v "$PWD/tests/k6:/scripts" \
  grafana/k6 run /scripts/load-test.js
```

### Scénarios

| Phase | Durée | VUs | Description |
|-------|-------|-----|-------------|
| Ramp-up | 30s | 0→10 | Montée progressive |
| Charge | 1m | 10→50 | Augmentation |
| Peak | 2m | 50→100 | Charge maximale |
| Cooldown | 1m30s | 100→0 | Descente |

---

## 📊 Monitoring

### Métriques Prometheus

Accédez aux métriques brutes :
- Service Client: http://localhost:8081/actuator/prometheus
- Service Voiture: http://localhost:8082/actuator/prometheus

### Requêtes PromQL utiles

```promql
# Requêtes par seconde
sum(rate(http_server_requests_seconds_count[1m]))

# Latence P95
histogram_quantile(0.95, sum(rate(http_server_requests_seconds_bucket[5m])) by (le))

# Taux d'erreur
sum(rate(http_server_requests_seconds_count{status=~"5.."}[5m])) / sum(rate(http_server_requests_seconds_count[5m])) * 100
```

---

## 📈 Résultats & Analyse

### Résultats typiques

| Client | p50 | p95 | p99 | Throughput |
|--------|-----|-----|-----|------------|
| RestTemplate | ~8ms | ~25ms | ~50ms | ~800 req/s |
| Feign | ~5ms | ~20ms | ~40ms | ~850 req/s |
| WebClient | ~9ms | ~30ms | ~60ms | ~750 req/s |

### Observations

1. **Feign** offre le meilleur rapport simplicité/performance
2. **RestTemplate** reste fiable et simple à déboguer
3. **WebClient** avec `.block()` perd ses avantages réactifs
4. La découverte de services (Eureka/Consul) ajoute ~2-5ms de latence

---

## 🛠️ Technologies

<div align="center">

| Composant | Technologie | Version |
|-----------|-------------|---------|
| Framework | Spring Boot | 3.2.1 |
| Cloud | Spring Cloud | 2023.0.0 |
| Discovery | Eureka / Consul | Latest |
| HTTP Client | RestTemplate, Feign, WebClient | - |
| Monitoring | Prometheus | 2.48 |
| Dashboards | Grafana | 10.2 |
| Container | Docker | 24+ |

</div>

---

## 👨‍💻 Auteur

<div align="center">

### **Karzouz Saad**

```
╔════════════════════════════════════════════════════╗
║                                                    ║
║   🎓 TP Clients Synchrones                        ║
║   📚 RestTemplate vs Feign vs WebClient           ║
║   🔍 Service Discovery avec Eureka & Consul       ║
║                                                    ║
╚════════════════════════════════════════════════════╝
```

[![GitHub](https://img.shields.io/badge/GitHub-Saadkarz-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Saadkarz)

---

**Fait avec ❤️ pour le TP Clients Synchrones**

</div>
