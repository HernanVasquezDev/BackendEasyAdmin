# FacilAdmin Backend

AI Business Copilot para microempresas y pequeñas empresas — Build with Gemini XPRIZE.

## Stack

- Java 17 · Spring Boot 3.3 (Web, Security, Data JPA, Validation, Actuator)
- PostgreSQL (Cloud SQL Connector)
- Vertex AI SDK / Gemini
- MapStruct + Lombok
- SpringDoc OpenAPI
- Apache POI (reportes Excel)
- JUnit 5 + Testcontainers

## Filosofía arquitectónica

- **Modular Monolith** con **Feature Based Modules** (sin microservicios, sin Kafka, sin Redis, sin CQRS/Event Sourcing, sin Kubernetes).
- Cada módulo sigue la estructura: `application/{usecase,dto,mapper}`, `domain/{model,repository,service,event}`, `infrastructure/{persistence,controller,configuration}`.
- **Flujo AI obligatorio:** `SQL → Analytics → Gemini`. Gemini nunca consulta tablas, calcula KPIs ni ejecuta agregaciones directamente; solo explica, resume, conversa, prioriza y genera planes de acción.
- Toda acción ejecutada por la IA pasa por el **Action Engine**, que valida permisos, valida tenant y registra auditoría antes de ejecutar.

## Estructura de módulos (`com.faciladmin`)

```
ai/            → Orchestrator, Intent Engine, Context Builder, Insight, Recommendation
               → (Strategy Pattern por industria), Action Engine, infra Gemini/Vertex/Voice
analytics/     → Núcleo de inteligencia empresarial (SQL puro, agregaciones, KPIs)
auth/          → Login, Refresh Token, JWT (HttpOnly cookies), registro de usuarios
business/      → Aggregate Root BusinessProfile + IndustryType
inventory/     → Productos, stock
sales/         → Ventas, descuentos
finance/       → Movimientos financieros (ingresos/egresos)
reports/       → Exportación PDF/Excel/CSV (sin lógica de negocio)
migration/     → Importación de datos desde sistemas externos
security/      → RBAC, Audit Logs
shared/        → Eventos de dominio, excepciones, DTOs, mappers, utils, constants, tenant context
config/        → Spring Security, OpenAPI, CORS, JPA Auditing, Vertex AI properties
```

## Cómo compilar (validación de esqueleto)

```bash
mvn -q -DskipTests compile
```

> Nota: algunos métodos lanzan `UnsupportedOperationException("To be implemented")` deliberadamente — son los puntos de extensión donde se añadirá la lógica de negocio en la siguiente fase.

## Próximos pasos sugeridos

1. Implementar lógica en `AnalyticsQueryRepositoryAdapter` (SQL/JPQL).
2. Implementar `VertexGeminiClient` con el SDK real de Vertex AI.
3. Implementar `JwtService` (firma/validación con `jjwt`).
4. Completar `RecommendationStrategy` por industria.
5. Cablear el flujo completo en `AIOrchestratorImpl`.
6. Añadir migraciones de esquema (Flyway/Liquibase — no incluido aún).
