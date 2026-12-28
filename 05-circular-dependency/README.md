# 05 — "The dependencies of some of the beans in the application context form a cycle"

▶ Short: [Watch on YouTube](https://youtube.com/shorts/SvckK2KGDmA)

```
***************************
APPLICATION FAILED TO START
***************************

The dependencies of some of the beans in the application context form a cycle:

┌─────┐
|  orderService
↑     ↓
|  paymentService
└─────┘
```

No database or Docker needed.

## Why it happens
`OrderService` needs `PaymentService` in its constructor, and `PaymentService` needs
`OrderService` in its own. Spring can't create either one first.

| Folder | Fix | Starts? | Cycle gone? |
|---|---|---|---|
| `broken/` | — reproduces the error | no | no |
| `fix1-lazy/` | `@Lazy` on one constructor parameter: Spring injects a proxy | yes | no |
| `fix2-extract-service/` | `markPaid()` moves to `OrderStatusService`, which both services use | yes | yes |

**Which one?** Fix 2. `PaymentService` never needed all of `OrderService`, only `markPaid()`.
Use Fix 1 as a quick patch when you can't refactor yet.

## Don't "fix" it like this
```properties
spring.main.allow-circular-references=true
```
It can't help **constructor** injection: the app still fails to start with
`BeanCurrentlyInCreationException`. It only works for field or setter injection, where Spring can
create the object first and fill in the dependency later, and even there it just hides the cycle.

## Run it
IntelliJ: pick **05 broken**, **05 fix1-lazy** or **05 fix2-extract-service** from the Run dropdown.
For the two fixes, then send the requests in `requests.http`.

```bash
cd 05-circular-dependency/broken && mvn test    # asserts the app fails, with and without the setting
cd ../fix1-lazy && mvn test                     # asserts the app starts and a proxy was injected
cd ../fix2-extract-service && mvn test          # asserts the app starts
```
