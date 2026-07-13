# Company Management System

Production-ready project blueprint for a cleaning, building, and painting business web application.

## Project Goal
Build a comprehensive and scalable web platform with:
- Frontend: Angular 17+ with Bootstrap 5 and SASS
- Backend: Java Spring Boot 3.x
- Database: MySQL 8.x
- Architecture: RESTful API with JWT authentication

## High-Level Architecture
- Frontend (Angular): Presentation layer, client-side state, routing, guards, API calls
- Backend (Spring Boot): API layer, business rules, security, validation, persistence
- Database (MySQL): Relational data storage for business entities and audit data
- File Storage: Uploaded invoices, quotes, and project images (local or cloud-ready abstraction)

## Monorepo Folder Structure

```text
company-management-system/
|-- README.md
|-- docs/
|   |-- architecture/
|   |   |-- system-overview.md
|   |   |-- api-integration-flow.md
|   |   |-- security-flow-jwt.md
|   |-- database/
|   |   |-- erd-notes.md
|   |   |-- migration-strategy.md
|   |-- deployment/
|   |   |-- environments.md
|   |   |-- release-checklist.md
|-- backend/
|   |-- pom.xml
|   |-- mvnw
|   |-- mvnw.cmd
|   |-- .mvn/
|   |   |-- wrapper/
|   |       |-- maven-wrapper.properties
|   |-- src/
|   |   |-- main/
|   |   |   |-- java/
|   |   |   |   |-- com/companymanagement/
|   |   |   |       |-- CompanyManagementApplication.java
|   |   |   |       |-- config/
|   |   |   |       |   |-- AppConfig.java
|   |   |   |       |   |-- CorsConfig.java
|   |   |   |       |   |-- OpenApiConfig.java
|   |   |   |       |-- security/
|   |   |   |       |   |-- SecurityConfig.java
|   |   |   |       |   |-- JwtAuthenticationFilter.java
|   |   |   |       |   |-- JwtTokenProvider.java
|   |   |   |       |   |-- CustomUserDetailsService.java
|   |   |   |       |   |-- PasswordEncoderConfig.java
|   |   |   |       |-- exception/
|   |   |   |       |   |-- GlobalExceptionHandler.java
|   |   |   |       |   |-- ApiErrorResponse.java
|   |   |   |       |   |-- ResourceNotFoundException.java
|   |   |   |       |   |-- BusinessValidationException.java
|   |   |   |       |-- common/
|   |   |   |       |   |-- enums/
|   |   |   |       |   |-- constants/
|   |   |   |       |   |-- util/
|   |   |   |       |-- auth/
|   |   |   |       |   |-- controller/
|   |   |   |       |   |   |-- AuthController.java
|   |   |   |       |   |-- service/
|   |   |   |       |   |   |-- AuthService.java
|   |   |   |       |   |-- dto/
|   |   |   |       |   |   |-- LoginRequestDto.java
|   |   |   |       |   |   |-- RegisterRequestDto.java
|   |   |   |       |   |   |-- AuthResponseDto.java
|   |   |   |       |-- user/
|   |   |   |       |   |-- entity/
|   |   |   |       |   |   |-- User.java
|   |   |   |       |   |   |-- Role.java
|   |   |   |       |   |-- repository/
|   |   |   |       |   |   |-- UserRepository.java
|   |   |   |       |   |   |-- RoleRepository.java
|   |   |   |       |   |-- service/
|   |   |   |       |   |   |-- UserService.java
|   |   |   |       |   |-- controller/
|   |   |   |       |   |   |-- UserController.java
|   |   |   |       |   |-- dto/
|   |   |   |       |       |-- UserDto.java
|   |   |   |       |       |-- UserSummaryDto.java
|   |   |   |       |-- client/
|   |   |   |       |   |-- entity/
|   |   |   |       |   |-- repository/
|   |   |   |       |   |-- service/
|   |   |   |       |   |-- controller/
|   |   |   |       |   |-- dto/
|   |   |   |       |-- project/
|   |   |   |       |   |-- entity/
|   |   |   |       |   |-- repository/
|   |   |   |       |   |-- service/
|   |   |   |       |   |-- controller/
|   |   |   |       |   |-- dto/
|   |   |   |       |-- employee/
|   |   |   |       |   |-- entity/
|   |   |   |       |   |-- repository/
|   |   |   |       |   |-- service/
|   |   |   |       |   |-- controller/
|   |   |   |       |   |-- dto/
|   |   |   |       |-- servicecatalog/
|   |   |   |       |-- quote/
|   |   |   |       |-- invoice/
|   |   |   |       |-- file/
|   |   |   |       |   |-- controller/
|   |   |   |       |   |   |-- FileController.java
|   |   |   |       |   |-- service/
|   |   |   |       |   |   |-- FileStorageService.java
|   |   |   |       |   |-- dto/
|   |   |   |       |       |-- FileUploadResponseDto.java
|   |   |   |       |-- report/
|   |   |   |       |-- dashboard/
|   |   |   |-- resources/
|   |   |       |-- application.properties
|   |   |       |-- application-dev.properties
|   |   |       |-- application-staging.properties
|   |   |       |-- application-prod.properties
|   |   |       |-- db/
|   |   |       |   |-- migration/
|   |   |       |       |-- V1__init_schema.sql
|   |   |       |       |-- V2__seed_roles.sql
|   |   |       |-- static/
|   |   |       |-- templates/
|   |   |-- test/
|   |       |-- java/com/companymanagement/
|   |           |-- auth/
|   |           |-- client/
|   |           |-- project/
|   |           |-- invoice/
|   |           |-- integration/
|   |-- uploads/
|   |   |-- invoices/
|   |   |-- quotes/
|   |   |-- projects/
|   |-- logs/
|-- frontend/
|   |-- package.json
|   |-- angular.json
|   |-- tsconfig.json
|   |-- tsconfig.app.json
|   |-- tsconfig.spec.json
|   |-- .browserslistrc
|   |-- src/
|   |   |-- main.ts
|   |   |-- index.html
|   |   |-- styles.scss
|   |   |-- assets/
|   |   |   |-- images/
|   |   |   |-- icons/
|   |   |   |-- fonts/
|   |   |   |-- logos/
|   |   |-- environments/
|   |   |   |-- environment.ts
|   |   |   |-- environment.development.ts
|   |   |   |-- environment.staging.ts
|   |   |   |-- environment.production.ts
|   |   |-- app/
|   |       |-- app.component.ts
|   |       |-- app.component.html
|   |       |-- app.component.scss
|   |       |-- app.routes.ts
|   |       |-- core/
|   |       |   |-- services/
|   |       |   |   |-- auth.service.ts
|   |       |   |   |-- token.service.ts
|   |       |   |   |-- api-client.service.ts
|   |       |   |   |-- notification.service.ts
|   |       |   |-- guards/
|   |       |   |   |-- auth.guard.ts
|   |       |   |   |-- role.guard.ts
|   |       |   |-- interceptors/
|   |       |   |   |-- auth-token.interceptor.ts
|   |       |   |   |-- error.interceptor.ts
|   |       |   |-- models/
|   |       |   |   |-- current-user.model.ts
|   |       |   |-- core.module.ts
|   |       |-- shared/
|   |       |   |-- components/
|   |       |   |   |-- page-header/
|   |       |   |   |-- data-table/
|   |       |   |   |-- confirm-dialog/
|   |       |   |-- directives/
|   |       |   |-- pipes/
|   |       |   |-- shared.module.ts
|   |       |-- layout/
|   |       |   |-- shell/
|   |       |   |-- sidebar/
|   |       |   |-- topbar/
|   |       |-- features/
|   |       |   |-- auth/
|   |       |   |   |-- pages/
|   |       |   |   |-- components/
|   |       |   |   |-- services/
|   |       |   |   |-- auth.routes.ts
|   |       |   |-- dashboard/
|   |       |   |-- clients/
|   |       |   |-- projects/
|   |       |   |-- employees/
|   |       |   |-- service-catalog/
|   |       |   |-- quotes/
|   |       |   |-- invoices/
|   |       |   |-- files/
|   |       |   |-- reports/
|   |       |-- models/
|   |       |   |-- auth/
|   |       |   |-- client/
|   |       |   |-- project/
|   |       |   |-- employee/
|   |       |   |-- quote/
|   |       |   |-- invoice/
|   |       |-- sass/
|   |           |-- abstracts/
|   |           |   |-- _variables.scss
|   |           |   |-- _mixins.scss
|   |           |-- base/
|   |           |   |-- _reset.scss
|   |           |   |-- _typography.scss
|   |           |-- components/
|   |           |-- layout/
|   |           |-- pages/
|   |           |-- themes/
|   |           |-- main.scss
|   |-- public/
|   |   |-- favicon.ico
|   |-- e2e/
|       |-- smoke/
|       |-- auth/
|       |-- billing/
|-- scripts/
|   |-- setup-local.ps1
|   |-- backup-db.ps1
|   |-- restore-db.ps1
|-- .gitignore
|-- .editorconfig
```

