# Health API

## Overview

This project exposes a simple health check endpoint.

## API Contract

### `GET /health`

Returns service health metadata.

### Response: `200 OK`

## Requirements

- Java 21
- Maven 3.9+

```json
{
  "status": "UP",
  "timestamp": "2026-05-14T12:00:00Z",
  "version": "1.0.0-SNAPSHOT",
  "environment": "default"
}
```
### Fields

| Field | Type | Description |
| --- | --- | --- |
| `status` | string | Current API status |
| `timestamp` | string | Server timestamp in ISO-8601 format |
| `version` | string | Application version |
| `environment` | string | Active Spring profile or `default` |

## Structured Logs
The application emits structured logs for:
- Application startup
- Health request received
- Health response returned

Example log format:
``` text
event=api_request method=GET path=/health status=processing
event=api_response method=GET path=/health status=200
```

## Setup
``` bash
mvn clean install
```
## Run
``` bash
mvn spring-boot:run
```
The service starts on:
``` text
http://localhost:8080
```
## Test the Endpoint
``` bash
curl http://localhost:8080/health
```
## Run Tests
``` bash
mvn test
```
## Expected Test Coverage
The test suite verifies:
- Happy path: `GET /health` returns `200 OK` and expected JSON fields
- Edge case: unsupported method `POST /health` returns `405 Method Not Allowed`
