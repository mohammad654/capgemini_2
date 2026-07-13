STEP 1: Project Architecture Blueprint 🏗️
Complete Directory & Package Structure
employee-skills-api/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── capgemini/
│   │   │           └── employeeskills/
│   │   │               │
│   │   │               ├── EmployeeSkillsApplication.java (Main Entry Point)
│   │   │               │
│   │   │               ├── controller/           [REST API Layer]
│   │   │               │   ├── EmployeeController.java
│   │   │               │   └── SkillController.java
│   │   │               │
│   │   │               ├── service/              [Business Logic Layer]
│   │   │               │   ├── EmployeeService.java
│   │   │               │   ├── EmployeeServiceImpl.java
│   │   │               │   ├── SkillService.java
│   │   │               │   └── SkillServiceImpl.java
│   │   │               │
│   │   │               ├── repository/           [Data Access Layer]
│   │   │               │   ├── EmployeeRepository.java
│   │   │               │   └── SkillRepository.java
│   │   │               │
│   │   │               ├── model/                [Database Entities]
│   │   │               │   ├── Employee.java
│   │   │               │   └── Skill.java
│   │   │               │
│   │   │               ├── dto/                  [Data Transfer Objects]
│   │   │               │   ├── request/
│   │   │               │   │   ├── EmployeeRequestDTO.java
│   │   │               │   │   └── SkillRequestDTO.java
│   │   │               │   └── response/
│   │   │               │       ├── EmployeeResponseDTO.java
│   │   │               │       └── SkillResponseDTO.java
│   │   │               │
│   │   │               ├── exception/            [Custom Exceptions]
│   │   │               │   ├── ResourceNotFoundException.java
│   │   │               │   ├── DuplicateResourceException.java
│   │   │               │   └── GlobalExceptionHandler.java
│   │   │               │
│   │   │               ├── config/               [Configuration Classes]
│   │   │               │   └── SecurityConfig.java
│   │   │               │
│   │   │               └── util/                 [Helper/Utility Classes]
│   │   │                   └── EntityDTOMapper.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties (or application.yml)
│   │       └── application-dev.properties
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── capgemini/
│                   └── employeeskills/
│                       ├── controller/
│                       ├── service/
│                       └── repository/
│
├── pom.xml                                       [Maven Build Configuration]
├── .gitignore
└── README.md

# 📦 Purpose of Each Package

---

## 1. controller/ (REST API Layer - Presentation Layer)
The Controller Layer is the presentation tier in a Spring Boot application that acts as the **entry point** for all incoming HTTP requests. It handles client interactions, receives requests, delegates business logic to the service layer, and returns appropriate HTTP responses.
Client -----> Controller -----> Service -----> Response Returned 
**Core Purpose:** Bridge between the client (frontend/API consumer) and the backend business logic
**Responsibility:** Handle HTTP protocol concerns (requests, responses, status codes, headers)

The Controller Layer is the entry point of your Spring Boot application that handles incoming HTTP requests from clients (browsers, mobile apps, other services)

The **Controller Layer** is the entry point of your Spring Boot application that handles incoming HTTP requests, processes them (with help from the Service layer), and returns HTTP responses. 

It acts as the **interface between the client and your business logic**.

A controller acts as an intermediary between the user interface and the business layer, processing incoming requests and returning appropriate responses or views.
a controller is a class that contains methods that process HTTP requests.
---
**WHAT:** Contains REST controllers that handle HTTP requests and responses

Client Request (HTTP)
        ↓
   [DispatcherServlet] ← Spring's Front Controller
        ↓
   [Handler Mapping] ← Maps URL to Controller Method
        ↓
   [@Controller/@RestController] ← Your Controller Class
        ↓
   [Controller Method] ← Processes Request
        ↓
   [Service Layer] ← Delegates Business Logic
        ↓
   [Controller Method] ← Receives Result
        ↓
   [Response] ← Returns HTTP Response (JSON/XML/HTML)
        ↓
   Client

**WHY:** Separates web/API concerns from business logic. Acts as the entry point for client requests

**RESPONSIBILITY:**
- Receive HTTP requests (GET, POST, PUT, DELETE)
- Validate request data (basic validation)
- Call appropriate service methods
- Return HTTP responses with proper status codes
- Handle URL routing and path variables

**Example:** `EmployeeController` handles `/api/employees` endpoints

