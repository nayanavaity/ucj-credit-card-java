# UCJ — Unified Customer Journey
### Java 17 · Spring Boot 3 · Oracle · GCP · ICICI Bank · 2024

> **Role:** Chief Manager (IT) · ICICI Bank
> **Stack:** Java 17 · Spring Boot 3 · Oracle 19c · GCP Cloud Run · GitHub CI/CD

## Overview
REST API backend for ICICI Bank UCJ platform — processes credit card
sourcing requests end-to-end. Deployed on GCP Cloud Run with Oracle 19c.

## Structure
```
src/main/java/com/icici/ucj/
├── UCJApplication.java              Spring Boot entry point
├── controller/ApplicationController.java   7 REST endpoints
├── service/ApplicationService.java         Business logic + async CIBIL
├── model/CreditCardApplication.java        JPA entity + validations
└── resources/application.properties        GCP + Oracle config
```

## API Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| POST | /api/v1/applications | Submit new application |
| GET | /api/v1/applications/{id} | Check status by ID |
| GET | /api/v1/applications/pan/{pan} | Lookup by PAN |
| GET | /api/v1/applications?status=PENDING | Agent queue |
| PATCH | /api/v1/applications/{id}/status | Update status |
| POST | /api/v1/applications/{id}/credit-check | Async CIBIL check |
| GET | /api/v1/applications/summary | Daily dashboard |

## Run
```bash
mvn clean install
mvn spring-boot:run
```
