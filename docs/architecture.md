# Employee Management Portal - Architecture

## Project Goal

Build a production-style Employee Management Portal using a Microservices Architecture.

The project will demonstrate:

* Java 17
* Spring Boot
* Spring Security
* JWT Authentication
* Kafka
* React
* MySQL
* Docker
* Git & GitHub Workflow
* JUnit 5
* Mockito

---

# Microservices

1. Auth Service
2. Employee Service
3. Audit Service
4. Notification Service
5. API Gateway
6. Common Library

---

# Frontend

React + Vite

---

# Database

Each microservice owns its own database.

Example:

* auth_db
* employee_db
* audit_db

---

# Authentication

JWT Authentication

Roles:

* ADMIN
* HR
* EMPLOYEE

---

# Kafka

Producer:

* Employee Service

Consumers:

* Audit Service
* Notification Service

---

# Git Workflow

main

↓

develop

↓

feature/*

↓

Pull Request

↓

Code Review

↓

Merge into develop

↓

Release

↓

Merge into main

---

# Testing

JUnit 5

Mockito

Integration Testing

---

# Docker

Every microservice will run inside Docker containers.

Kafka and MySQL will also run using Docker Compose.

---

# Frontend Features

* Login
* Dashboard
* Employee List
* Add Employee
* Update Employee
* Delete Employee
* Profile
* Search
* Pagination
* Sorting

---

# Backend Features

Authentication

Employee CRUD

Kafka Events

Audit Logging

Notifications

JWT Authorization

Exception Handling

Validation

Logging

Unit Testing