# Key Annotations Explained

| **Annotation**      | **Purpose**                                                                 |
|---------------------|-----------------------------------------------------------------------------|
| `@RestController`   | Marks class as REST controller (combines `@Controller` + `@ResponseBody`)  |
| `@RequestMapping`   | Defines base URL path for all endpoints                                    |
| `@GetMapping`       | Handles HTTP GET requests                                                   |
| `@PostMapping`      | Handles HTTP POST requests                                                  |
| `@PutMapping`       | Handles HTTP PUT requests                                                   |
| `@DeleteMapping`    | Handles HTTP DELETE requests                                                |
| `@PathVariable`     | Extracts value from URL path (`/users/{id}`)                                |
| `@RequestBody`      | Maps HTTP request body to Java object                                       |
| `@RequestParam`     | Extracts query parameters (`?name=John`)                                    |

---
## 2. service/ (Business Logic Layer)
The **Service** Layer is the **business logic tier** in a Spring Boot application that contains the core functionality and rules of the application. It acts as an intermediary between the Controller (presentation) and Repository (data access) layers, orchestrating business operations and workflows. 
Controller -----> Service(Validation Rules, Business Rules, Calculations) -----> Repository

**Core Purpose:** Encapsulate and implement business rules, workflows, and application logic
**Responsibility:** Process data, make business decisions, coordinate operations across multiple repositories, and manage transactions

**WHAT:** Contains interfaces and implementation classes with core business rules
**WHY:** Centralizes business logic, making it reusable and testable independently of web layer

Controller Layer
        ↓
   [Service Interface] ← Contract definition
        ↓
   [Service Implementation] ← Business logic execution
        ↓
   ┌─────────────────────────────────┐
   │  Business Logic Processing:     │
   │  • Data validation              │
   │  • Business rule enforcement    │
   │  • Data transformation          │
   │  • Workflow orchestration       │
   │  • Transaction coordination     │
   └─────────────────────────────────┘
        ↓
   [Repository Layer(s)] ← Data access
        ↓
   Database

**RESPONSIBILITY:**
- Execute business rules and validations
- Coordinate between multiple repositories
- Handle transactions (`@Transactional`)
- Convert between DTOs and Entities
- Throw business-specific exceptions

### Common Annotations:
- @Service: Marks class as a service component (Spring stereotype)
- @Transactional: Manages transaction boundaries
- @Async: Enables asynchronous method execution
- @Cacheable: Caches method results
- @Validated: Enables method-level validation

It acts as the brain of the application.
**Example:** `EmployeeService` orchestrates creating an employee with skills

---

## 3. repository/ (Data Access Layer - Persistence Layer)

The **Repository Layer** is the **data access tier** in a Spring Boot application that acts as an **abstraction over the database**. It provides a collection-like interface for accessing domain objects, encapsulating all database operations (CRUD) and complex queries. Service -----> Repository  -----> Database

**Core Purpose:** Isolate database access logic and provide a clean API for data operations
**Responsibility:** Handle all direct interactions with the database, execute queries, and manage persistence operations


**WHAT:** Interfaces extending Spring Data JPA repositories
**WHY:** Abstracts database operations, eliminating boilerplate JDBC code

**RESPONSIBILITY:**
- Define database queries (automatic + custom)
- CRUD operations (Create, Read, Update, Delete)
- Execute SQL without writing SQL code
- Handle database transactions
- Separates database logic from business logic.
  
Service Layer
        ↓
   [Repository Interface] ← Contract for data operations
        ↓
   [Spring Data JPA] ← Proxy generation at runtime
        ↓
   [EntityManager/Hibernate] ← ORM framework
        ↓
   [JDBC] ← Database connectivity
        ↓
   [Database] ← Actual data storage
# Repository Hierarchy in Spring Data

---

| **Interface**                    | **Description**                  | **Key Features**                                    |
|----------------------------------|----------------------------------|-----------------------------------------------------|
| `Repository`                     | Base marker interface            | No methods, just marker                             |
| `CrudRepository`                 | Basic CRUD operations            | `save()`, `findById()`, `findAll()`, `delete()`     |
| `PagingAndSortingRepository`     | Extends `CrudRepository`         | Pagination and sorting support                      |
| `JpaRepository`                  | Extends `PagingAndSortingRepository` | JPA-specific methods, batch operations, flushing |
| Custom Repository                | Your own interface               | Domain-specific complex queries                     |

