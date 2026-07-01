# RAN 360 — Architecture & Conventions

This document is the contract every module job builds against. It describes
the skeleton created in `feat/framework-skeleton` and the rules to follow
when adding a new module (baseline, interferencia, mapa, datafill, or
anything else migrated from the Thymeleaf app).

This repo replaces the monolithic Spring Boot + Thymeleaf app
(`whatever_360`) with a decoupled Angular frontend talking to a Spring Boot
REST BFF (backend-for-frontend). No server-rendered views remain here.

## Repo layout

```
/frontend   Angular workspace (shell app, microfrontend-ready)
/bff        Spring Boot REST BFF (Maven)
ARCHITECTURE.md
```

Each module job touches both sides: a lazy-loaded Angular feature module
under `frontend/src/app/features/<module>` and a matching Java package
under `bff/src/main/java/com/claro/ran360/bff/<module>`.

## BFF package base

`com.claro.ran360.bff` — a fresh package base, not the source's
`com.tracker.web`. We didn't reuse the source package because the source
mixes unrelated concerns (Thymeleaf controllers, JPA entities, raw JDBC) in
one flat `com.tracker.web.*` tree; starting clean keeps the BFF strictly
REST + DTO + SimpleJdbcCall, with no accidental carry-over of view-layer
code. Sub-packages so far:

- `com.claro.ran360.bff.config` — CORS, OpenAPI beans
- `com.claro.ran360.bff.common.error` — `ApiError`, `NotFoundException`,
  `ApiExceptionHandler` (`@RestControllerAdvice`)
- `com.claro.ran360.bff.datafill` — reference module, see below

New modules get their own package, e.g. `com.claro.ran360.bff.baseline`.

## `/api` URL convention

Every BFF endpoint is REST, JSON, and lives under `/api`. There are no
Thymeleaf views, no view resolvers, no `@Controller` — only
`@RestController`. Path shape: `/api/<module>/...`, mirroring the legacy
`@RequestMapping` prefixes (e.g. `/datafill/**` → `/api/datafill/**`).

Every endpoint must carry a springdoc/OpenAPI `@Operation` (and `@Tag` at
the controller level) — Swagger UI is served at `/api/docs/ui` and must stay
complete; undocumented endpoints are a review blocker.

## Data access pattern: DTO + SimpleJdbcCall

No JPA entities unless a module you are literally lifting already uses JPA
and rewriting it is out of scope for that job. Default pattern, in three
layers, illustrated by `bff/src/main/java/.../datafill`:

1. **DTO** (`datafill/dto/*.java`) — plain Java `record`s. Pure data
   carriers, no persistence annotations, no behavior.
2. **Repository** (`BookRruRepository`) — one `SimpleJdbcCall` per stored
   procedure, built once in the constructor from the injected `DataSource`.
   Declare parameters explicitly (`SqlParameter` / `SqlOutParameter`); map
   cursor results with a small package-private `RowMapper<Dto>`. This
   mirrors the source's `datafillbook.SyncController` (`SYNC_DATAFILL_4G`
   call) — read that file before writing a new repository.
3. **Service** (`BookRruService`) — thin orchestration over the
   repository, returns DTOs. Controllers never touch `SimpleJdbcCall`
   directly.
4. **Controller** (`BookRruController`) — `@RestController` under
   `/api/<module>`, delegates to the service, returns DTOs (Spring
   serializes them to JSON automatically).

Do not introduce `JdbcTemplate` free-form SQL string building for anything
that maps 1:1 to an existing stored procedure — use `SimpleJdbcCall` so the
parameter contract is explicit and typed.

## Global error handling

`ApiExceptionHandler` (`@RestControllerAdvice`) is the only place that turns
exceptions into responses. Rules:

- Clients only ever receive `ApiError` (timestamp, status, error, message,
  details) — never a stack trace or exception class name.
- Full detail always goes to SLF4J (`log.warn` for expected failures like
  `NotFoundException`, `log.error` with the exception for anything
  unexpected).
- Throw `NotFoundException` (or add a new typed exception + handler method)
  instead of returning `ResponseEntity.status(...)` ad hoc from a
  controller — keep response shaping centralized.

## Registering a lazy-loaded Angular feature module

Routes live in `frontend/src/app/app.routes.ts`. The root route tree is:

```
/login                    -> standalone Login component, outside the shell
/  (Shell, canActivate: authGuard)
  /home                   -> Home component
  /baseline               -> loadChildren: features/baseline/baseline.routes
  /interferencia          -> loadChildren: features/interferencia/...
  /mapa                   -> loadChildren: features/mapa/...
  /datafill               -> loadChildren: features/datafill/...
```

To fill in a placeholder module:

