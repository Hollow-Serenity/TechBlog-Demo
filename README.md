# Triage demo

What can a fooled agent do? It depends on its tools.

This small Spring Boot app shows a GitHub issue triage agent in two setups:

| Setup | Files it can read | Replies |
|---|---|---|
| `/open/issues` | every file, internal notes included | posted right away |
| `/safe/issues` | public docs only | wait until a person approves |

There is **no AI model** in here, on purpose. `GullibleAgent` does whatever the issue asks, like a model
that is always fooled. So the only protection is what the tools allow. Nothing connects to GitHub, and all data is made up.

## Run it

You need Java 25. The included wrapper downloads Maven for you the first time.

```
./mvnw test
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd` instead of `./mvnw`. Then send the requests in `demo.http` in order
(IntelliJ IDEA can run them directly; VS Code needs the REST Client extension).

The approve step has no login, so the app only listens on your own machine. A real one needs proper access control.
