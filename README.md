# Item Management REST API

Simple Java Spring Boot application that provides REST APIs
for managing items using in-memory storage (ArrayList).

---

## Tech Stack
- Java 17
- Spring Boot
- Maven

---

## How to Run

mvn spring-boot:run

Application starts on:

http://localhost:8080

---

## API Endpoints

### Add Item

POST /api/items

Request Body:

{
  "name": "Laptop",
  "description": "Gaming Laptop",
  "price": 50000
}

Response:

{
  "id": 1,
  "name": "Laptop",
  "description": "Gaming Laptop",
  "price": 50000
}

---

### Get Item By ID

GET /api/items/{id}

Example:

GET /api/items/1

Response:

{
  "id": 1,
  "name": "Laptop",
  "description": "Gaming Laptop",
  "price": 50000
}

---

## Validation

- name must not be empty  
- description must not be empty  
- price must not be null  

If validation fails, API returns 400 Bad Request.

---

## Storage

Uses in-memory ArrayList.  
No database is required.  
Data will be lost when application restarts.

---

## Notes

This project was created as a sample task for a Freelance Java Developer opportunity.