## Backend Layer Responsibilities (Spring Boot)

### Controllers
- Expose REST endpoints and map requests/responses.
- Validate incoming payloads and delegate to service layer.
- Return standardized API responses and HTTP status codes.

### Services
- Contain business rules and orchestration logic.
- Handle transactional boundaries and domain workflows.
- Coordinate between repositories, files, and external integrations.

### Repositories
- Encapsulate all data access via Spring Data JPA.
- Keep query logic close to the data layer.
- Support pagination, sorting, and specification-based filtering.

### Models/Entities
- Represent MySQL tables and relationships.
- Include constraints, indexes, and audit fields.
- Stay persistence-focused (avoid API contract concerns).

### DTOs
- Define API contracts between frontend and backend.
- Decouple internal entities from public response models.
- Support request validation and response shaping.

### Configuration
- Manage CORS, OpenAPI, serialization, and app-level settings.
- Externalize environment-specific properties.

### Security
- Implement JWT issue/validate flow.
- Enforce authentication/authorization by roles and permissions.
- Centralize password encoding and auth-related components.

### Exception Handling
- Global exception handling with consistent error payloads.
- Domain-specific exceptions for business and validation errors.

### File Upload
- Validate file type, size, and ownership.
- Store metadata in database and files in configured storage location.
- Support invoices, quotes, and project image uploads.

