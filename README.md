# Trading Service (Order Booking & Portfolio API)

## Tech Stack

* Java 21
* Spring Boot 3.5
* MySQL
* JPA (Hibernate)
* JUnit 5 + Mockito

---

## Features Implemented

* Place BUY/SELL Order
* Fill Order (execute)
* Cancel Order
* Portfolio Management
* Sector-wise breakdown
* Sector Overlap calculation
* Risk analysis (HIGH / MEDIUM / LOW)

---

## Business Rules

* Max 3 PENDING orders per trader
* SELL not allowed if insufficient shares
* Only PENDING orders can be filled or cancelled

---

## Overlap Logic

* Pure Java implementation (no DB dependency)
* Based on unique stock symbols
* Formula:
  Overlap = (2 × common stocks) / (portfolio + basket) × 100

---

## Testing

* Unit tests using JUnit and Mockito
* Covered success, failure, and edge cases
* Code coverage: ~77%

---

## How to Run

1. Clone project
2. Configure MySQL in application.properties
3. Run Spring Boot application
4. Use Postman to test APIs

---

## Assumptions

* Overlap is calculated based on unique stocks, not quantity
* Portfolio is updated only after order is filled

---

## What is Skipped (Future Improvements)

* Authentication & Authorization (Security)
* Pagination for large data
* Logging (SLF4J)
* Caching (Redis)
* Microservices split (currently single service for simplicity)
* Dockerization

---

## Design Decisions

* Single service to maintain consistency between order and portfolio
* DTO used to separate API layer from entity
* Global exception handling for clean error responses
