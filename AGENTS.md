# AGENTS.md

## Commands

- Run: `./mvnw spring-boot:run` (dev profile active by default). Base URL: `http://localhost:8080/erp/api`
- Tests: `./mvnw test` — the only test (`CoreApplicationTests`) is a full `@SpringBootTest` and **requires MySQL running on `localhost:3306`** (root, empty password; database `erp` auto-created). It fails without it.
- Build: `./mvnw clean package`

## Stack quirks (Spring Boot 4 / Java 17)

- Spring Boot **4.1.1** — starter names differ from Boot 2/3: `spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa-test`, `spring-boot-starter-webmvc-test`.
- There is **no Spring Security filter chain** (`spring-security-crypto` only, for BCrypt). Auth is enforced solely by the custom servlet filter `filters/JwtFilter` (`@Component @WebFilter`). Do not assume SecurityFilterChain, `permitAll()`, etc.
- New **public (unauthenticated) endpoints must be registered in `JwtFilter.publicUrls`** as full `requestUri:method` keys, e.g. `/erp/api/v1/login:post` (lowercased method). A new auth endpoint is not "public" until this is done — otherwise it 401s.
- JWT auth uses **HttpOnly cookies** (`access_token`, `refresh_token`), not an `Authorization` header.

## Architecture conventions

- Multi-tenant, org-scoped everything: `JwtFilter` validates the JWT and sets `OrgContext` (ThreadLocal with org ID, cleared in `finally`). All service methods take `orgId` as a parameter and queries must be org-scoped (`findByOrg_OrgId...`). Never write a query that touches another org's rows.
- DTO naming: `Create*Request`, `Update*Request`, `*Response` as records; they live in the **same module package as the JPA entities** (`entity/product/`, `entity/sale/`, ...) — there is no separate `dto` package.
- Layer flow: `controller` → `service` → `repository` (`XxxRepo` naming standard).
- Controllers are versioned `/v1/{module}`; the servlet context path adds the `/erp/api` prefix.
- Errors: throw `EntityNotFoundException` / `DuplicateEntityException` / `IllegalArgumentException` from services; `exception/GlobalExceptionHandler` maps them.

## Database

- Schema is **Flyway-managed** (`spring.jpa.hibernate.ddl-auto=none`): edit `src/main/resources/db/migration/*.sql`, not entity-driven DDL.
- Only `V1__skeleton_tables.sql` exists and is still actively edited (early development, `baseline-version=2`). Also generates a reference schema at `target/generated-schema.sql` in dev.

## Docs to consult

- `docs/docs.md` — full architecture, API endpoints, domain model, config reference
- `docs/plans.md` — module status / roadmap (keep updated with significant changes)
