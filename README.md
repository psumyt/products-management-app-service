# Products Management REST API

This is a simple Spring Boot REST API for managing items (e-commerce).

## Features
- Add an item
- Fetch item by ID
- In-memory storage using ArrayList
- Input validation using Spring Validation

## API Endpoints
1. POST /products   
   example:
   /products   
   json   
      {   
        "name": "Amul Milk",   
        "description": "Milk Dairy Porduct",   
        "price": 35   
      }
3. GET /products/{id}   
   example:
      /products/1

## Tech Stack
- Java 17
- Spring Boot
- Maven

## How to Run
1. Clone the repository
2. Run:
   mvn spring-boot:run
3. Server runs on:
   http://localhost:8080
