# Risk Central Mock Service

Mock service that simulates an external credit risk evaluation service (Central de Riesgo).

## Overview

This is a lightweight Spring Boot microservice that provides deterministic credit score evaluations based on document identification. It's designed to simulate an external risk central service for testing and development purposes.

## Features

- **Deterministic Scoring**: Same document always returns the same score
- **Score Range**: 300-950
- **Risk Classification**:
  - HIGH: 300-500
  - MEDIUM: 501-700
  - LOW: 701-950
- **No Database**: Stateless service using hash-based calculations

## API Endpoints

### Evaluate Risk
```http
POST /risk-evaluation
Content-Type: application/json

{
  "document": "1017654321",
  "amount": 5000000,
  "term": 36
}
```

**Response:**
```json
{
  "document": "1017654321",
  "score": 642,
  "riskLevel": "MEDIUM",
  "detail": "Moderate credit risk. Score: 642. Acceptable credit history with some delays."
}
```

### Health Check
```http
GET /health
```

## Running the Service

### With Maven
```bash
./mvnw spring-boot:run
```

### With Java
```bash
./mvnw clean package
java -jar target/risk-central-mock-service-1.0.0.jar
```

The service will start on **port 8081**.

## Algorithm

1. **Seed Generation**: Convert document to numeric seed using `hashCode()`
2. **Score Calculation**: Map seed to range 300-950 using modulo operation
3. **Risk Classification**: Classify based on score thresholds
4. **Detail Generation**: Create descriptive message based on risk level

## Example Test

```bash
curl -X POST http://localhost:8081/risk-evaluation \
  -H "Content-Type: application/json" \
  -d '{
    "document": "1017654321",
    "amount": 5000000,
    "term": 36
  }'
```

## Integration

This service is consumed by the `credit-application-service` during credit application evaluation process.

Configuration in `credit-application-service`:
```properties
risk-central.url=http://localhost:8081/risk-evaluation
```

## Notes

- This is a **mock service** for development/testing
- No authentication required
- Stateless - no data persistence
- Deterministic - same input always produces same output