---
# Query Optimization Strategies

---

| **Strategy**           | **Description**                                          |
|------------------------|----------------------------------------------------------|
| **Lazy Loading**       | Fetch related entities only when accessed                |
| **Eager Loading**      | Fetch related entities immediately                       |
| **Fetch Joins**        | Optimize N+1 query problems                              |
| **Projections**        | Fetch only required columns                              |
| **Batch Processing**   | Handle large datasets efficiently                        |
| **Caching**            | Second-level cache for frequently accessed data          |

---

# Direct Dependencies

---

| **Dependency**                              | **Description**                                    |
|---------------------------------------------|----------------------------------------------------|
| **JPA (Java Persistence API)**              | Standard specification for ORM                     |
| **Hibernate**                               | Default JPA implementation in Spring Boot          |
| **Entity Classes**                          | Domain objects mapped to database tables           |
| **EntityManager**                           | JPA interface for persistence operations           |
| **DataSource**                              | Database connection configuration                  |
| **Transaction Manager**                     | Manages database transactions                      |
| **Query Methods**                           | Spring Data's query derivation mechanism           |
| **JPQL (Java Persistence Query Language)**  | Object-oriented query language                     |
| **Criteria API**                            | Type-safe query construction                       |
| **Database Dialect**                        | Database-specific SQL generation                   |
---
**Hibernate**: An ORM framework used specifically to manage database operations by mapping Java objects to database tables.
**JPA (Java Persistence API):** A specification/interface - defines RULES for ORM in Java. // JPA interfaces/annotations @Entity @Id
**Key Point:** JPA is just a contract (like a blueprint). It doesn't DO anything by itself.
**Hibernate**: An implementation of JPA - actual working code that follows JPA rules.
**Key Point:** Hibernate is the ENGINE that makes JPA work.

Using JPA API: @Autowired2private EntityManager entityManager;3 4User user = entityManager.find(User.class, 1L);
Hibernate converts it to: select * from user where id = 1;
You follow the driving rules (JPA), but the car (Hibernate) does the actual driving.

The Repository Layer communicates directly with the database.

Repository → WHO accesses data
JPA → RULES for persistence
Hibernate → IMPLEMENTATION of those rules
Database → WHERE data is stored

**Example:** `EmployeeRepository extends JpaRepository<Employee, Long>`

---

## 4. model/ (Entity/Domain Layer)
The **Model Layer** (also called Entity or Domain Layer) contains **domain objects** that represent the core business concepts and data structures of your application. These are Java classes annotated with JPA (Java Persistence API) annotations that map directly to database tables and define the application's data model.
 Database Table ↔ Entity Model ↔ Repository
**Core Purpose:** Represent business domain concepts and their relationships, providing object-oriented abstraction over database tables
**Responsibility**: Define data structure, relationships, constraints, and domain behavior while maintaining persistence state

**WHAT:** JPA entity classes that map directly to database tables
**WHY:** Represents the database schema in Java objects (ORM - Object Relational Mapping)

**RESPONSIBILITY:**
- Define table structure with annotations
- Establish relationships (`@ManyToMany`, `@OneToMany`)
- Represent data as it exists in the database
- NOT used for API requests/responses

**Example:** `Employee` entity maps to `employees` table

---

## 5. dto/ (Data Transfer Object Layer)
The **DTO (Data Transfer Object)** Layer contains simple, serializable objects used to **transfer data between different layers** of an application or between different systems. DTOs are plain Java objects (POJOs) that carry data without containing business logic or behavior.

**Core Purpose:** Decouple internal domain model from external representation and optimize data transfer
**Responsibility**: Define the structure of data being sent to/received from clients, containing only the fields needed for specific operations.  Client -----> DTO -----> Controller -----> Service ----->Entity

**WHAT:** Plain Java objects used to transfer data between layers

The Solution: DTOs ✅
CLIENT REQUEST → RequestDTO → Service (validates & maps to Entity) → Database
                                    ↓
CLIENT RESPONSE ← ResponseDTO ← Service (maps from Entity)

**WHY:**
- **Security:** Prevents exposing internal entity structure
- **Flexibility:** API contract independent from database schema
- **Validation:** Can add validation rules specific to API requests
- **Custom Data Shapes**: Combine data from multiple entities into single response
- **Decoupling**: Changes to entities don't break API contracts

