# 01 — "Failed to configure a DataSource: 'url' attribute is not specified"

▶ Video: [Watch on YouTube](https://youtu.be/N6MP1KV9Hg8)

```
***************************
APPLICATION FAILED TO START
***************************

Description:

Failed to configure a DataSource: 'url' attribute is not specified and no embedded
datasource could be configured.

Reason: Failed to determine a suitable driver class
```

## Why it happens
`spring-boot-starter-data-jpa` (or any JDBC starter) plus a JDBC driver is on the classpath,
so `DataSourceAutoConfiguration` tries to build a `DataSource` — but finds no `spring.datasource.url`.

| Folder | What it shows |
|---|---|
| `broken/` | Reproduces the error |
| `fix1-properties/` | Fix 1 — add `spring.datasource.*` properties |
| `fix2-profile/` | Fix 2 — the URL is in `application-dev.properties`; activate the `dev` profile |
| `fix3-exclude/` | Fix 3 — no database needed: exclude `DataSourceAutoConfiguration` |

## Run it
```bash
# from the repo root: start MySQL for fix1 / fix2
docker compose up -d

cd 01-datasource-url/broken          && mvn spring-boot:run   # fails (on purpose)
cd ../fix1-properties                && mvn spring-boot:run   # starts, connects to MySQL
cd ../fix2-profile                   && mvn spring-boot:run   # starts with profile "dev"
cd ../fix3-exclude                   && mvn spring-boot:run   # starts without a database
```

## Checklist
- [ ] `spring.datasource.url` spelled correctly (not `spring.datasource.uri`, not `spring.data.source.url`)
- [ ] The profile holding the settings is active (`The following 1 profile is active: "dev"` in the log)
- [ ] The properties file is in `src/main/resources`
