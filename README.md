# Bookstore Management API

A backend system for managing books, users, and orders using **Spring Boot**.  
The API supports authentication, role-based access control, and scalable book management.

## Tech Stack

- Java
- Spring Boot
- Spring Security
- JWT Authentication
- MySQL
- Swagger
- Maven

## Features

- User registration and login
- JWT authentication
- Role-based access control (Admin / Customer)
- Book inventory management
- Order processing
- Pagination and search for books
- API documentation using Swagger

## API Endpoints

### Authentication

POST /api/register  
POST /api/login  

### Books

GET /api/books  
GET /api/books/{id}  
POST /api/books  
PUT /api/books/{id}  
DELETE /api/books/{id}  

### Orders

GET /api/orders  
POST /api/orders  
PUT /api/orders/{id}/status  

## Project Structure

src
├── controller
├── service
├── repository
├── model
├── security
└── config


## Running the Project

Clone the repository
git clone https://github.com/Sowmya-21/bookstore-api.git

Navigate to project folder
cd bookstore-api

Run the application
mvn spring-boot:run

Server runs at
http://localhost:8080


## Author

Sowmya Kanaparthi  
B.Tech Information Technology  
