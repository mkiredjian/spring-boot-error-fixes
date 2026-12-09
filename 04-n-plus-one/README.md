# 04 — The N+1 query problem in Spring Data JPA (101 queries → 1)

▶ Video: coming Mon 14 Dec on [Spring Fix](https://www.youtube.com/@SpringFix)

`GET /authors` returns 100 authors with their books. The broken version runs **101 SQL queries**:

```
select a1_0.id,a1_0.name from author a1_0                                  ← 1 query
select b1_0.author_id,b1_0.id,b1_0.title from book b1_0 where b1_0.author_id=?   ← ×100
```

No MySQL or Docker needed — in-memory H2, seeded with 100 authors × 2 books by `data.sql`.

## Why it happens
`@OneToMany` is LAZY. `findAll()` loads the authors in **1** query, then `author.getBooks()`
inside the loop triggers **1 more query per author** — N of them. 1 + N = N+1.

## How to spot it
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.generate_statistics=true
```
Hibernate then logs `… 101 JDBC statements executing …` at the end of the request.

| Folder | Fix | SQL queries for GET /authors |
|---|---|---|
| `broken/` | — reproduces N+1 | 101 |
| `fix1-entity-graph/` | `@EntityGraph(attributePaths = "books")` on `findAll()` (same as `left join fetch`) | 1 |
| `fix2-batch-size/` | `spring.jpa.properties.hibernate.default_batch_fetch_size=100` | 2 |
| `fix3-dto-projection/` | `select new …AuthorBookRow(a.name, b.title) from Author a left join a.books b` | 1 |

**Which one?** Fix 1 for a single page of data. Fix 2 when you paginate (join fetch + paging
loads everything into memory). Fix 3 for read-only APIs that need just a few columns.

## Don't "fix" it like this
`FetchType.EAGER` on the collection — Hibernate still loads it with a separate query per author
(still N+1), and now on every query that touches `Author`.

## Run it
IntelliJ: pick **04 broken**, **04 fix1-entity-graph**, … from the Run dropdown and open
http://localhost:8080/authors — then count the queries in the console.

Every module has a test that **asserts the exact query count** (Hibernate `Statistics`):
```bash
cd 04-n-plus-one/broken && mvn test     # asserts 101 statements
cd ../fix2-batch-size && mvn test       # asserts 2 statements
```