### Database Configuration
- MySQL datasource, connection pooling, JPA settings, migration scripts.
- Environment-specific tuning for development and production.

### application.properties
- Server settings, datasource URL/credentials, JPA options.
- JWT secret and expiry, CORS origins, file storage paths.

## Frontend Layer Responsibilities (Angular)

### Core Module
- Singleton services, global guards, global interceptors.
- Auth state, token handling, app-wide API client wrapper.

### Shared Module
- Reusable components, directives, pipes used across features.
- Keep feature modules focused on domain logic.

### Feature Modules
- Domain-based modules (clients, projects, invoices, reports, etc.).
- Lazy-loaded to optimize startup performance.

### Components
- Smart components handle state and feature orchestration.
- Presentational components focus on rendering and input/output.

### Services
- Encapsulate API calls with typed request/response contracts.
- Normalize errors and map backend messages for UI use.

### Models/Interfaces
- TypeScript interfaces mirroring backend DTOs.
- Shared naming across frontend and backend for consistency.

### Guards
- AuthGuard for login-protected routes.
- RoleGuard for role-based route access.

### Interceptors
- Inject JWT token into API requests.
- Centralized HTTP error handling and user-friendly error feedback.

### SASS Architecture
- Variables, mixins, utility layers, and page/component styles.
- Scalable style organization for long-term maintenance.

### Routing
- Lazy loading with child routes and per-route guards.
- Layout shell with nested feature routes.

### Environment Files
- API base URLs and feature flags per environment.

## Key Business Modules

- Authentication and Authorization: Login, registration, JWT lifecycle, role-based access control.
- Dashboard: KPI cards, charts, recent activity, operational summaries.
- Client Management: CRUD, lifecycle history, contacts, notes.
- Project Management: Cleaning/building/painting projects with statuses and timelines.
- Employee Management: Profiles, roles, schedules, assignments.
- Service Catalog: Service offerings, pricing models, category mapping.
- Quotes: Draft, send, revise, approve/reject workflows.
- Invoicing: Invoice generation, payment status tracking, printable/export-ready data.
- File Management: Upload and retrieval for project photos and billing documents.
- Reports and Analytics: Financial, project, and staff performance reports.

## File and Folder Naming Conventions

- Use feature-first structure: group by business domain before technical type where practical.
- Use singular names for entities and DTO base names (Client, Project, Invoice).
- Use clear suffixes:
  - Backend: Controller, Service, Repository, Dto, Exception
  - Frontend: Component, Service, Guard, Interceptor, Model
- Keep file names predictable and lowercase-hyphen in Angular.
- Keep package names lowercase and dot-separated in Java.
- Avoid generic names like util or helper unless purpose is explicit.

## Environment Management Strategy

