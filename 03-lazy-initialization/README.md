# 03 — LazyInitializationException: could not initialize proxy - no Session

▶ Video: [Watch on YouTube](https://youtu.be/2Nq1QmSagDQ)

```
org.hibernate.LazyInitializationException: failed to lazily initialize a collection of role:
com.example.demo.Author.books: could not initialize proxy - no Session
```

No MySQL or Docker needed — these examples use an in-memory H2 database seeded from `data.sql`.

## Why it happens
`@OneToMany` is **LAZY** by default. `authorRepository.findById(id)` runs in its own short
transaction; when it returns, the Hibernate session is closed. The first call to
`author.getBooks()` after that has no session to load from.

`spring.jpa.open-in-view=false` is set on purpose: Spring Boot's default (`true`) hides the
problem in web requests but keeps a DB connection open for the whole request.

| Folder | Fix | SQL queries for GET /authors/1 |
|---|---|---|
| `broken/` | — reproduces the error | 1, then the exception |
| `fix1-join-fetch/` | `@Query("select a from Author a left join fetch a.books where a.id = :id")` | 1 |
| `fix2-entity-graph/` | `@EntityGraph(attributePaths = "books")` on the repository method | 1 |
| `fix3-transactional-dto/` | `@Transactional(readOnly = true)` service method that returns a DTO | 2 |

## Don't "fix" it like this
- `FetchType.EAGER` — loads books everywhere, even where you don't need them, and causes N+1 queries.
- `spring.jpa.open-in-view=true` — hides the error, holds a DB connection for the whole request.
- `hibernate.enable_lazy_load_no_trans=true` — opens a new session per lazy load; a known anti-pattern.

## Run it
In IntelliJ pick **03 broken**, **03 fix1-join-fetch**, … from the Run dropdown, then open
http://localhost:8080/authors/1

Or verify everything with tests:
```bash
cd 03-lazy-initialization/broken && mvn test   # passes: asserts the exception happens
cd ../fix1-join-fetch && mvn test              # passes: returns 2 books
```

Expected response for the fixes:
```json
{"name":"Joshua Bloch","books":["Effective Java","Java Puzzlers"]}
```
