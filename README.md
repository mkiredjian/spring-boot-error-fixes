# Spring Boot Error Fixes

Real Spring Boot / Java errors, reproduced and fixed — one folder per video.
Every example is a small, runnable Maven project (Java 21, Spring Boot 3.5).

| # | Error | Folder | Video |
|---|---|---|---|
| 01 | Failed to configure a DataSource: 'url' attribute is not specified | [01-datasource-url](01-datasource-url) | [▶ Watch](https://youtu.be/N6MP1KV9Hg8) |
| 02 | Communications link failure (Spring Boot → MySQL) | [02-communications-link-failure](02-communications-link-failure) | [▶ Watch](https://youtu.be/Erx4R84lOHc) |
| 03 | LazyInitializationException: could not initialize proxy - no Session | [03-lazy-initialization](03-lazy-initialization) | [▶ Watch](https://youtu.be/2Nq1QmSagDQ) |
| 04 | N+1 query problem (Spring Data JPA): 101 queries → 1 | [04-n-plus-one](04-n-plus-one) | [▶ Watch](https://youtu.be/db3iEFrPy4g) |
| 05 | Circular dependency: the dependencies of some of the beans form a cycle | [05-circular-dependency](05-circular-dependency) | [▶ Short](https://youtube.com/shorts/SvckK2KGDmA) |
| 06 | @Transactional not working: no rollback on a same-class call | [06-transactional-self-invocation](06-transactional-self-invocation) | coming soon |
| 07 | Spring Boot + MySQL with Docker (setup) | [07-mysql-docker](07-mysql-docker) | coming soon |

## Requirements
- Java 21+
- Maven 3.9+ (or open any module in IntelliJ IDEA)
- Docker (only for examples that need MySQL — 03, 04 and 06 use in-memory H2, 05 needs no database): `docker compose up -d`

## Run from IntelliJ
Every module's main class is `com.example.demo.DemoApplication`, so use the shared run
configurations in the Run dropdown (top right): **01 broken**, **01 fix3-exclude**, **02 fix1-mysql-running** …
They come from the `.run/` folder and point at the right module.

## Build everything
```bash
mvn -q package -DskipTests
```

YouTube channel: https://www.youtube.com/@SpringFix

Found a different cause for one of these errors? Open an issue — it may become the next video.