**RESPONSIBILITY:**
- Define what data clients can send (Request DTOs)
- Define what data clients receive (Response DTOs)
- Validation rules (`@NotBlank`, `@Email`, `@Size`)

External Client (JSON/XML)
        ↓
   [Controller] ← Receives Request DTO
        ↓
   [DTO → Entity Mapping] ← Convert to domain object
        ↓
   [Service Layer] ← Business logic on entities
        ↓
   [Repository Layer] ← Persistence operations
        ↓
   [Entity → DTO Mapping] ← Convert back to DTO
        ↓
   [Controller] ← Returns Response DTO
        ↓
External Client (JSON/XML)

# DTO Categories by Purpose

---

| **Type**           | **Description**                        | **Usage**                    | **Example**                                      |
|--------------------|----------------------------------------|------------------------------|--------------------------------------------------|
| **Request DTO**    | Data coming from client                | Create/Update operations     | `CreateUserRequestDTO`, `UpdateProductRequestDTO` |
| **Response DTO**   | Data sent to client                    | Read operations              | `UserResponseDTO`, `ProductDetailsResponseDTO`    |
| **Search/Filter DTO** | Query parameters                    | Search and filtering         | `UserSearchCriteriaDTO`, `ProductFilterDTO`       |
| **Projection DTO** | Partial entity view                    | Performance optimization     | `UserSummaryDTO`, `ProductListItemDTO`            |
| **Aggregate DTO**  | Combined data from multiple entities   | Complex responses            | `OrderWithCustomerDTO`, `DashboardStatsDTO`       |
| **Nested DTO**     | DTOs within DTOs                       | Hierarchical data            | `OrderDTO` containing `OrderItemDTO[]`            |

---

# DTO Design Patterns

---

| **Pattern**                  | **Purpose**                               | **When to Use**                                         |
|------------------------------|-------------------------------------------|---------------------------------------------------------|
| **Single DTO per Operation** | Specific DTO for each endpoint            | Complex APIs with different requirements                |
| **Shared DTO**               | Reusable DTO across operations            | Simple CRUD with consistent structure                   |
| **Inheritance Hierarchy**    | Base DTO with specialized versions        | Common fields with operation-specific additions         |
| **Builder Pattern**          | Fluent DTO construction                   | Complex DTOs with many optional fields                  |
| **Immutable DTO**            | Read-only data transfer                   | Thread-safety and preventing modification               |

---
**Entity**: A Java class that represents a database table. Each instance is a row in that table.
Entity: A class that represents a database table and is managed by JPA/Hibernate for data persistence.
- Database table representation
- Maps directly to DB using JPA annotations (@Entity, @Table)
- Contains persistence logic
Never expose to clients (security/tight coupling)
@Entity // "This class IS a database table"
@Table(name = "products")
public class Product {
    @Id
    private Long id;        // Column: id
    private String name;    // Column: name
    private Double price;   // Column: price
} 
**DTO (Data Transfer Object)**: A simple Java class used to transfer data between layers (Controller ↔ Service ↔ Client).
// Plain class - NO database annotations
public class ProductDTO {
    private Long id;
    private String name;
    private Double price;
} 
**DTO** (Data Transfer Object): A class used to transfer data between application layers or between the server and client, without exposing the entity directly.
**Entity** = Database representation | **DTO** = Data transfer representation.
┌─────────────────────────────────────────┐
│  ENTITY (Domain Layer)                  │
│  ├─ Database mapping                    │
│  ├─ Relationships                       │
│  ├─ All fields (including sensitive)    │
│  ├─ Business logic methods              │
│  └─ JPA lifecycle hooks                 │
└─────────────────────────────────────────┘
                    ↕ Mapping
┌─────────────────────────────────────────┐
│  DTO (Transfer Layer)                   │
│  ├─ API contract                        │
│  ├─ Flat structure (no relationships)   │
│  ├─ Selected fields only                │
│  ├─ No business logic                   │
│  └─ Validation rules                    │
└─────────────────────────────────────────┘
**Examples:**
- `EmployeeRequestDTO` for creating employees (no ID field)
- `EmployeeResponseDTO` for returning employee data (includes ID and formatted dates)

---

