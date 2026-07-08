# Audit: Migration Compliance Review (all branches)

**Scope.** Read-only audit of `COMPLYING-WHATEVER-360` (migration target) against
`whatever_360` (legacy source of truth) and the *Lineamientos de Arquitectura de
Aplicaciones Web* v2.0 checklist (G1–G28) plus fidelity checks (F1–F5).
Audited on 2026-07-08. Every branch of the target repo was checked out and read;
the legacy repo was read only. No application code was changed by this audit —
this file is the only artifact.

**Note on the audit branch base:** the job spec said to create
`audit/migration-review` from `main`, but **this repo has no `main` branch**.
The default branch (per `origin/HEAD`) is `feat/framework-skeleton`, so the audit
branch was created from it. All three module PRs (#1, #2, #3) already flag the
missing `main` and are open against `feat/framework-skeleton` for the same reason.

---

## 1. Branch map

| Branch | Latest sha | Date (UTC) | Carries | State |
|---|---|---|---|---|
| `feat/framework-skeleton` *(default)* | `6cce8ff` | 2026-07-01 08:52 | Angular shell scaffold, Spring Boot BFF scaffold, **datafill BFF reference sample**, Dockerfiles, `ARCHITECTURE.md` | Base for all module branches |
| `claude/hopeful-cerf-bsyuwj` | `13fca1c` | 2026-07-01 09:59 | **baseline** module (BFF `0651028` + Angular `13fca1c`) | Open PR [#1](https://github.com/VBAUTSITA/COMPLYING-WHATEVER-360/pull/1) → `feat/framework-skeleton` |
| `feat/module-interferencia` | `2f473e1` | 2026-07-01 10:13 | **interferencia** module (BFF `03aebb4` + Angular `2f473e1`) | Open PR [#2](https://github.com/VBAUTSITA/COMPLYING-WHATEVER-360/pull/2) → `feat/framework-skeleton` |
| `claude/happy-allen-tcr7rv` | `aa557f5` | 2026-07-01 11:04 | **mapa + mapas** modules (BFF `d0717a1`, `b8e0eb4` + Angular `aa557f5`) | Open PR [#3](https://github.com/VBAUTSITA/COMPLYING-WHATEVER-360/pull/3) → `feat/framework-skeleton` |

No module is split across branches: each module branch stacks directly on the
skeleton and the three module branches are mutually independent (verified with
`git log --graph --all`). **Nothing has merged anywhere yet** — the three module
PRs are all open, so today no single branch contains more than one module.

Modules migrated so far: **baseline (dashboard only), interferencia (read views),
mapa/mapas, datafill (BFF reference sample only — no real migration yet)**.
Legacy modules with no migration started (not claimed by any branch): baseline5g,
baseline5g4g, baseline maestro/generador/parametros, cuentas, dashboard-kpi,
inventario (all variants), libreria, pap/reportes 01–04, sectores, seguimiento,
sbsecurity (login).

---

## 2. Per-module scorecards

Legend: PASS / FAIL / PARTIAL / DEFERRED (explicit TODO or scope note) / N/A /
UNKNOWN. Repo-wide items (G1–G6, G8–G19, G22, G27) are assessed once in §3 and
inherited by every module; the tables below call them out only where a module
adds evidence or deviates.

### 2.1 Module: baseline — branch `claude/hopeful-cerf-bsyuwj`

| Check | Verdict | Evidence |
|---|---|---|
| G3 OpenAPI | PASS | All 5 endpoints have `@Operation` + `@Tag` — `bff/.../baseline/BaselineController.java:24,33-59` |
| G4 Sass | PASS | `frontend/src/app/features/baseline/dashboard/baseline-dashboard.scss` (81 lines, no `.css`) |
| G7 modularity | PASS | Self-contained feature dir + own `baseline.routes.ts`; BFF package `com.claro.ran360.bff.baseline` |
| G16 logging | PASS | Component injects `LoggingService` (`baseline-dashboard.ts:4,32`); no `console.*` in module |
| G20 error handling | PASS | Errors fall through to `GlobalErrorHandler`; component also sets a `loadError` signal (`baseline-dashboard.ts:35`) |
| G21 form validation | N/A | Dashboard is read-only; legacy baseline CRUD (maestro/generador/parametros) **was not in this job's scope and remains unmigrated** — see §2.5 |
| G22 constructor/`inject` DI | PASS | `BaselineService`/`BaselineRepository` constructor injection; FE uses `inject()` |
| G23 lazy loading | PASS | `app.routes.ts:21-24` `loadChildren` → `baseline.routes.ts` |
| G26 component trio | PASS | `baseline-dashboard.{html,scss,ts}` |
| G27 no `any` | PASS | grep for `: any|<any>|as any` over the branch: zero hits |
| F1 endpoint parity | PASS (path renamed, documented) | Legacy `/baseline/data/graph01..05` (`BaselineController.java:78-106` legacy) → `/api/baseline/graph01..05`. `/main`, `/dash` are Thymeleaf views replaced by the Angular route. The dropped `/data` segment deviates from ARCHITECTURE.md's "mirror legacy prefixes" (§`/api` URL convention) but is documented in PR #1 |
| F2 SQL fidelity | PASS | Same five views `vw_plani_baseline_dash01..05`, same columns — `BaselineRepository.java:30-63` vs legacy `Baselinegraph01..05` `@Table` annotations |
| F3 behavior | PASS | `findAll()` semantics preserved (unordered full read per view) |
| F4 no invented data | PASS | Every DTO field traces to a legacy entity field; chart colors `#c3393d/#b2a4c4/#da272c` and ApexCharts trace to legacy `templates/baseline/dashboard.html:298,363` |
| F5 deviations documented | PASS | camelCase rename of `graph04` fields documented in PR #1 body; repository-pattern choice documented in `BaselineRepository.java:13-19` class comment |

### 2.2 Module: interferencia — branch `feat/module-interferencia`

| Check | Verdict | Evidence |
|---|---|---|
| G3 OpenAPI | PASS | All 5 endpoints `@Operation` — `InterferenciaController.java:30-57` |
| G4 Sass | PASS | 5 component `.scss` files + shared `model/_interferencia-table.scss` partial |
| G7 modularity | PASS | 5 components + shared column config `model/interferencia-columns.ts` |
| G16 logging | PASS | `interferencia.service.ts` logs via `LoggingService.debug` on every call |
| G20 error handling | PASS | Missing hist id → `NotFoundException` → shared `ApiExceptionHandler` (`InterferenciaService.java:32-35`) |
| G21 form validation | N/A (scope) | **Read-only migration**: legacy add/update/delete/guarda/actualiza form flows explicitly out of scope — `InterferenciaController.java:16-17` class comment + PR #2 body |
| G23 lazy loading | PASS | `interferencia.routes.ts` — 5 lazy `loadComponent` routes |
| G26 component trio | PASS | list / legal / historico-list / historico-by-id / detail each have `.html/.scss/.ts` |
| G27 no `any` | PASS | zero grep hits |
| F1 endpoint parity | PARTIAL (documented) | 5 of 11 legacy endpoints migrated (`/list`, `/list/hist`, `/hist/{id}`, `/hist/id/{id}`, `/legal`). Omitted: `/main` (menu view — superseded by Angular nav), `/add`, `/guarda`, `/actualiza`, `/update/{id}`, `/delete/{id}` — **all explicitly declared out of scope** in code and PR #2. Nothing disappeared silently |
| F2 SQL fidelity | PASS | All four queries in `InterferenciaRepository.java:22-56` are byte-for-byte equivalent to legacy `InterferenciaDaoImpl.java:26-99` (same `to_char` projections, same `ORDER BY fecha_historial DESC`, same tables `opti_interfreq_saved`/`_hist`) |
| F3 behavior (incl. the known `/legal` case) | PASS | **The legacy `/legal` quirk — querying the same `opti_interfreq_saved` set as the main list (`InterferenciaDaoImpl.java:66-77`) — is preserved-with-a-comment**: `InterferenciaService.java:38-41` ("legal-view bug/feature aside… queries the same OPTI_INTERFREQ_SAVED set"). Legacy template header/cell bugs were *fixed-with-a-note*: `interferencia-columns.ts:8-14` in-code + PR #2 "Note on source oddities" |
| F4 no invented data | PASS | `InterferenciaDto` (38 fields) ⊂ legacy `Interferencia` model (42 fields incl. transients); `InterferenciaLegalDto` 11 fields = the 11 columns of legacy `interferencia_legal.html` 1:1 |
| F5 deviations documented | PASS | In-code (controller/service/columns comments) **and** PR #2 body |

### 2.3 Module: mapa + mapas — branch `claude/happy-allen-tcr7rv`

| Check | Verdict | Evidence |
|---|---|---|
| G3 OpenAPI | PASS | `MapaController.java:32-51` (4 endpoints), `MapasController.java:38-49` (2 endpoints, incl. multipart schema annotations) |
| G4 Sass | PASS | `mapa-map.scss`, `mapa-capas.scss` |
| G6 library scope | UNKNOWN | Adds `@types/google.maps` (devDep) and loads the **Google Maps JavaScript API** at runtime (`google-maps-loader.service.ts:33-36`) — mirrors legacy, but whether Google Maps is on the Claro-sanctioned list needs confirmation |
| G15 XSS | PASS | No `innerHTML`/`bypassSecurityTrust`; script injection centralized in one loader service |
| G18 no FE secrets | PARTIAL | `environment*.ts` add `googleMapsApiKey: ''` with TODOs. A Maps *browser* key is by design public/referrer-restricted, but the standard's "no keys in the front" wording means the architecture team should confirm this pattern before a real key is committed — recommend build-time injection, never a committed value |
| G20 error handling | PASS | Branch **adds** `MaxUploadSizeExceededException`→413 and `MissingServletRequestParameterException`→400 handlers to the shared `ApiExceptionHandler` (diff vs skeleton, lines 44-58 on this branch) |
| G21 form validation | PARTIAL | Upload form exists (`mapa-capas.ts`); required-field enforcement present, but BFF-side `@Valid` bean validation is not applied to the multipart params (they're `@RequestParam`s; missing-param → 400 via the new handler) |
| G23 lazy loading | PASS | `mapa.routes.ts` — `/mapa` and `/mapa/capas` lazy components |
| G27 no `any` | PASS | zero grep hits; `tsconfig.app.json` adds `"types": ["google.maps"]` for strict typing |
| **F2 SQL fidelity** | **FAIL** | **`MarkerEntity` and `Marker5GEntity` use camelCase fields with implicit column mapping, which does NOT reproduce the legacy column names for ~36 digit-suffixed columns.** Details in §4 Top Risk #1 |
| F1 endpoint parity | PARTIAL | `/mapa/sectores` view → Angular `/mapa` + 4 REST endpoints (markers/sites/markers-5g/plot-construccion) ✓. `/mapas/listar`, `/listar-admin` → `GET /api/mapas/archivos` ✓; `/mapas/subir` → `POST /api/mapas/archivos` ✓; `/mapas/descargar/{id}`, `/eliminar/{id}` out of scope **with note** (`MapasController.java:24-25` + PR #3) ✓. **But legacy `DataController`'s `GET /api/points`, `/api/pointsCapas`, `/api/pointsFull` (legacy `DataController.java:28-41`) are not mentioned anywhere: `/points` and `/pointsCapas` are functionally covered by `/api/mapa/markers` and `/sites`, yet `GET /api/pointsFull` (entity `MarkerFull`, view `VW_PLAN_MAP_SITES_MAS_SECTORES`) has NO migrated equivalent and NO out-of-scope note — it silently disappeared. That is a finding** |
| F3 behavior | PARTIAL | Upload preserved closely (UUID-8 prefix + `mapas_cargas` subdir — `MapasService.java:23-30` comment). Two changes: (a) upload base dir now env-var (`RAN360_MAPAS_UPLOAD_DIR`) instead of `getRealPath` — documented in-code + PR; (b) **`fecha_carga` is now stamped server-side** instead of accepted from the client — documented in PR #3 but **not** in the class comment; (c) legacy admin-vs-user listing distinction (`listar` vs `listar-admin`, same data, different template) collapsed into one endpoint — reasonable, PR notes both views were read |
| F4 no invented data | PASS (fields) / FAIL (column names) | Field-for-field parity verified: `MarkerEntity` 106 fields = legacy 106 active fields (legacy's 107th, `habilitado`, is commented out at legacy `Marker.java:136`). `MarkerDto` mirrors all 106. But the *effective* column names diverge — see F2 |
| F5 deviations documented | PARTIAL | Upload-dir, JPA-exception, key-TODO all documented. `fecha_carga` change PR-only; **column-name divergence and `pointsFull` omission documented nowhere** |

### 2.4 Module: datafill — `feat/framework-skeleton` (reference sample only)

| Check | Verdict | Evidence |
|---|---|---|
| Migration status | **NOT MIGRATED** (sample only) | ARCHITECTURE.md:36 calls `bff/.../datafill` the "reference module"; the Angular side is still `datafill-placeholder.ts`. The real legacy module (`BookRruController` ~10 endpoints, `SyncController` 3 endpoints, `DF4GRepositories` with ~20 native queries, 10 Thymeleaf templates) has no migration branch |
| F4 no invented data | PARTIAL (flagged) | `SYNC_DATAFILL_4G` is real (legacy `SyncController.java:63`). **`LIST_BOOK_TARJETAS` (`BookRruRepository.java:37`) does not exist in the legacy source** — legacy reads `DF4G_BOOK_TARJETA` via JPA, not a procedure. The code marks it "Illustrative: adapt the procedure name…" (`BookRruRepository.java:34-35`), so it is an acknowledged placeholder — but it ships in a live, Swagger-documented endpoint (`GET /api/datafill/book-general/{id}/tarjetas`) that will fail against the real DB. Should be clearly quarantined or removed when the real datafill job starts |
| G3/G20/G22 | PASS | Both endpoints have `@Operation`; constructor injection; errors via shared handler |

### 2.5 Explicitly unmigrated legacy surface (for the record)

The following legacy endpoints inside *partially* migrated modules have no
equivalent and are **not** covered by any out-of-scope note:

- `GET /api/pointsFull` (mapa) — see F1 above. **Silent.**
- Baseline non-dashboard endpoints (`baselinedata`, `maestro`, `clase/parametro`
  lists and details — legacy `baseline/generador`, `baseline/maestro`,
  `baseline/list/parametros` packages): PR #1's title scopes the job to the
  dashboard, but there is no per-endpoint out-of-scope inventory. Borderline;
  recommend adding an explicit scope note when the next baseline job starts.

---

## 3. Repo-wide findings (all branches share the skeleton)

| # | Verdict | Finding |
|---|---|---|
| G1 Angular | PASS | Angular 20.3 workspace (`frontend/package.json`), standalone components, signals |
| G2 Spring Boot BFF | PASS | Spring Boot 3.5.16 / Java 21 Maven project (`bff/pom.xml:9-21`) |
| G3 REST + OpenAPI | PASS | springdoc 2.8.17; docs at `/api/docs`, UI `/api/docs/ui` (`application.yml:22-26`); ARCHITECTURE.md:47-49 makes undocumented endpoints "a review blocker"; verified every endpoint on every branch carries `@Operation` |
| G4 Sass | PASS | `styles.scss`; `inlineStyleLanguage: scss` in `angular.json`; zero `.css` files under `src/app` on any branch |
| **G5 Claro archetypes** | **FAIL (needs confirmation)** | The frontend is a **plain Angular CLI app**, not built on Claro's shell/microfront archetypes (`shell-template` / `mf-template*`). ARCHITECTURE.md:15 says "microfrontend-ready", but there is no module-federation/native-federation config, no archetype lineage anywhere. Per the audit instruction this is marked FAIL **pending architecture-team confirmation that a plain CLI app is acceptable for an internal tool** — no branch documents a granted exception |
| G6 Claro NPM set | UNKNOWN | Beyond Angular core/rxjs/zone.js the branches add: `apexcharts` + `ng-apexcharts` (baseline), `@types/google.maps` (mapa, dev) and load the Google Maps JS API at runtime. None obviously unsafe, but the sanctioned-list check requires the official Claro NPM list, which is not in either repo |
| G7 modular architecture | PASS | Feature-per-directory both sides; single-responsibility services; shared `core/` for cross-cutting |
| **G8 correlation id** | **PARTIAL** | Frontend generates and sends `X-Correlation-Id` on every request (`auth.interceptor.ts:20`). **The BFF never reads, logs, or propagates it — there is no servlet filter/MDC anywhere in `bff/` (grep for "correlation" over all branches: only the frontend hit).** The identifier dies at the BFF boundary, so end-to-end transaction tracing does not exist yet. No TODO marks this gap on the BFF side |
| G9 layered / one BFF / presentation-only FE | PASS | Exactly one BFF (`ran360-bff`); frontend components only fetch/render (business SQL logic all server-side); ARCHITECTURE.md:8-10 |
| G10 3scale/OpenShift | DEFERRED | No 3scale config in repo; both Dockerfiles open with "Deployment target (Tomcat WAR vs OpenShift) is TBD — pending architecture team confirmation" (`bff/Dockerfile:1`, `frontend/Dockerfile:1`; ARCHITECTURE.md:182-189). Actual state: unresolved, explicitly documented |
| G11 stateless | PASS | No `HttpSession`/`@SessionAttributes`/session usage in any BFF branch (grep clean); JWT-style bearer header pattern; upload endpoint completes per-request. One nuance: mapas `fecha_carga` is now computed server-side, which *aligns* with §6's "the service completes the rest" |
| G12 no IP literals | PASS | Grep over all four branches (`*.ts`, `*.java`, `*.yml`, `*.html`, `*.json`, excluding lockfiles): zero non-localhost IPv4 literals. DB endpoint comes from `DB_URL` env var |
| **G13 Keycloak/OIDC** | DEFERRED | Stub token `'stub-token'` + `// TODO: integrate Keycloak / OpenID Connect here` in `auth.interceptor.ts:7` and `auth.guard.ts:3`; ARCHITECTURE.md:132-140 confines the future change to those two files. Explicit, well-placed deferral — but it means **there is no authentication at all today**, and the legacy `sbsecurity` login module has no migration branch |
| G14 SSO / single session | DEFERRED | Entirely dependent on the Keycloak job (G13); nothing to evaluate yet |
| G15 XSS/CSP/CSRF | PARTIAL | Angular default sanitization in force; zero `innerHTML`/`bypassSecurityTrust` on any branch. No CSP headers configured anywhere (nginx.conf serves the SPA without a `Content-Security-Policy`); CSRF moot for the stateless bearer pattern *once real tokens exist*, but with the stub token the API is effectively open — folded into the G13 risk |
| G16 logging service + levels | PASS | `LoggingService` with debug/info/warn/error (`logging.service.ts:12-28`), debug silenced in prod; `no-console` ESLint error (`eslint.config.js:35`); sole exception is the pre-DI bootstrap catch (`main.ts:5-9`) with an inline justification + explicit eslint-disable. BFF: SLF4J with `log.warn`/`log.error` split (`ApiExceptionHandler.java:26,44`) |
| **G17 Trackdb audit** | **FAIL** | grep for `trackdb|audit` over frontend+bff on all branches: **nothing — not even a TODO**. No audit record is written for any option, no JSON input capture, and unlike G13/G10 the gap is not acknowledged anywhere. This is the only gold-standard item that is both absent and undocumented |
| G18 no FE secrets | PASS (with the G18 mapa caveat in §2.3) | Grep for embedded keys/secrets/passwords: only the transparent `'stub-token'` and the empty `googleMapsApiKey: ''` |
| G19 externalized config, one artifact | PASS | `DB_URL`/`DB_USER`/`DB_PASSWORD`/`DB_SCHEMA`/CORS origins all env vars (`application.yml:8-19`); no per-environment code branches; the two `environment.ts` files differ only in `bffBaseUrl` and prod flag (standard Angular build-time selection) |
| G20 global error handling | PASS | FE: `GlobalErrorHandler` registered as `ErrorHandler` (`app.config.ts:20`), maps to user-safe Spanish messages, technical detail only to logs (`global-error-handler.ts:19-24`). BFF: `@RestControllerAdvice` returning only `ApiError` (timestamp/status/error/message/details), never stack traces (`ApiExceptionHandler.java:19-47`) |
| G21 in-form validation | N/A repo-wide | Only migrated write flow is the mapas upload (§2.3). Interferencia/baseline write screens deliberately out of migrated scope so far — noted, not hidden |
| G22 DI | PASS | Constructor injection throughout the BFF; `inject()` throughout the FE |
| G23 lazy modules | PASS | Every feature is `loadChildren`/`loadComponent` (`app.routes.ts:21-40`); features only export their `.routes.ts` to the root — module additions never touch the root router beyond the lazy entry (ARCHITECTURE.md:104-115) |
| G24 naming | PASS | Consistent `<Module>Controller/Service/Repository/Dto` (BFF) and `<module>-<view>.{html,scss,ts}` (FE) across all branches |
| G25 project structure | PASS | `core/` vs `features/` split; per-module BFF packages with `dto/` (and `entity/` where JPA) subpackages |
| G26 component = template+styles+TS | PASS | Every non-placeholder component on every branch is a 3-file trio |
| G27 no `any` | PASS | `strict: true` + `strictTemplates` (`tsconfig.json`); `@typescript-eslint/no-explicit-any: "error"` (`eslint.config.js:34`); grep over all branches: zero occurrences |
| G28 Angular Style Guide | PASS | Standalone components, signals, typed reactive services, kebab-case filenames, feature folders; no NgModules, no `$scope`-era patterns |

---

## 4. Top risks (ranked)

1. **[mapa branch — will break at runtime] Implicit JPA column mapping diverges
   from legacy column names on ~36 columns.** Legacy entities use snake_case
   *field* names, so their implicit columns are e.g. `DL_PRB_UTIL_700`,
   `TA_0_234_MTS`, `B2_B7`, `ALTA_F_APROBACION_REQ`, `PRB_DL_N78_PCT`. The
   migrated `MarkerEntity`/`Marker5GEntity` renamed fields to camelCase and rely
   on Hibernate's `CamelCaseToUnderscoresNamingStrategy`, which does **not**
   insert underscores around digits: `dlPrbUtil700` → `DL_PRB_UTIL700`,
   `ta0234Mts` → `TA0234MTS`, `b2B7` → `B2B7`, `altaFAprobacionReq` →
   `ALTAFAPROBACION_REQ`, `prbDlN78Pct` → `PRB_DLN78PCT`. 34 columns in
   `MarkerEntity` (e.g. `entity/MarkerEntity.java:42,50,107,119`) and 2 in
   `Marker5GEntity` (`entity/Marker5GEntity.java:36-37`) are affected —
   `GET /api/mapa/markers` and `/api/mapa/markers-5g` will throw ORA-00904
   (invalid identifier) on first call against the real schema. The class comment
   (`MarkerEntity.java:9`) claims "same implicit column mapping", which is
   incorrect. **Fix: add explicit `@Column(name = ...)` for every digit-suffixed
   field (or revert to the legacy snake_case field names).**
   `MarkerSitesEntity`/`PlotConstruccionEntity`/`ArchivoEntity` are unaffected
   (no digit-adjacent boundaries). Nothing in the repo can catch this before
   production because no test or environment has a real Oracle instance.

2. **[repo-wide, called out per instruction] G5 archetype question.** The
   frontend is a plain Angular CLI app, not the Claro shell/microfront
   archetype. If the architecture team does not grant an internal-tool
   exception, this is a *foundation-level* rework (workspace layout, build,
   deployment) that gets more expensive with every module merged. Resolve
   before merging the three open module PRs.

3. **[repo-wide, called out per instruction] G13 auth is entirely stubbed.**
   `authGuard` admits everyone and the BFF does not validate the stub bearer
   token, so every `/api/**` endpoint — including the mapas file upload — is
   unauthenticated today. The deferral is explicit and well-engineered (single
   choke point in interceptor + guard), but the legacy `sbsecurity` login module
   has no migration branch and nobody owns the Keycloak job yet. Also drags
   G14 (SSO/single-session) and half of G15 (CSRF posture) with it.

4. **[G17] No audit/Trackdb trail and no TODO for it.** Every other gap in the
   repo is either fixed or explicitly deferred; this one is simply absent.
   Needs at minimum a documented deferral, at best a BFF filter skeleton that
   logs option+inputs as JSON to a pluggable sink.

5. **[G8] Correlation-id is generated but never consumed.** One `OncePerRequestFilter`
   putting `X-Correlation-Id` into the SLF4J MDC (+ response header) would
   complete the loop; today the header is decorative and cross-tier tracing is
   impossible.

6. **[F1, mapa] Legacy `GET /api/pointsFull` silently dropped.** Backed by
   `MarkerFull` over `VW_PLAN_MAP_SITES_MAS_SECTORES` (legacy
   `DataController.java:38-41`); no migrated equivalent, no out-of-scope note in
   PR #3 or any class comment. Needs an explicit decision (migrate or document
   as dead).

7. **[datafill] Invented stored procedure in a live endpoint.** `LIST_BOOK_TARJETAS`
   (`BookRruRepository.java:37`) doesn't exist in the legacy source; the
   "Illustrative" comment saves it from being a silent fabrication, but the
   endpoint is documented in Swagger as if real. Quarantine or delete before the
   real datafill job.

---

## 5. What's compliant and done well

- **Fidelity discipline on interferencia is exemplary**: byte-equivalent SQL,
  the notorious `/legal` same-table quirk *preserved with an explanatory
  comment* rather than silently "fixed" (`InterferenciaService.java:38-41`),
  and genuine legacy template bugs *fixed with notes in both code and PR* —
  exactly the preserve-or-document contract F3 asks for.
- **Error-handling architecture is complete on both tiers** (G20): one Angular
  `ErrorHandler` + one `@RestControllerAdvice`, user-safe messages, technical
  detail only in logs — and module branches extend the shared handler instead
  of forking it (mapa's 413/400 additions).
- **Lint-enforced hygiene, not just convention**: `no-console` and
  `no-explicit-any` as ESLint *errors*, TS strict mode + `strictTemplates`;
  the audit's greps came back clean on all four branches.
- **Configuration externalization is right** (G19): all datasource/CORS/upload
  paths via env vars, no per-environment code, no IP literals anywhere (G12).
- **Every endpoint on every branch is OpenAPI-documented** (G3) and the repo's
  own conventions doc makes undocumented endpoints a review blocker.
- **Deferrals are (mostly) honest**: Keycloak, deployment target, and the mapas
  download/delete scope are all marked with explicit TODOs/notes in exactly the
  files a future job would touch. PR bodies are unusually thorough — including
  self-reporting the missing `main` branch.
- **Clean branch topology**: skeleton → one branch per module, no cross-module
  entanglement, logical commit splits (BFF commit, then frontend commit).

## 6. UNKNOWN items and what each needs

| Item | What is needed to resolve |
|---|---|
| G5 archetype acceptability | Architecture-team ruling: is a plain Angular CLI app acceptable for this internal tool, or must it be rebuilt on `shell-template`/`mf-template*`? |
| G6 sanctioned NPM set | The official Claro-provided NPM library list, to check `apexcharts`, `ng-apexcharts`, `@types/google.maps`, and the runtime Google Maps JS API |
| G10 3scale consumption | OpenShift/3scale deployment manifests (live outside this repo, if they exist) |
| Baseline view column contracts | DB definitions of `vw_plani_baseline_dash01..05` — code matches the legacy *entities*, but only the DB can confirm the views still expose those columns |
| Build/lint verification | PR #2 checks `mvn package`/`ng build`/`ng lint` as passing; this audit did not rerun builds (read-only job). A CI pipeline would make this a non-question — none exists in the repo (no `.github/workflows`) |
| Legacy `/api/pointsFull` liveness | Access logs or the legacy ops team: is `pointsFull` consumed by anything real? Decides whether Top Risk #6 is "migrate" or "document as dead" |
