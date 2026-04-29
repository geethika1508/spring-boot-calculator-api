# Spring Boot Calculator API

## Features
- Supports +, -, *, /
- Works with numbers and Roman numerals
- Prevents mixed input types
- Handles errors (divide by zero, invalid input)
- Swagger UI for testing

## Endpoint
POST /api/calculate

## Example

### Input
```json
{
  "a": "X",
  "b": "V",
  "operator": "+"
}

### Output
XV

### Run the project
.\mvnw.cmd spring-boot:run

### Swagger
http://localhost:8080/swagger-ui.html