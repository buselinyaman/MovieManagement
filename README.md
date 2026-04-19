#Movie Management System

This project is a web-based Movie Management System developed using Spring Boot. It provides functionality for managing movies, categories, and genre relationships with authentication and role-based authorization.

--------------------------------------------------

#Overview

The application allows users to view movie data, while administrators can perform full management operations such as creating, updating, and deleting records. The system also supports assigning categories to movies through a relationship structure.

--------------------------------------------------

#Features

Movie management (create, update, delete, list)
Category management
Genre assignment (movie-category relationship)
Image upload for movies
User authentication (login/logout)
Role-based authorization (ADMIN / USER)
Access control with custom access-denied page
Responsive UI using Bootstrap
Layered architecture with DTO usage
Centralized exception handling
Logging of user actions

--------------------------------------------------

#Technologies

Java
Spring Boot
Spring Security
Spring Data JPA
Thymeleaf
PostgreSQL
Lombok
Bootstrap

--------------------------------------------------

src/main/java/com/sau/mm
├── controller
├── service
├── repository
├── model
├── dto
├── security
├── exception
└── config

--------------------------------------------------

#Key Components

Security
Configured via Spring Security
Role-based access control
Custom login and access-denied handling
Image Upload
Movie images are uploaded and stored in the server file system
Static resource mapping is handled via configuration
Data Handling
DTO pattern is used for data transfer
Services handle business logic
Repositories interact with the database

--------------------------------------------------

#Notes

Movie list is sorted by ID for better readability
Deleted records do not reset ID values due to database auto-increment behavior
Exception handling ensures system stability and proper error responses

--------------------------------------------------

#Author
Buse Selin Yaman
Software Engineering Student