## 6. exception/ (Exception Handling Layer)

**WHAT:** Custom exception classes and global exception handlers

**WHY:** Centralized error handling for consistent API error responses

**RESPONSIBILITY:**
- Define business-specific exceptions
- Handle exceptions globally (`@ControllerAdvice`)
- Map exceptions to HTTP status codes
- Format error responses consistently
💡 Think of it as an Emergency Response Team for application failures.

**Example:** `ResourceNotFoundException` → Returns 404 status code

---

## 7. config/ (Configuration Layer)

**WHAT:** Spring configuration classes with `@Configuration` annotation

**WHY:** Centralized setup for cross-cutting concerns (security, web, database)

**RESPONSIBILITY:**
- Configure Spring Security (authentication/authorization)
- Define beans for dependency injection
- Set up filters, interceptors, CORS

**Example:** `SecurityConfig` configures HTTP Basic Auth and role-based access
💡 Think of it as the application's Control Room.
 
---

## 8. util/ (Utility/Helper Layer)

**WHAT:** Helper classes with static methods or reusable logic

**WHY:** Avoid code duplication, centralize common operations

**RESPONSIBILITY:**
- Mapping between DTOs and Entities
- Date formatting
- String manipulation
- Constants
💡 Think of it as a Toolbox shared by all departments.

**Example:** `EntityDTOMapper` converts `Employee` ↔ `EmployeeResponseDTO`


# Key Observation: Layer Communication
---

