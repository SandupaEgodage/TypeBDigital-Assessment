# Hello World API

A simple Spring Boot HTTP API with a single endpoint that greets users based on the first letter of their name.

## Endpoint

```
GET /hello-world?name={name}
```

### Responses

| Condition | Status | Body |
|---|---|---|
| First letter is A-M (case-insensitive) | `200 OK` | `{"message": "Hello Alice"}` |
| First letter is N-Z (case-insensitive) | `400 Bad Request` | `{"error": "Invalid Input"}` |
| `name` is missing or empty | `400 Bad Request` | `{"error": "Invalid Input"}` |

### Examples

```bash
curl "http://localhost:8080/hello-world?name=alice"
# {"message":"Hello Alice"}

curl "http://localhost:8080/hello-world?name=Nancy"
# {"error":"Invalid Input"}

curl "http://localhost:8080/hello-world"
# {"error":"Invalid Input"}
```

## How to Run The Application

**Prerequisites:** Java 21+, Gradle (or use the included `gradlew` wrapper)

```bash
./gradlew bootRun
```

The server starts on `http://localhost:8080`.

On Windows:
```bash
gradlew.bat bootRun
```

## How to Run The Tests

```bash
./gradlew test
```

Test reports are generated at `build/reports/tests/test/index.html`.

On Windows:
```bash
gradlew.bat test
```

## Project Structure

```
src/
├── main/java/com/example/helloWorld/
│   ├── HelloWorldApplication.java           # Spring Boot entry point
│   ├── controller/HelloWorldController.java # REST controller
│   ├── service/HelloWorldService.java       # Business logic (Service layer)
│   └── exception/InvalidInputException.java # Custom exception
└── test/java/com/example/helloWorld/
    ├── controller/HelloWorldControllerTest.java # MockMvc integration tests
    └── service/HelloWorldServiceTest.java        # Unit tests
```

## Assumptions

- The name is capitalized in the response using only the first character (e.g., `alice` → `Alice`, `aLICE` → `ALICE` remains as-is beyond the first letter).
- A name consisting entirely of whitespace is treated as blank and returns 400.
- Non-alphabetic first characters (digits, symbols) return 400, as they fall outside the alphabetic range of A-Z.
- The alphabet split is inclusive: A-M (13 letters) are valid, N-Z (13 letters) are invalid.
