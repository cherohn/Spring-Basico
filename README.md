🚀 Spring Basic REST API

A minimal RESTful API built with Java and Spring Boot to demonstrate core backend development concepts, including CRUD operations, HTTP methods, data persistence, and API testing.

🛠 Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- H2 Database
- Postman


📌 Project Overview

This project was created to strengthen backend fundamentals and understand how REST APIs work in real-world applications.
It implements a basic CRUD system exposing HTTP endpoints for data manipulation and retrieval.

The focus is on:
- REST architecture principles
- Layered structure (Controller → Service → Repository)
- HTTP request/response handling
- Integration with an in-memory database
- API testing and validation

🔄 Implemented Endpoints

The API supports the following operations:

🔹 Create (POST)
Create a new resource.

🔹 Read (GET)
Retrieve all stored resources.

🔹 Search (GET with parameters)
Retrieve filtered resources based on query parameters.

🔹 Update (PUT)
Update an existing resource.

🔹 Delete (DELETE)
Remove a resource from the database.

🗄 Database

The project uses H2 Database, an in-memory database ideal for development and testing environments.
It allows:
Fast setup (no external installation required)
Automatic schema creation
Web console access at:
http://localhost:8080/h2-console

🧪 API Testing

All endpoints were tested using Postman to simulate real HTTP requests and validate:
Request body handling
Status codes
CRUD operations behavior
Search functionality

👨‍💻 Author

Matheus Garcez - Backend Developer (Java & Spring Boot)
