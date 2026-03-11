# Inventory Management System API

## Project Overview

This project is a backend REST API developed using **Java and Spring Boot** for managing inventory, products, users, and orders.
The system supports **authentication, role-based authorization, product management, and order processing**, while automatically updating inventory when orders are placed.

The API is designed to be consumed by a frontend application for inventory operations.

---

# Technologies Used

* Java 17
* Spring Boot
* Spring Security
* JWT Authentication
* MySQL
* Spring Data JPA
* Swagger (OpenAPI)

---

# Project Implementation (Day-Wise)

## Day 1 – Project Setup

* Created Spring Boot project using Maven
* Added dependencies:

  * Spring Web
  * Spring Data JPA
  * Spring Security
  * MySQL Driver
  * Swagger
* Configured MySQL database connection
* Created project structure:

  * Controller
  * Service
  * Repository
  * Entity

---

## Day 2 – User Module

* Created **User entity**
* Implemented **Role (ADMIN / USER)**
* Created:

  * UserRepository
  * UserService
  * UserController
* Implemented APIs:

  * Register User
  * Login User
* Implemented password encryption using **BCrypt**

---

## Day 3 – JWT Authentication

* Implemented **JWT token authentication**
* Created:

  * JwtUtil
  * JwtAuthFilter
  * SecurityConfig
* Secured protected APIs using Spring Security
* Integrated **Swagger authorization support**

---

## Day 4 – Product Management

Implemented **Product Management APIs**.

Features implemented:

* Create product
* Update product
* Delete product
* Get product by ID
* Get all products
* Product search by name
* Pagination support

Access Control:

* **ADMIN** can create, update, and delete products
* **USER** can only view products

Product fields:

* name
* description
* price
* quantity

---

## Day 5 – Order Management

Implemented **Order System**.

Entities created:

* Order
* OrderItem

Features implemented:

* Create order with multiple products
* Validate product availability
* Reduce inventory quantity automatically
* Calculate total order price
* Store order details

---

## Day 6 – Final Improvements

* Implemented **Order APIs**

  * Create order
  * Get all orders
  * Get order by ID
  * Update order status
* Added **Global Exception Handling**
* Implemented **input validation**
* Tested APIs using Swagger
* Verified database tables and data consistency

---

# API Documentation

Swagger UI:

http://localhost:8080/swagger-ui/index.html

---

# Database

Database Name:

inventory_db

Tables:

* users
* product
* orders
* order_item

---

# How to Run the Project

1. Create database in MySQL

inventory_db

2. Configure database credentials in

application.properties

3. Run the application

InventorySystemApplication.java

4. Open Swagger UI

http://localhost:8080/swagger-ui/index.html

---

# Key Features

* JWT Authentication
* Role Based Authorization
* Product CRUD APIs
* Product Search
* Product Pagination
* Order Creation
* Automatic Inventory Update
* Global Exception Handling
* Swagger API Documentation
