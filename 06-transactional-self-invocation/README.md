# 06 — `@Transactional` not working: no rollback when you call it from the same class

There is no error message. The payment fails, but the money is already gone:

```
POST /pay?from=1&to=99&amount=100   -> 404, account 99 does not exist
GET  /accounts/1                    -> balance 900, it should still be 1000
```

No MySQL or Docker needed (in-memory H2).

## Why it happens
Spring starts the transaction in a **proxy** wrapped around your bean. `pay()` calls `transfer()`
on `this`, so the call skips the proxy and `@Transactional` is ignored. Each `save()` then commits
in its own small transaction, and there is nothing to roll back.

The log shows it: `Transaction active? false`.

| Folder | Fix | Transaction active? | Balance after the failure |
|---|---|---|---|
| `broken/` | — reproduces the bug | false | 900 |
| `fix1-separate-bean/` | `transfer()` moves to `TransferService` | true | 1000 |
| `fix2-outer-method/` | `@Transactional` goes on `pay()`, which the controller calls | true | 1000 |

**Which one?** Fix 2 if the whole method should be one transaction. Fix 1 if `pay()` also does slow
work, such as an HTTP call, that should stay outside the transaction.

## Still not rolling back?
- The exception is **checked**: by default only `RuntimeException` and `Error` roll back.
  Use `@Transactional(rollbackFor = Exception.class)`.
- You **catch** the exception inside the method, so the proxy never sees it.
- The method is **private**: a proxy cannot intercept it.

## Run it
IntelliJ: pick **06 broken**, **06 fix1-separate-bean** or **06 fix2-outer-method** from the Run
dropdown, then send the requests in `requests.http`.

```bash
cd 06-transactional-self-invocation/broken && mvn test    # asserts the money is lost
cd ../fix1-separate-bean && mvn test                      # asserts the rollback
cd ../fix2-outer-method && mvn test                       # asserts the rollback
```
