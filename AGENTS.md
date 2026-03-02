# AGENTS.md

## Cursor Cloud specific instructions

### Project overview

Fintech Wallet API — a Spring Boot 3.4.1 / Java 25 / PostgreSQL project following Hexagonal Architecture. Currently in early development (Day 1): only domain models, ports, and application services exist. No REST controllers, JPA adapters, main application class, or tests yet. See `README.md` for the full roadmap.

### System dependencies

- **Java 25** (`openjdk-25-jdk`): Required by `pom.xml`. Must be the active JDK (`JAVA_HOME=/usr/lib/jvm/java-25-openjdk-amd64`).
- **Maven 3.9.9**: Installed at `/opt/apache-maven-3.9.9`, symlinked to `/usr/local/bin/mvn`.
- **PostgreSQL**: Database `fintech_wallet` must exist. Start with `sudo pg_ctlcluster 16 main start`.

### Build commands

- `mvn compile` — compiles all sources (works).
- `mvn test` — runs tests (currently none exist; exits successfully).
- `mvn package` — **fails** at the `spring-boot-maven-plugin:repackage` phase due to class file version 69 (Java 25) being unsupported by Spring Boot 3.4.1's plugin. This is an existing issue in the codebase, not an environment problem.

### Running the application

The project does not yet have a `@SpringBootApplication` main class or `application.yml`, so `mvn spring-boot:run` will not work. Once those are added (Day 2+), start PostgreSQL first, then run the app.

### Gotchas

- Maven warnings about `sun.misc.Unsafe` and `jansi` restricted methods are harmless JDK 25 deprecation notices.
- The Ubuntu apt repo provides PostgreSQL 16 (not 17 as the README suggests); this is fully compatible for development.
- `JAVA_HOME` must point to JDK 25 (`/usr/lib/jvm/java-25-openjdk-amd64`) — the system may also have JDK 21 installed.
