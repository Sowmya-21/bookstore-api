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

## Architecture

The project follows a layered architecture:

Controller → Service → Repository → Database

- Controller: Handles HTTP requests and responses
- Service: Contains business logic
- Repository: Handles database operations using JPA
- Security: JWT authentication and authorization

## Database

Tables used:

Users
- id
- name
- email
- password
- role

Books
- id
- title
- author
- genre
- isbn
- price
- description
- stock_quantity

Orders
- id
- user_id
- book_id
- quantity
- status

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

## API Documentation (Swagger)

### Register API
![Register](Iscreenshots/register-api.png)

### Login API
![Login](screenshots/login-api.png)

### Add Book API
![Add Book](screenshots/add-book.png)

### Get Books UI
![Get Book](screenshots/get-books.png)

### Create Order API
![Create Order](screenshots/create-order.png)

### Get Orders API
![Get Order](screenshots/get-orders.png)

### Update Order API
![Update Order](screenshots/get-orders.png)

## API Documentation

Swagger UI available at:

http://localhost:8080/swagger-ui/index.html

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
