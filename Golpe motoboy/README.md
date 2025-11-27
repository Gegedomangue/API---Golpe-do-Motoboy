
# Motoboy Anti-Fraud API

API em Java 17 / Spring Boot para mitigar o golpe do falso motoboy.

## Endpoints
- POST /api/alerts: registra alerta e calcula risco.
- GET /api/alerts: lista alertas.
- GET /api/alerts/{id}: detalhe.
- POST /api/verify: verifica narrativa e retorna FRAUD/LEGIT.

## Como rodar
1. Instale Java 17 e Maven.
2. Execute:
   ```bash
   mvn clean spring-boot:run
   ```
3. Teste com curl:
   ```bash
   curl -X POST http://localhost:8080/api/alerts -H 'Content-Type: application/json' -d '{"phoneNumber":"+55 11 99999-0000","contactMethod":"ligacao","messageSummary":"Motoboy vai coletar cartão e pediu senha"}'
   ```

Swagger: `/swagger-ui.html`
H2 Console: `/h2-console`
