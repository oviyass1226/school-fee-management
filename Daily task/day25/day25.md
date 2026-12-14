# Day 25 — Spring Boot Fundamentals

## Topic
Spring Boot Starters (`web`, `actuator`), `@ConfigurationProperties`, `dev`/`prod` Profiles, and Auto-Configuration Report (`--debug`)

## Daily Hands-on Task
- Created a Spring Boot 3.4.3 Maven application inside [`required files/`](required%20files/):
  - [`pom.xml`](required%20files/pom.xml) — `spring-boot-starter-web` and `spring-boot-starter-actuator`.
  - [`AppSettingsProperties.java`](required%20files/src/main/java/com/bootlab/AppSettingsProperties.java) — `@ConfigurationProperties(prefix = "app.lab")` externalising 3 settings (`environmentName`, `supportEmail`, `maxBatchSize`).
  - [`BootLabController.java`](required%20files/src/main/java/com/bootlab/BootLabController.java) — exposes `GET /api/settings`.
  - [`BootFundamentalsApplication.java`](required%20files/src/main/java/com/bootlab/BootFundamentalsApplication.java) — logs bound `@ConfigurationProperties` on startup.
  - [`application-dev.properties`](required%20files/src/main/resources/application-dev.properties) & [`application-prod.properties`](required%20files/src/main/resources/application-prod.properties) — profile-specific overrides.
- Ran `mvn clean package`, verified `dev` vs `prod` profile switching, and inspected the `--debug` auto-configuration `CONDITIONS EVALUATION REPORT` in [`output.txt`](output.txt).

## Deliverable
- [`required files/pom.xml`](required%20files/pom.xml)
- [`required files/src/main/java/com/bootlab/BootFundamentalsApplication.java`](required%20files/src/main/java/com/bootlab/BootFundamentalsApplication.java)
- [`output.txt`](output.txt)

## Git Commit
`day-25: spring-boot-fundamentals`

## Done When
- Spring Boot app builds cleanly, switches `@ConfigurationProperties` across `dev`/`prod` profiles, and `--debug` auto-configuration report is captured in `output.txt`