- Development: local DB, verbose logs, relaxed CORS for local origin.
- Staging: production-like settings with test data and QA validation.
- Production: hardened security, restricted CORS, tuned connection pool, minimal logs.
- Do not hardcode secrets; use environment variables or secret manager.

## API Documentation Plan (Swagger/OpenAPI)

- Keep OpenAPI enabled for all non-production environments.
- Document auth endpoints, protected resources, request/response schemas, and error models.
- Version APIs (for example /api/v1) to support non-breaking evolution.

## Integration Points

### Angular Services to Spring Boot APIs
- Feature services call API endpoints through a shared API client service.
- Base URL is environment-driven.
- Interceptors append auth headers and process common errors.

### JWT Token Flow
- User logs in from Angular auth page.
- Backend validates credentials and returns token payload.
- Frontend stores token securely and adds it to subsequent requests.
- Backend security filter validates token on each protected endpoint.
- Authorization rules enforce role-based access.

### MySQL with Spring Boot JPA
- Backend uses datasource settings from environment properties.
- JPA entities map to tables with foreign keys and indexes.
- Migration scripts create and evolve schema safely across environments.

### File Upload End-to-End
- Angular sends multipart form data with auth token.
- Backend validates file constraints and user access.
- File metadata is persisted in database and binary stored in configured location.
- Retrieval endpoint enforces access rules before serving files.

### Cross-Layer Error Handling
- Backend returns standardized error payloads with code, message, details, timestamp.
- Frontend interceptor maps backend errors to UI notifications or form errors.
- Domain errors remain user-friendly while technical details stay in logs.

## Recommended MySQL Schema (Key Entities)

### Core Identity and Access
- users: id, email, password_hash, first_name, last_name, phone, status, created_at, updated_at
- roles: id, name, description
- user_roles: user_id, role_id
- permissions: id, name
- role_permissions: role_id, permission_id

### Business Domain
- clients: id, name, email, phone, address_line_1, city, postal_code, notes, created_at, updated_at
- employees: id, employee_code, first_name, last_name, email, phone, hire_date, status
- service_catalog: id, service_code, category, name, description, base_price, unit_type, active
- projects: id, client_id, project_type, title, description, start_date, end_date, status, budget_estimate
- project_assignments: id, project_id, employee_id, role_on_project, assigned_from, assigned_to

### Sales and Billing
- quotes: id, client_id, project_id, quote_number, issue_date, expiry_date, status, subtotal, tax, total
- quote_items: id, quote_id, service_id, description, quantity, unit_price, line_total
- invoices: id, client_id, project_id, quote_id, invoice_number, issue_date, due_date, status, subtotal, tax, total, balance_due
- invoice_items: id, invoice_id, service_id, description, quantity, unit_price, line_total
- payments: id, invoice_id, payment_date, amount, method, reference, status

### Files and Audit
- file_assets: id, related_type, related_id, file_name, file_path, mime_type, size_bytes, uploaded_by, uploaded_at
- activity_logs: id, actor_user_id, action_type, entity_type, entity_id, message, created_at

### Important Relationship Guidance
- One client can have many projects, quotes, and invoices.
- One project can have many assignments, files, quotes, and invoices.
- One quote can lead to zero or one invoice depending on workflow.
- One invoice can have many payments.
- Use foreign keys and indexes on all relation columns and searchable fields.

## Step-by-Step Connection Flow (Frontend -> Backend -> Database)

1. User action in Angular feature page triggers a service call.
2. Angular service builds request via shared API client and environment base URL.
3. Auth interceptor attaches JWT token.
4. Request reaches Spring Boot controller endpoint.
5. Security filter validates token and resolves user identity.
6. Controller validates request and passes to service layer.
7. Service applies business rules and transaction boundaries.
8. Repository executes JPA operations against MySQL.
9. Service maps entities to DTOs and returns outcome.
10. Controller returns standardized API response.
11. Angular interceptor handles generic errors/success patterns.
12. Feature component updates UI state.

## Production Readiness Checklist

- Clear layer boundaries and feature modules in both frontend and backend.
- Environment-separated configurations for dev, staging, and production.
- JWT-based authentication and role-based authorization.
- Centralized error handling and consistent API contracts.
- Upload pipeline for business documents and images.
- Versioned APIs and OpenAPI documentation.
- Database migration strategy and indexed relational schema.
- Logging, monitoring, and backup scripts included.

## Note About Code Snippets
This README intentionally contains no code snippets, as requested. It is a structure and architecture guide you can implement immediately.
