# Product Catalog - Kotlin & Quarkus

An educational port of my [Product Catalog](https://github.com/grgks/product-catalog) project from **Java / Spring Boot** to **Kotlin / Quarkus**.

The goal is to learn Kotlin and Quarkus by rebuilding a project I already know, layer by layer, and comparing each piece with its Java / Spring Boot equivalent.

> 🚧 Work in progress

## Tech Stack

| Concern | Original (Java) | This port (Kotlin) |
|---|---|---|
| Language | Java 21 | Kotlin 2.4 (JVM 21) |
| Framework | Spring Boot | Quarkus 4 |
| Persistence | Spring Data JPA | Hibernate ORM with Panache |
| Database | H2 (file-based) | H2 (file-based) |
| Validation | Jakarta Bean Validation | Jakarta Bean Validation |
| Build | Gradle (Kotlin DSL) | Gradle (Kotlin DSL) |

## Progress

- [x] Entity & enum
- [x] Repository with combined search/filter query
- [x] Request / response DTOs with validation
- [x] Database configuration (dev & test profiles)
- [ ] Entity ↔ DTO mapping (extension functions)
- [ ] Service layer
- [ ] REST resource (CRUD)
- [ ] Global error handling (ExceptionMapper)
- [ ] Integration tests

## Key Differences Learned

| Spring Boot | Quarkus / Kotlin |
|---|---|
| `JpaRepository` (interface) | `PanacheRepository` (class) |
| `@Query` / derived method names | Methods calling `list()`, `count()` with JPQL fragments |
| Java `record` DTOs | `data class` with `val` |
| Lombok `@Getter/@Setter` | Kotlin `var` properties |
| Validation on record components | Validation with `@field:` target |
| `static` factory methods | `companion object` |
| `application-test.properties` | `%test.` profile prefix |
| `spring.jpa.hibernate.ddl-auto` | `quarkus.hibernate-orm.schema-management.strategy` |

## Running Locally

Requires **Java 21**.

```bash
./gradlew quarkusDev
```

- API: http://localhost:8080
- Dev UI: http://localhost:8080/q/dev-ui

Dev mode supports live reload: code changes are applied on the next request.

## Project Structure

```
src/main/kotlin/com/grgks/
├── dto/          # Request / response DTOs
├── entity/       # JPA entities
├── enums/        # Enums
├── exception/    # Custom exceptions & mappers
├── repository/   # Panache repositories
├── resource/     # REST endpoints
└── service/      # Business logic
```