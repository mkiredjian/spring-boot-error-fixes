# 07 — Spring Boot + MySQL with Docker

Run MySQL in a container instead of installing it.

| Folder | Who starts MySQL? | Datasource settings |
|---|---|---|
| `manual/` | you: `docker compose up -d` | three properties |
| `auto-start/` | Spring Boot, through `spring-boot-docker-compose` (Boot 3.1+) | none |

## Run it
```bash
cd manual
docker compose up -d        # first start takes a moment
mvn spring-boot:run

curl -X POST localhost:8080/products -H "Content-Type: application/json" -d '{"name":"Coffee"}'
curl localhost:8080/products
```
`port is already allocated`? The MySQL from the repo root also uses 3306. Stop it first: run
`docker compose down` in the repo root.

Restart the app and call the last command again: the product is still there.

For `auto-start/`, skip `docker compose up` and just run the app. The container stops when the app stops.

## If your app runs in a container too
`localhost` is then the app's own container. Use the service name:
`jdbc:mysql://mysql:3306/shop`