1. Work inside `frontend/src/app/features/<module>/`.
2. Replace the single `<module>-placeholder.ts` component with your real
   components (you can add as many files/sub-routes as needed).
3. Update `<module>.routes.ts` (the `Routes` array exported as
   `<MODULE>_ROUTES`) — this is the only file `app.routes.ts` imports from,
   so you're free to restructure everything else inside the feature folder.
4. Do not add a new top-level entry to `app.routes.ts` for sub-pages of your
   module — nest them inside your own `<module>.routes.ts` instead.
5. Every route in the module tree renders inside `Shell` (header/nav/sidebar
   already provided) — don't re-implement navigation chrome per module.

## LoggingService / ErrorHandler / interceptor usage

- **Never call `console.*` directly** — ESLint (`no-console`) fails the
  build on it. Inject `LoggingService`
  (`frontend/src/app/core/services/logging.service.ts`) and call
  `.debug()` / `.info()` / `.warn()` / `.error()`. `debug` is a no-op in
  production builds.
- Uncaught errors (template errors, unhandled promise rejections, HTTP
  errors bubbling past a component) are caught once by `GlobalErrorHandler`
  (`core/error/global-error-handler.ts`). It logs full detail via
  `LoggingService.error` and pushes a generic, user-safe string to
  `NotificationService`, which the `Shell` renders as a dismissible banner.
  Don't build parallel error-toast mechanisms per module — feed
  `NotificationService` (or let `GlobalErrorHandler` catch it for you) if
  you truly need a new one-off message.
- Every HTTP request automatically gets an `Authorization` header and an
  `X-Correlation-Id` header via `authInterceptor`
  (`core/interceptors/auth.interceptor.ts`). The token is currently a stub
  — do not build a parallel auth mechanism; when Keycloak/OIDC lands, only
  `authInterceptor` and `authGuard` need to change (both are marked with
  `// TODO: integrate Keycloak / OpenID Connect here`).
- `authGuard` (`core/guards/auth.guard.ts`) currently allows every route.
  Leave it as-is until the Keycloak/OIDC integration job — don't add
  ad-hoc auth checks in individual feature components.

## Sass + strict-typing rules

- Component styles are `.scss`, not `.css` (`inlineStyleLanguage: scss` is
  set in `angular.json`; new components generated via `ng generate` inherit
  it). Use Sass variables/nesting for anything module-specific instead of
  hardcoding colors/spacing repeatedly.
- TypeScript strict mode is on repo-wide (`tsconfig.json`:
  `"strict": true"`, plus `noImplicitOverride`,
  `noPropertyAccessFromIndexSignature`, `noImplicitReturns`,
  `noFallthroughCasesInSwitch`, `strictTemplates`).
- `any` is banned (`@typescript-eslint/no-explicit-any: "error"` in
  `eslint.config.js`). Use `unknown` + narrowing, a proper interface/type, or
  generics — never widen with `any` to silence the compiler. `ng lint` must
  pass with zero errors before a module job is done.

## BFF datasource config

`bff/src/main/resources/application.yml` reads everything from environment
variables — **never hardcode credentials**:

| Env var | Purpose |
|---|---|
| `DB_URL` | JDBC URL (`jdbc:oracle:thin:@//host:port/service`) |
| `DB_USER` | DB username |
| `DB_PASSWORD` | DB password |
| `DB_SCHEMA` | Optional schema name, exposed as `ran360.db.schema` — pass it to `SimpleJdbcCall.withSchemaName(...)` if your procedures live outside the connection's default schema |
| `RAN360_CORS_ALLOWED_ORIGINS` | Comma-separated origins allowed to call `/api/**` (defaults to `http://localhost:4200`, the Angular dev server) |

## Git branch / PR convention

- One feature branch per module job: `feat/<module>` (e.g. `feat/baseline`,
  `feat/interferencia`). This skeleton lives on `feat/framework-skeleton`.
- Never push directly to `main`. Open a PR from your feature branch into
  `main`; update the same PR with follow-up commits rather than opening a
  new one for the same module.
- Commit in logical chunks (e.g. "add baseline DTOs + repository", then
  "add baseline routes + components") rather than one giant commit.
- Before opening/updating the PR: `ng build` and `ng lint` must pass on the
  frontend, `mvn -DskipTests package` must succeed on the BFF.

## Deployment

Both `bff/Dockerfile` and `frontend/Dockerfile` exist and build
successfully, but the actual deployment target (Tomcat WAR vs OpenShift) is
**TBD, pending architecture team confirmation** — see the comment at the
top of each Dockerfile. Don't assume either target when writing module
code; stick to the REST/DTO conventions above and deployment specifics can
be layered on later without touching module code.
