// ============================================
// Script k6 - Comparaison RestTemplate vs Feign vs WebClient
// ============================================

import http from 'k6/http';
import { check, sleep, group } from 'k6';
import { Trend, Rate, Counter } from 'k6/metrics';

const BASE_URL = __ENV.BASE_URL || 'http://localhost:8081';

// Métriques personnalisées par client
const restTemplateLatency = new Trend('resttemplate_latency', true);
const feignLatency = new Trend('feign_latency', true);
const webClientLatency = new Trend('webclient_latency', true);

const restTemplateErrors = new Rate('resttemplate_errors');
const feignErrors = new Rate('feign_errors');
const webClientErrors = new Rate('webclient_errors');

export const options = {
    scenarios: {
        compare_clients: {
            executor: 'ramping-vus',
            stages: [
                { duration: '30s', target: 10 },
                { duration: '1m', target: 50 },
                { duration: '2m', target: 100 },
                { duration: '1m', target: 50 },
                { duration: '30s', target: 0 },
            ],
        },
    },
    thresholds: {
        http_req_duration: ['p(95)<500'],
        resttemplate_latency: ['p(95)<300'],
        feign_latency: ['p(95)<300'],
        webclient_latency: ['p(95)<300'],
    },
};

export default function () {
    const voitureId = Math.floor(Math.random() * 5) + 1;

    // Test RestTemplate
    group('RestTemplate', function () {
        const start = Date.now();
        const res = http.get(`${BASE_URL}/client/rest/voitures/${voitureId}`);
        restTemplateLatency.add(Date.now() - start);

        const success = check(res, {
            'RestTemplate status 200': (r) => r.status === 200,
            'RestTemplate has data': (r) => r.json('id') !== undefined,
        });
        restTemplateErrors.add(!success);
    });

    sleep(0.1);

    // Test Feign
    group('Feign', function () {
        const start = Date.now();
        const res = http.get(`${BASE_URL}/client/feign/voitures/${voitureId}`);
        feignLatency.add(Date.now() - start);

        const success = check(res, {
            'Feign status 200': (r) => r.status === 200,
            'Feign has data': (r) => r.json('id') !== undefined,
        });
        feignErrors.add(!success);
    });

    sleep(0.1);

    // Test WebClient
    group('WebClient', function () {
        const start = Date.now();
        const res = http.get(`${BASE_URL}/client/web/voitures/${voitureId}`);
        webClientLatency.add(Date.now() - start);

        const success = check(res, {
            'WebClient status 200': (r) => r.status === 200,
            'WebClient has data': (r) => r.json('id') !== undefined,
        });
        webClientErrors.add(!success);
    });

    sleep(0.5);
}

export function handleSummary(data) {
    console.log('\n========== RÉSUMÉ COMPARATIF ==========\n');

    const metrics = data.metrics;

    console.log('RestTemplate:');
    console.log(`  p50: ${metrics.resttemplate_latency?.values?.med?.toFixed(2) || 'N/A'}ms`);
    console.log(`  p95: ${metrics.resttemplate_latency?.values['p(95)']?.toFixed(2) || 'N/A'}ms`);
    console.log(`  Errors: ${((metrics.resttemplate_errors?.values?.rate || 0) * 100).toFixed(2)}%`);

    console.log('\nFeign:');
    console.log(`  p50: ${metrics.feign_latency?.values?.med?.toFixed(2) || 'N/A'}ms`);
    console.log(`  p95: ${metrics.feign_latency?.values['p(95)']?.toFixed(2) || 'N/A'}ms`);
    console.log(`  Errors: ${((metrics.feign_errors?.values?.rate || 0) * 100).toFixed(2)}%`);

    console.log('\nWebClient:');
    console.log(`  p50: ${metrics.webclient_latency?.values?.med?.toFixed(2) || 'N/A'}ms`);
    console.log(`  p95: ${metrics.webclient_latency?.values['p(95)']?.toFixed(2) || 'N/A'}ms`);
    console.log(`  Errors: ${((metrics.webclient_errors?.values?.rate || 0) * 100).toFixed(2)}%`);

    console.log('\n========================================\n');

    return {
        'results/summary.json': JSON.stringify(data, null, 2),
    };
}
