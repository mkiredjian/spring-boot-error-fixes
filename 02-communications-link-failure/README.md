# 02 — "Communications link failure" (Spring Boot → MySQL)

▶ Video: [Watch on YouTube](https://youtu.be/Erx4R84lOHc)

```
com.mysql.cj.jdbc.exceptions.CommunicationsException: Communications link failure

The last packet sent successfully to the server was 0 milliseconds ago.
The driver has not received any packets from the server.
...
Caused by: java.net.ConnectException: Connection refused
```

## Why it happens
The MySQL driver opened (or tried to use) a TCP connection and got nothing back.
Three common reasons:

| Folder | Cause | Fix |
|---|---|---|
| `fix1-mysql-running/` | Nothing is listening on `host:3306` (MySQL stopped, wrong port) | Start MySQL, check `docker ps` shows `0.0.0.0:3306->3306/tcp` |
| `fix2-docker-hostname/` | App runs in Docker and uses `localhost` — that's the app container | Use the compose service name: `jdbc:mysql://mysql:3306/demo` + `depends_on: condition: service_healthy` |
| `fix3-idle-timeout/` | Works, then fails after idle: "last packet received ... 612,345 milliseconds ago" | `spring.datasource.hikari.max-lifetime` below MySQL `wait_timeout`, plus `keepalive-time` |

## Run it
```bash
# fix1 / fix3: MySQL from the repo root
docker compose up -d
cd 02-communications-link-failure/fix1-mysql-running && mvn spring-boot:run

# fix2: app + MySQL together in Docker
cd 02-communications-link-failure/fix2-docker-hostname && docker compose up --build
```

## Checklist
- [ ] `docker ps` (or `systemctl status mysqld`) — is MySQL running? Is port 3306 published?
- [ ] App inside Docker? Use the service name, never `localhost`
- [ ] Remote server? `bind-address` in my.cnf is not `127.0.0.1`, and the firewall allows 3306
- [ ] Fails only after idle time? `max-lifetime` < `wait_timeout` (and any firewall/LB idle timeout)
