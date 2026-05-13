# REST Calculator API

A simple Spring Boot REST API calculator that supports addition, subtraction, and in-memory storage of the last result.

## Features
- Addition: `GET /calc/add?a=5&b=3`
- Subtraction: `GET /calc/sub?a=10&b=4`
- Get Memory: `GET /calc/memory`
- Clear Memory: `POST /calc/memory/clear`
- In-memory storage (no database)

## Requirements
- Java 17+ (or compatible with your Spring Boot version)
- Maven

## How to Run

1. **Build the project:**
   ```sh
   mvn clean package
   ```
2. **Run the application:**
   ```sh
   mvn spring-boot:run
   ```
   or
   ```sh
   java -jar target/demo-*.jar
   ```

## API Endpoints & Examples

### 1. Addition
- **Request:**
  ```sh
  curl "http://localhost:8080/calc/add?a=5&b=3"
  ```
- **Response:**
  ```json
  { "result": 8 }
  ```

### 2. Subtraction
- **Request:**
  ```sh
  curl "http://localhost:8080/calc/sub?a=10&b=4"
  ```
- **Response:**
  ```json
  { "result": 6 }
  ```

### 3. Get Memory
- **Request:**
  ```sh
  curl "http://localhost:8080/calc/memory"
  ```
- **Response:**
  ```json
  { "memory": 6 }
  ```
  (returns the last result, or `null` if not set)

### 4. Clear Memory
- **Request:**
  ```sh
  curl -X POST "http://localhost:8080/calc/memory/clear"
  ```
- **Response:**
  ```json
  { "message": "Memory cleared" }
  ```

## Notes
- This API is **stateful**: memory is stored in the application instance (not RESTful in the strictest sense).
- No authentication or database is used.

## Testing Evidence
- See above for example `curl` commands and expected outputs.
- You can also use Postman or any REST client.

---

**Submission:**
- Zip the `demo` folder as `lastname_firstname_rest_calculator.zip` for submission.