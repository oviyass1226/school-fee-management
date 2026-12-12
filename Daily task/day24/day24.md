# Day 24 — Spring Core Concepts (Notification Lab)

## Topic
Spring Core IoC Container, Constructor Injection, `@Primary`, `@Qualifier`, Bean Lifecycle (`@PostConstruct` / `@PreDestroy`), and Bean Scopes (`singleton` vs `prototype`)

## Daily Hands-on Task
- Built a Spring Core Maven project inside [`required files/`](required%20files/):
  - [`NotificationSender.java`](required%20files/src/main/java/com/notification/NotificationSender.java) — notification contract.
  - [`EmailNotificationSender.java`](required%20files/src/main/java/com/notification/EmailNotificationSender.java) — `@Primary` bean with `@PostConstruct`/`@PreDestroy` lifecycle logs.
  - [`SmsNotificationSender.java`](required%20files/src/main/java/com/notification/SmsNotificationSender.java) — named bean (`"smsSender"`) with `@PostConstruct`/`@PreDestroy` lifecycle logs.
  - [`NotificationService.java`](required%20files/src/main/java/com/notification/NotificationService.java) — constructor injection using `@Primary` and `@Qualifier("smsSender")`.
  - [`PrototypeAuditToken.java`](required%20files/src/main/java/com/notification/PrototypeAuditToken.java) — `@Scope("prototype")` bean.
  - [`NotificationLabApp.java`](required%20files/src/main/java/com/notification/NotificationLabApp.java) — runs `AnnotationConfigApplicationContext`, dispatches notifications, and prints `System.identityHashCode` for singleton vs prototype beans.
- Captured actual execution output in [`output.txt`](output.txt).

## Deliverable
- [`required files/pom.xml`](required%20files/pom.xml)
- [`required files/src/main/java/com/notification/NotificationLabApp.java`](required%20files/src/main/java/com/notification/NotificationLabApp.java)
- [`output.txt`](output.txt)

## Git Commit
`day-24: spring-core-concepts`

## Done When
- `NotificationLabApp` compiles and runs with `@Primary`, `@Qualifier`, lifecycle callbacks, and singleton vs prototype identity hash codes verified in `output.txt`