## Each layer knows ONLY about the layer directly below it:
**Controller → Service** (doesn't know about Repository)
**Service → Repository** (doesn't know about HTTP)
**Repository → Database** (doesn't know about business logic)
---
# 3️⃣ Annotations (Metadata)

---

## WHAT: 
Java annotations (`@`) that tell Spring how to configure classes
---
## Common Annotations:

- `@SpringBootApplication` - Marks main application class
- `@RestController` - Marks class as REST API controller
- `@Service` - Marks class as business logic service
- `@Repository` - Marks interface as data access layer
- `@Entity` - Marks class as database table
- `@Autowired` - Injects dependencies automatically

---
## Dependency Injection

**(DI)** is a design pattern where an object's dependencies are provided by an external container instead of the object creating them itself.
DI is a design pattern where Spring provides the required objects (dependencies) to a class instead of the class creating them itself.
Without DI
public class UserService {
    private UserRepository repository = new UserRepository(); }

With DI
@Service
public class UserService {
    @Autowired
    private UserRepository repository; }

Constructor Injection ✅ (Recommended)
@Service
public class UserService {
    private final UserRepository repository;
    public UserService(UserRepository repository) {
        this.repository = repository;} }

Spring automatically provides the required objects (dependencies) to a class, promoting loose coupling and easier testing.
**Core Purpose: **Decouple object creation from object usage, making code more modular, testable, and maintainable.

# Layer Responsibilities
---
## Layer Breakdown:
- **Controller** - Handle HTTP - Example: "What endpoint was called?"
- **Service** - Business Logic - Example: "Is this employee allowed to have 10 skills?"
- **Repository** - Database Access  - Example: "Fetch employee with ID 5"
- **Model** - Data Structure - Example: "An employee has name, email, skills"
---
# 2. Why We Use It
---
## Problems It Solves:
- ❌ **Tight Coupling** - Classes directly instantiating their dependencies become hard to modify
- ❌ **Testing Difficulty** - Cannot easily mock or replace dependencies in unit tests
- ❌ **Code Duplication** - Same object creation logic scattered across multiple classes
- ❌ **Lifecycle Management** - Manual handling of object creation and destruction is error-prone
---
## Benefits:
- ✅ **Loose Coupling** - Classes depend on abstractions, not concrete implementations
- ✅ **Enhanced Testability** - Easy to inject mock objects during testing
- ✅ **Centralized Configuration** - Framework manages all object creation and wiring
- ✅ **Flexibility** - Swap implementations without changing dependent classes
---

## IoC Container (Inversion of Control Container) 
The **IoC** Container is the core component of the Spring Framework responsible for creating, managing, configuring, and maintaining application objects (Beans).
**IoC** Container is the core component of the Spring Framework that manages the complete lifecycle of application objects (beans). It "inverts" the traditional control flow by taking responsibility for creating, configuring, and managing objects instead of the application code doing it manually.

**Core Purpose**: Centralize object creation and dependency management, allowing developers to focus on business logic rather than infrastructure concerns. It controls the lifecycle of objects and handles Dependency Injection automatically.

**Annotations (Metadata):** Java annotations (@) that tell Spring how to configure classes

Bean:A Bean is an object managed by Spring, IoC Container manages those Beans.

**Inversion of Control (IoC)**
A broad design principle where the control flow of a program is inverted — the framework controls the execution flow and calls application code, rather than application code controlling everything. Essence: "Don't call us, we'll call you"

**Dependency Injection (DI)**
A specific implementation pattern of IoC where dependencies are provided to an object from external sources rather than the object creating them itself. Essence: "Receive what you need, don't create it"

💡 Key Point: DI is a type of IoC, not the same thing. IoC is the concept; DI is one implementation.

# IoC vs DI Comparison
---
| **Aspect**  | **IoC**                      | **DI**                        |
|-------------|------------------------------|-------------------------------|
| **Type**    | Principle                    | Pattern                       |
| **Scope**   | Program flow control         | Dependency management         |
| **Controls**| When/how code executes       | How objects get dependencies  |
| **Level**   | Architectural                | Object-level                  |
| **Example** | Framework calls your methods | Framework injects objects     |
---
IoC answers: "Who's in control?" → Framework. Principle (Spring controls object creation).
DI answers: "Who creates dependencies?" → Framework. Technique used by IoC to inject dependencies.

Without **IoC** : UserService service = new UserService();  You create the object manually.
With **IoC** : @Service2public class UserService {3} Spring creates the UserService object and manages its lifecycle.

**JPA** (Jakarta Persistence API, formerly Java Persistence API) entities are Java classes that represent database tables. Each instance of the class represents a row in that tab
# JPA Annotations
---
## ① `@Entity`
- **WHAT:** Tells JPA this class maps to a database table
- **RESULT:** Hibernate will create/manage a table for this class
- **WITHOUT IT:** JPA ignores this class completely
---

# `@GeneratedValue` Strategy
---
## `@GeneratedValue(strategy = GenerationType.IDENTITY)`
### Strategy Options:
- **IDENTITY** - Database auto-increment (MySQL, PostgreSQL)
- **SEQUENCE** - Database sequence (Oracle, PostgreSQL)
- **AUTO** - JPA chooses automatically
- **TABLE** - Uses a separate table (portable but slower)
---
## RESULT
```sql
-- MySQL generates this
CREATE TABLE employees (employee_id BIGINT AUTO_INCREMENT PRIMARY KEY,);
```
---
**Nullable** means a variable, field, parameter, or database column is allowed to contain a `null` value.
---
@ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})2private List<Role> roles;
**Cascade** means when an operation is performed on the parent entity, the same operation is automatically applied to the related entities. cascade = {CascadeType.PERSIST, CascadeType.MERGE}


**@ManyToMany(**cascade = {CascadeType.PERSIST, CascadeType.MERGE}) means that when the parent entity is saved or updated, the same operation is automatically applied to its related entities. It is commonly used because it simplifies persistence and updates while avoiding the risks of accidentally deleting shared entities that can occur with CascadeType.REMOVE. 🚀

# Cascade Types
---
| **Cascade Type** | **Purpose**                          |
|------------------|--------------------------------------|
| `PERSIST`        | Save related entities                |
| `MERGE`          | Update related entities              |
| `REMOVE`         | Delete related entities              |
| `REFRESH`        | Reload from database                 |
| `DETACH`         | Remove from persistence context      |
| `ALL`            | Includes all cascade operations      |
---


JpaRepository Inheritance Hierarchy
Repository (marker interface)
    ↓
CrudRepository (basic CRUD: save, findById, delete, etc.)
    ↓
PagingAndSortingRepository (pagination and sorting)
    ↓
JpaRepository (JPA-specific: flush, batch operations)


# JPA ↔ Hibernate ↔ Repository Relationship
---
## JPA ↔ Hibernate
- **JPA says:** "There should be an `@Entity` annotation"
- **Hibernate does:** "I recognize `@Entity` and map to database"
- **JPA defines:** `persist()` method
- **Hibernate implements:** The actual SQL INSERT logic
---
## Hibernate ↔ Repository
- **Repository declares:** `save(user)`
- **Spring translates:** `entityManager.persist(user)`
- **Hibernate executes:** `INSERT INTO users...`
---
## JPA ↔ Repository
- **Repository uses:** JPA annotations (`@Entity`, `@Id`)
- **Repository calls:** JPA EntityManager methods
- **Repository simplifies:** JPA boilerplate code
---









# `@Service` Annotation
---
## Purpose:
- Marks class as Spring-managed service bean
- Component scanning auto-detects and creates instance
- Semantically indicates business logic layer
---

## `@Service` vs `@Component`:
- **`@Service`** = specialized `@Component` for business logic
- Same functionality, but `@Service` is more descriptive
- Use `@Service` for service layer, `@Component` for generic beans
---


**@Transactional** is a Spring annotation that creates a transaction boundary around a method or class, ensuring that all database operations within that boundary execute as a single unit of work. If all operations succeed, the transaction is committed; if any operation fails, the transaction is rolled back to maintain data consistency and integrity. 🚀

# `@Transactional` Annotation
---
`@Transactional` is a Spring annotation used to define a **transaction boundary** around a method or class.
It ensures that a group of database operations are treated as **one single unit of work**.
Marks a method/class to execute within a database transaction. If anything fails, all changes are **rolled back**.
---
## What is a Transaction?
A group of database operations that either **all succeed** or **all fail together**.
---
@Transactional
public class EmployeeServiceImpl implements EmployeeService {
    // All methods run in transactions
}
WHAT: Database transaction management
WHY: Ensures data consistency (all-or-nothing operations)
@Transactional is a Spring annotation used to manage database transactions automatically. It ensures that a group of database operations are executed as a single unit of work.
Defines how transactions behave when one transactional method calls another.
Common values: @Transactional(propagation = Propagation.REQUIRED)Show more lines
REQUIRED (default) → Use existing transaction or create a new one.
REQUIRES_NEW → Always create a new transaction.
SUPPORTS → Use existing transaction if available.

# HTTP Method Mappings

---

| **Annotation**     | **HTTP Method** | **Purpose**              | **Idempotent?** |
|--------------------|-----------------|--------------------------|-----------------|
| `@GetMapping`      | GET             | Retrieve data            | Yes             |
| `@PostMapping`     | POST            | Create new resource      | No              |
| `@PutMapping`      | PUT             | Update/Replace resource  | Yes             |
| `@PatchMapping`    | PATCH           | Partial update           | No              |
| `@DeleteMapping`   | DELETE          | Delete resource          | Yes             |

---

## 📝 Note:
**Idempotent:** Multiple identical requests have the same effect as a single request
---
# HTTP Status Codes
---
| **Code** | **Meaning**                | **When to Use**                              |
|----------|----------------------------|----------------------------------------------|
| 200      | OK                         | GET, PUT (update existing)                   |
| 201      | CREATED                    | POST (new resource)                          |
| 204      | NO CONTENT                 | DELETE                                       |
| 400      | BAD REQUEST                | Validation failure                           |
| 401      | UNAUTHORIZED               | Missing/invalid credentials                  |
| 403      | FORBIDDEN                  | Valid user, insufficient permissions         |
| 404      | NOT FOUND                  | GET/PUT/DELETE non-existent resource         |
| 409      | CONFLICT                   | Creating duplicate email                     |
| 500      | INTERNAL SERVER ERROR      | Uncaught exceptions                          |
---
## Example Usage in Controllers:









Check versions:
java -version
mvn -version
# Run the application
mvn spring-boot:run
# Clean and package the application
mvn clean package
# Run the generated JAR
java -jar target/CRUD-0.0.1-SNAPSHOT.jar

tree src /F
# Clean and rebuild
mvn clean install

# Run application
mvn spring-boot:run










# Run migrations
mvn flyway:migrate

# Get migration info
mvn flyway:info

# Validate migrations
mvn flyway:validate

# Repair schema history
mvn flyway:repair

# Clean database (⚠️ DANGER - removes all data!)
mvn flyway:clean

# Baseline existing database
mvn flyway:baseline


http://localhost:8080/api/employees
http://localhost:8080/api/employees/3
{
  "firstName": "Mohammad",
  "lastName": "Shikhi",
  "email": "mohammad.a.shikhi@capgemini.com",
  "department": "Engineering",
  "position": "Developer"
}