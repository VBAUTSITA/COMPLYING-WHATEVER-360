# Compliance Assessment — RAN 360 migration vs. Claro development standards

**Assessed:** 2026-08-28 · **Target:** `COMPLYING-WHATEVER-360`, all 9 branches
**Source of truth:** `whatever_360` (legacy Thymeleaf monolith)
**Assessed against:** the official Claro standards (see §1), not against this repo's
own `ARCHITECTURE.md`.

This supersedes `AUDIT_MIGRATION_REVIEW.md` (branch `audit/migration-review`,
PR #4). That audit was written **without** the official standards and scored the
migration against a reverse-engineered checklist. With the real documents in
hand, most of its "PASS" verdicts do not survive: it graded the work against the
repo's own conventions doc, which is itself non-compliant.

> **Bottom line.** The migration is well-built software that does not match the
> standard it has to be accepted under. The Angular tier is broadly compliant.
> The BFF is the wrong *shape* — wrong package base, wrong layering, no
> traceability, no tests, no versioning — and none of the security,
> audit, or delivery requirements exist at all. Nothing here is unfixable, but
> the BFF corrections are structural and get more expensive with every module
> merged. **Recommendation: do not merge PRs #1–#3 until §7.A is settled.**

---

## 1. Documents this was assessed against

| Doc | Version / date | Applies to | Applied here? |
|---|---|---|---|
| **Lineamientos de Arquitectura de Aplicaciones Web** | 2.0 — 29/05/2026 | The web application as a whole (front + BFF) | **Yes — fully** |
| **Estándar de Desarrollo de Servicios – SpringBoot** | 1.0 — 15/05/2026 | New Spring Boot REST services with business logic | **Yes — see §6 caveat** |
| **Estandares de Desarrollo Base de Datos** | 1.3 | Any component issuing SQL | **Yes — §5.22.2** |
| **Estándares Servicios REST con Lógica de Negocio** | 2.0 — 2017 (JEE8/EJB/WebLogic) | Legacy JEE services | Superseded in practice by the SpringBoot standard; used only where the two agree |
| **FOR-PO-GOC-001-012 EDS-Negocio** + **EJEMPLO API REST** | — | Service design template, URI and Java method naming | **Yes — naming only** |
| Estándar APACHE NIFI / Flujos NIFI | — | NiFi data flows | **N/A** — no NiFi in this project |

---

## 2. Scorecard

Legend: **FAIL** = required, absent or wrong · **PARTIAL** = present but incomplete
· **PASS** = meets the standard · **BLOCKED** = cannot be judged without an
architecture ruling.

### 2.1 Lineamientos de Arquitectura de Aplicaciones Web v2.0

| § | Requirement | Verdict | Evidence |
|---|---|---|---|
| 5.a | Frontend Angular | **PASS** | Angular 20.3, standalone + signals |
| 5.a | NPM libraries limited to the Claro-provided set | **BLOCKED** | Branches add `apexcharts`, `ng-apexcharts` (baseline), `@types/google.maps` + runtime Google Maps JS API (mapa). The sanctioned list is not in either repo |
| 5.a | Backend Spring Boot for BFF | **PASS** | Spring Boot 3.5.16 / Java 21 |
| 5.a | REST + OpenAPI | **PASS** | springdoc 2.8.17; every endpoint carries `@Operation` |
| 5.a | Sass for stylesheets | **PASS** | `styles.scss`, `inlineStyleLanguage: scss`, zero `.css` under `src/app` |
| **5.a** | **Use the Claro-provided archetypes** | **FAIL** | Plain Angular CLI workspace. No `shell-template`, no `mf-template*`, no module/native federation, no archetype lineage. Grep for `arquetipo`/`shell-template`/`module-federation` across all 9 branches: **zero hits** outside the audit file |
| 6.a | Modular architecture, single responsibility | **PASS** | Feature-per-directory both tiers |
| **6.b** | **Observability: one correlation id across the whole transaction lifecycle** | **PARTIAL** | Frontend sends `X-Correlation-Id` (`auth.interceptor.ts:20`); the BFF on `feat/framework-skeleton` never reads it. PR #7 adds a proper `CorrelationIdFilter` (MDC + response echo) — **unmerged**, and it is one id, not the 5 headers the SpringBoot standard mandates (§2.2) |
| 6.c | Layered; FE presentation-only; exactly one BFF | **PASS** | Single `ran360-bff`; no business logic in components |
| **6.c.ii** | **The app must consume the BFF through 3scale** | **FAIL** | No 3scale config, route, or reference anywhere. Frontend calls the BFF directly via `bffBaseUrl` |
| 6.d.i–ii | High availability / geo-redundancy | **FAIL** | No deployment manifests at all. Both Dockerfiles state the target is "TBD — pending architecture team confirmation" |
| 6.d.iii | Domain names, never IP addresses | **PASS** | Zero non-localhost IPv4 literals across all branches; DB endpoint from `DB_URL` |
| 6.d.iv | Stateless | **PASS** | No `HttpSession` / `@SessionAttributes` anywhere |
| **7.a** | **User authentication via OpenID Connect / Keycloak** | **FAIL** | `authGuard` is `() => true` (`core/guards/auth.guard.ts:9`). Token is the literal string `'stub-token'`. The BFF validates nothing — no resource-server config, no `spring-boot-starter-oauth2-resource-server`. **Every `/api/**` endpoint, including the mapas file upload, is unauthenticated** |
| **7.b** | **Authorization through SIASEG ("Claro Accesos")** | **FAIL** | Grep for `SIASEG`/`siaseg` across all 9 branches: **zero hits.** Not implemented, not deferred, not mentioned. Legacy has real roles (`ROLE_USER`/`ROLE_ADMIN`/`ROLE_CONSULTOR`, `WebSecurityConfig.java:51-81`) that are simply gone |
| **7.c** | **SSO integrated** | **FAIL** | Depends on 7.a; nothing exists |
| **7.d** | **Only one session per user** | **FAIL** | No session-concurrency control anywhere |
| 7.e | Protection against XSS / CSP / CSRF | **PARTIAL** | Angular default sanitization in force; zero `innerHTML` / `bypassSecurityTrust`. But **no CSP header** — `frontend/nginx.conf` serves the SPA with no `Content-Security-Policy`. CSRF posture is undefined while the bearer token is a stub |
| 7.f | Logging without sensitive data | **PASS** | No credentials or PII in log statements |
| **7.g** | **Trackdb audit trail: every option logged, all inputs stored as JSON** | **FAIL** | Nothing on the default branch. PR #8 adds an `AuditService` interface + `NoOpAuditService` — **no sink, and zero call sites.** No module records anything |
| 7.h | External dependency vulnerability scanning | **FAIL** | No scanning config, no SCA step, no CI at all |
| **7.i** | **Frontend stores no secrets; BFF manages them via Vault / OpenShift Secrets** | **PARTIAL** | No secrets committed today (only `'stub-token'` and an empty `googleMapsApiKey: ''`). But there is **no Vault/Secrets integration** — grep for `vault`: zero hits — and `environment.ts` is staged to receive a Maps key in the front end, which §7.i forbids |
| 8.a | One code base for all environments | **PASS** | Env vars only; no per-environment branching |
| **8.b** | **CI/CD automation** | **FAIL** | **No `.github/workflows` on any of the 9 branches.** No pipeline, no build gate, no automated anything |
| 8.c | Dependencies declared completely and explicitly | **PASS** | `pom.xml` / `package.json` complete; versions pinned |
| 8.d | Modules + lazy loading | **PASS** | Every feature is `loadChildren`/`loadComponent` (`app.routes.ts:21-40`) |
| 8.e | Dependency injection | **PASS** | Constructor injection (BFF), `inject()` (frontend) |
| 8.f | Global `ErrorHandler`; in-form validation; user-facing messages; no `console.log`; leveled logging service | **PASS** | `GlobalErrorHandler` registered (`app.config.ts:20`); `LoggingService` with debug/info/warn/error; `no-console` is an ESLint **error**. In-form validation only exercised by the mapas upload, but nothing violates the rule |
| 9.a | Standardized naming | **PARTIAL** | Consistent within the repo, but does not follow the Claro Java method-verb convention — see §2.3 |
| 9.b | Project structure, independent module compilation | **PASS** | `core/` vs `features/`; per-module routers |
| 9.c | Component = template + styles + TypeScript | **PASS** | Every non-placeholder component is a 3-file trio |
| 9.d | Minimize `any` | **PASS** | `strict: true` + `strictTemplates`; `no-explicit-any` as an ESLint error; zero occurrences |
| 9.e | Angular Style Guide | **PASS** | Standalone components, signals, kebab-case files |
| 10 | Archetypes (shell + microfronts) | **FAIL** | Same as §5.a above |

### 2.2 Estándar de Desarrollo de Servicios – SpringBoot v1.0

> Scope caveat in §6 — read it before treating this table as final.

| § | Requirement | Verdict | Evidence |
|---|---|---|---|
| **6.1** | **Package base `pe.com.claro.<dominio>.<torre>.<servicio>`** | **FAIL** | The BFF uses `com.claro.ran360.bff`. Wrong root (`com.claro` vs `pe.com.claro`), no domain, no business tower |
| **6.1** | **Package layout: `canonical/{header,request,response,type}`, `common/{constantes,excepcion,util}`, `config`, `controller`, `repository`, `integration`, `service/impl`, `servlet`** | **FAIL** | Actual layout is feature-first: `bff/<module>/{Controller,Service,Repository,dto/}`. Grep for `canonical`: **zero hits on every branch.** No `constantes` class, no `integration` layer, no `service.impl` split |
| **8** | **Business logic in `service` interfaces + `service.impl` classes** | **FAIL** | All five services are concrete classes with no interface: `BaselineService`, `BookRruService`, `InterferenciaService`, `MapaService`, `MapasService` |
| 8 | Controllers contain no business or persistence logic | **PASS** | Controllers only delegate |
| 8 | Class names `*Controller` / `*Service` / `*Repository` | **PASS** | Consistent |
| **8** | **Route, header, log-message and parameter literals centralized in a constants class** | **FAIL** | Literals are inline in annotations and SQL strings throughout |
| 8 | DI by constructor | **PASS** | Throughout |
| **9.1** | **Mandatory trace headers: `idTransaccion`, `msgid`, `timestamp`, `userId`, `accept`** | **FAIL** | None. No `@RequestHeader` on any controller. Grep for `idTransaccion`/`msgid`: **zero hits.** The frontend sends `X-Correlation-Id` only |
| **9.2** | **Mandatory log messages: operation start, headers + body, validations, DB interaction (JNDI/owner/package/SP/params), errors, response, end + total elapsed ms** | **FAIL** | **Exactly two classes in the entire BFF use SLF4J:** `ApiExceptionHandler` and (on the mapa branch) `MapasService`. No controller logs start, end, elapsed time, request, or response. No repository logs its DB interaction |
| **9.3** | **`logback.xml` with RollingFileAppender, retention, standard pattern** | **FAIL** | No `logback.xml` on any branch. Logging is `application.yml` levels only |
| 9.4 | No credentials/tokens in logs; full stack trace on technical errors | **PASS** | `log.error` with exception in the generic handler |
| 10 | Explicit `@Transactional` for atomic DB changes | **N/A** | All migrated operations are reads, plus one file upload |
| **11** | **Typed exceptions: `NoExitoException` (validation), `DBException` (database)** | **PARTIAL** | Only `NotFoundException` exists. No validation or DB exception types |
| **11.1** | **Canonical response codes: `0/1/2` functional, `-1/-2/-3` technical, carried in `responseAudit` with `idTransaccion`, `codigoRespuesta`, `mensajeRespuesta`** | **FAIL** | The BFF returns raw `List<Dto>` on success and `ApiError(timestamp, status, error, message, details)` on failure. Grep for `responseAudit`: **zero hits.** Contract does not match |
| 12 | Maven build | **PASS** | Maven, Spring Boot parent |
| 12 | WAR packaging + `ServletInitializer` when deploying to an app server | **BLOCKED** | Currently JAR. Depends on the WebLogic-vs-OpenShift ruling (§6) |
| 12 | No DB credentials in source | **PASS** | All from env vars |
| **12.1** | **Base dependencies: `lombok`, `commons-lang3`/`commons-collections4`, `ojdbc8`** | **FAIL** | No Lombok, no commons. Uses `ojdbc11` 23.26.2 (arguably an improvement, but it is a deviation to declare) |
| **16** | **Unit tests: controller, service, repository; Mockito; Surefire; JaCoCo coverage** | **FAIL** | **Zero test files on all 9 branches.** No `src/test`, no `*.spec.ts`, no JaCoCo, no Surefire config, no Sonar |
| **17** | **Versioned base route `/api/<x>/v1.0.0/<y>/`** | **FAIL** | Routes are `/api/baseline`, `/api/interferencia`, `/api/mapa`, `/api/mapas`, `/api/datafill` — **no version segment anywhere** |
| 19 | CI must compile, test, cover, analyze statically, package | **FAIL** | No CI |
| 20.2 | *Checklist de revisión técnica* — 10 items | **3 of 10** | Passes: controller has no business logic · service orchestrates · repository concentrates DB access. Fails: canonical request/response · responseAudit · traceability · externalized JNDI/SP/owner/timeouts · unit tests · Maven test+coverage+packaging. (Security item passes — no credentials in code) |

### 2.3 Naming conventions (EDS-Negocio + EJEMPLO API REST)

| Requirement | Verdict | Evidence |
|---|---|---|
| Java method names begin with `insertar` / `actualizar` / `eliminar` / `buscar` / `obtener` | **FAIL** | Actual: `graph01()`, `graph02()`, `list()`, `legal()`, `markers()`, `sites()`, `markers5G()`, `plotConstruccion()`, `sync()`, `listTarjetas()`, `historicoByInterId()`, `detailByHistId()`. **Not one method follows the convention** |
| URI resource segments lowercase, `snake_case` for multi-word | **PARTIAL** | Mostly single-word and fine, but `/markers-5g`, `/plot-construccion`, `/book-general/{id}/tarjetas` use kebab-case; the standard's examples are `snake_case` (`/materiales/reserva_serie`, `/localizaciones/centro_poblado`) |
| Artifact named `claro-[torre]-[servicio]-resource` | **FAIL** | Artifact is `com.claro.ran360:bff` |
| Service version `<principal>.<menor>.<actualización>` | **PARTIAL** | `0.1.0-SNAPSHOT` — right shape, but not tied to a published API version since there is none |

### 2.4 Estandares de Desarrollo Base de Datos v1.3

| § | Requirement | Verdict | Evidence |
|---|---|---|---|
| **5.22.2** | **"Se usarán Stored Procedures para codificar todas las sentencias SQL, el uso de sentencias SQL en el lado del cliente debe ser totalmente evitado."** | **FAIL** | Client-side SQL in **three of four** modules — see §3.4 |
| 5.22.2 | Updates run inside transactions | **N/A** | No write operations migrated except the file upload |
| 5.22.2 | Developers must ensure SQL is optimized | **PARTIAL** | `SELECT *` in the interferencia queries (inherited verbatim from legacy) |

---

## 3. What went wrong — by theme

### 3.1 The BFF was built to the wrong blueprint

This is the single largest finding. `ARCHITECTURE.md` was written at the start of
the project as the internal contract, and every module job built faithfully
against it. But `ARCHITECTURE.md` was **not derived from the Claro standards** —
it invents its own package base, its own layering, its own error contract and
its own URL scheme. The result is a codebase that is internally consistent and
externally non-conformant.

Concretely, a compliant BFF and this BFF disagree on:

| Dimension | Standard requires | This repo has |
|---|---|---|
| Package base | `pe.com.claro.<dominio>.<torre>.<servicio>` | `com.claro.ran360.bff` |
| Layering | `canonical` / `common` / `controller` / `service` + `service.impl` / `repository` / `integration` | `<module>/{Controller,Service,Repository,dto}` |
| Service tier | interface + `Impl` | concrete class only |
| Request/response | canonical models + `responseAudit` | raw DTO lists + `ApiError` |
| Error codes | `0/1/2`, `-1/-2/-3` | HTTP status codes |
| URL | `/api/<x>/v1.0.0/<y>/` | `/api/<module>` |
| Constants | centralized `constantes` class | inline literals |

None of these are bugs. All of them are rework, and every merged module
multiplies the cost. **This is why §7.A says settle the shape before merging.**

### 3.2 Security is not deferred — it is absent

The previous audit called the auth gap "an explicit, well-engineered deferral."
Against the real standard that framing is too generous. §7 of the Lineamientos
lists five security requirements. **Four of them have no implementation and no
TODO:**

- **7.a Keycloak/OIDC** — has a TODO, in exactly the right two files. Fair.
- **7.b SIASEG authorization** — no code, no TODO, no mention on any branch. The
  legacy app has three working roles and a full URL-to-role matrix
  (`WebSecurityConfig.java:51-81`). That matrix has not been carried anywhere,
  and there is no artifact recording that it needs to be.
- **7.c SSO** — nothing.
- **7.d One session per user** — nothing.
- **7.i Vault/Secrets** — nothing.

The practical state today: `authGuard` returns `true` unconditionally, the
Authorization header is the string `'stub-token'`, and the BFF has no
resource-server configuration. **Every endpoint is open, including
`POST /api/mapas/archivos`, which writes an uploaded file to disk.** Combined
with `allowCredentials(true)` in `CorsConfig`, this is not a state any
production gate should pass.

### 3.3 Traceability and audit — the standard's two hardest requirements are the two least implemented

The SpringBoot standard devotes an entire section (§9) to traceability and makes
it "obligatoria para todos los servicios." What it asks for:

- five mandatory headers — **zero implemented**
- seven mandatory log events per operation — **zero implemented**
- `logback.xml` with rolling policy and a prescribed pattern — **absent**
- `idTransaccion` in every log line — **absent**

Two classes in the entire BFF log anything at all. A production incident on this
service today would leave no trace of which user called what with which inputs.

Independently, Lineamientos §7.g requires a **Trackdb audit record for every
option with all inputs stored as JSON**. PR #8 adds an interface and a no-op
implementation. Nothing calls it. That is a placeholder for compliance, not
compliance — and it should not be mistaken for closing the gap.

### 3.4 Data access contradicts the DB standard in three of four modules

DB standard §5.22.2 is unambiguous: all SQL belongs in stored procedures, and
client-side SQL "debe ser totalmente evitado."

| Module | Data access | §5.22.2 |
|---|---|---|
| datafill *(sample only)* | `SimpleJdbcCall` → `SYNC_DATAFILL_4G` | **Compliant** |
| baseline | `JdbcTemplate` + inline `SELECT` strings | **Violation** |
| interferencia | `JdbcTemplate` + inline `SELECT *` strings | **Violation** |
| mapa / mapas | JPA + Hibernate | **Violation** (and adds an ORM the standard never contemplates) |

Each deviation is documented in a class comment and each is *locally* reasonable
— the legacy code really does read views directly, and rewriting it as stored
procedures was outside those jobs' scope. But the aggregate result is that **the
only module following the mandated pattern is the fabricated sample**, and that
sample calls `LIST_BOOK_TARJETAS`, a procedure that **does not exist in the
legacy source** (`BookRruRepository.java:34-37` admits it is "illustrative"). It
nonetheless ships as a live, Swagger-documented endpoint that will fail against
the real database.

Migrating the remaining ~20 modules under §5.22.2 means **writing stored
procedures for logic that is currently inline SQL** — a database work stream that
does not exist in any plan, branch, or ticket today.

### 3.5 No tests, no CI, no coverage — on any branch

- Zero `src/test/java` files. Zero `.spec.ts` files. Across all 9 branches.
- No JaCoCo, no Surefire config, no Sonar.
- No `.github/workflows`. Nothing runs automatically on push.

SpringBoot standard §16 requires unit tests per controller, service and
repository, and §19 says explicitly: *"No omitir pruebas unitarias por tratarse
de servicios simples."* Lineamientos §8.b requires CI/CD. The technical checklist
(§20.2) ends with *"Build: Maven ejecuta pruebas, cobertura y empaquetado
correctamente"* — which cannot pass, because there is nothing to run.

This also means every compliance claim in this document and in the previous audit
is **static analysis only**. Nothing in this repository has been proven to run.

### 3.6 Delivery and platform requirements are entirely unaddressed

3scale consumption (§6.c.ii), OpenShift deployment, high availability (§6.d.i),
geo-redundancy (§6.d.ii), Vault/Secrets (§7.i), dependency vulnerability scanning
(§7.h) — none of these exist in any form. Both Dockerfiles openly state the
deployment target is undecided. For a project whose stated purpose is production
acceptance, the entire production story is still blank.

### 3.7 Migration coverage is far smaller than the branch count suggests

| | Legacy | Migrated | % |
|---|---|---|---|
| Module packages | 24 | 3 (+1 sample) | ~13% |
| Request mappings | 256 | 18 | ~7% |
| Controllers | 41 | 6 | ~15% |
| Thymeleaf templates | 118 | ~12 screens replaced | ~10% |

And **nothing has merged.** All 8 PRs are open; no single branch contains more
than one module. The integration risk — three modules that have never coexisted
in one build, two of which change shared files (`pom.xml`, `application.yml`,
`ApiExceptionHandler`, `package.json`) — has not been tested even once.

Meanwhile the legacy app is still moving: `whatever_360` branch
`claude/excel-builder-java8-0gn63n` (2026-07-15) adds two entirely new modules
(`valorizacion`, `excelreport`, ~3,200 lines) that no migration branch knows
about.

---

## 4. What is genuinely right

Stated plainly, because it is real and it is worth keeping through the rework:

- **The frontend is close to compliant.** Aside from the archetype question and
  the NPM list, the Angular tier meets Lineamientos §8.f, §9.a–e almost in full:
  global `ErrorHandler`, leveled `LoggingService`, lazy modules, component trios,
  strict typing, Sass.
- **Hygiene is enforced by tooling, not by convention.** `no-console` and
  `no-explicit-any` are ESLint **errors**; TypeScript strict mode and
  `strictTemplates` are on. These are the rules teams usually claim and violate;
  here they are mechanically true.
- **Configuration externalization is correct** (§8.a, §12): every datasource,
  CORS origin and upload path comes from an environment variable. No credentials
  in source. No IP literals anywhere (§6.d.iii).
- **Error handling is architecturally sound on both tiers** — one Angular
  `ErrorHandler`, one `@RestControllerAdvice`, user-safe messages out, technical
  detail to logs only. The *shape* of the error body is wrong (§2.2 §11.1) but
  the design is right and cheap to re-shape.
- **Fidelity discipline on interferencia is exemplary.** SQL preserved
  byte-equivalent; the legacy `/legal` quirk preserved *with an explanatory
  comment* rather than silently "fixed"; genuine template bugs fixed *with notes*
  in both code and PR. That is exactly the behavior a migration needs.
- **The four `fix/*` branches (PRs #5–#8) are all correct fixes.** They should be
  merged or carried forward regardless of what happens to the architecture
  question — particularly PR #5, which prevents a guaranteed runtime failure.

---

## 5. Carried forward from the previous audit — still true

Two findings from `AUDIT_MIGRATION_REVIEW.md` are unaffected by the real
standards and remain open:

1. **`MarkerEntity` / `Marker5GEntity` will throw ORA-00904 on first call.**
   Hibernate's implicit naming strategy does not reproduce ~36 digit-suffixed
   legacy columns (`dlPrbUtil700` → `DL_PRB_UTIL700`, not `DL_PRB_UTIL_700`).
   Fixed in PR #5 (unmerged). **Merge this regardless of everything else.**
2. **Legacy `GET /api/pointsFull` was dropped silently** — no equivalent, no
   out-of-scope note. Restored in PR #6 (unmerged).

---

## 6. A conflict I cannot resolve, and it changes the answer

**The two standards describe two different platforms.**

- **Lineamientos v2.0** (29/05/2026) — the newer document, and explicitly about
  web applications — describes **OpenShift, containers, Keycloak, 3scale,
  microfronts and archetypes**.
- **Estándar SpringBoot v1.0** (15/05/2026) describes **Oracle WebLogic 12.2.1,
  WAR packaging, JNDI datasources, Spring Boot 2.0.5, `ojdbc8`, and file logs
  under `/logs-apps/`**.

These cannot both be satisfied by one artifact. A container on OpenShift does not
have a WebLogic JNDI datasource; a WAR on WebLogic is not a 3scale-fronted
container workload.

There is also a scope question: the SpringBoot standard's stated scope is
*"servicios Java… que contengan lógica de negocio,"* while the Lineamientos treat
the **BFF** as a distinct component. A reasonable reading is that the SpringBoot
standard governs business services and the BFF is only bound by the Lineamientos.
An equally reasonable reading is that this BFF holds real business logic (it owns
all the SQL) and is therefore in scope.

**This ruling changes roughly half of §2.2.** If the BFF is out of the SpringBoot
standard's scope, then the package base, canonical models, `responseAudit`,
five-header traceability, Logback file appenders and `/v1.0.0/` versioning
findings all fall away, and the BFF's remaining gaps are tests, CI, auth, audit
and 3scale. If it is in scope, the BFF needs structural rework.

**I have assessed against both and marked every finding, so the ruling can be
applied without re-auditing.** But it must be obtained before anyone starts
fixing §2.2, or the work will be done twice.

---

## 7. Recommended order of work

### A. Settle before merging anything (architecture team decisions)

1. **Archetypes** — is a plain Angular CLI app acceptable for an internal tool,
   or must the frontend be rebuilt on `shell-template` + `mf-template*`? This is
   foundation-level and gets more expensive per merged module.
2. **BFF scope** — does the SpringBoot standard bind this BFF? (§6 above.)
3. **Deployment target** — OpenShift container or WebLogic WAR? Everything about
   packaging, logging and datasource configuration follows from this.
4. **NPM sanctioned list** — are `apexcharts`, `ng-apexcharts`,
   `@types/google.maps` and the runtime Google Maps JS API permitted?
5. **DB §5.22.2** — must the remaining ~20 modules be migrated behind stored
   procedures? If yes, a database work stream needs to be opened now, because it
   is currently in nobody's plan.

### B. Merge immediately, independent of A

6. **PR #5** — the column-mapping fix. Prevents a guaranteed production failure.
7. **PR #6** — restores the dropped `pointsFull` endpoint.
8. **PR #7** — correlation-id filter. Partial credit on §6.b either way.

### C. Non-negotiable regardless of every ruling above

9. **Authentication and authorization** (§7.a–d) — Keycloak/OIDC on both tiers,
   plus the SIASEG integration nobody has scoped. Start by recovering the legacy
   role matrix from `WebSecurityConfig.java:51-81` before it is lost.
10. **Trackdb audit** (§7.g) — a real sink and real call sites, not an interface.
11. **Tests + CI/CD** (§8.b, §16, §19) — no pipeline exists; nothing in this repo
    has ever been proven to run.
12. **Secrets via Vault / OpenShift Secrets** (§7.i) — before any real API key is
    committed anywhere near `environment.ts`.
13. **CSP headers** in `nginx.conf` (§7.e).
14. **Quarantine or delete the fabricated `LIST_BOOK_TARJETAS` endpoint** before
    the real datafill job starts.

### D. Then, and only then

15. Resume module migration. At ~7% of legacy endpoints migrated and the legacy
    app still growing, the remaining scope is the large majority of the work —
    and it should not be built twice on a shape that has not been ratified.

---

## 8. Method and limits

Every verdict above is grounded in the checked-out contents of all 9 branches of
`COMPLYING-WHATEVER-360` and the read-only source in `whatever_360`. Where a
verdict says "zero hits", a case-insensitive grep was run across `bff/`,
`frontend/src/` and the markdown of every branch.

**No code was executed.** No build, no test run, no database. The repository
contains no tests and no CI, so no dynamic verification was possible. Findings
concerning runtime behavior — notably the ORA-00904 column mapping — are derived
from reading Hibernate's naming strategy against the legacy field names, not from
observing a failure.

This document is the only artifact; no application code was changed.
