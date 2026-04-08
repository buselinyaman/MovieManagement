# MovieManagement

MovieManagement is a REST API project developed using **Java, Spring Boot, and Maven**.

The application manages movies, customers, and reservations. It follows a layered architecture and supports CRUD operations.

## Features

- Movie, Customer, and Reservation management
- REST API endpoints (CRUD operations)
- DTO usage for data transfer
- Service and Repository layers
- Exception handling and logging
- Swagger UI integration
- Tested with Postman

## Technologies

- Java
- Spring Boot
- Maven
- PostgreSQL / MySQL
- Swagger (OpenAPI)
- Postman

## Project Structure

- controller → handles HTTP requests
- service → business logic
- repository → database operations
- dto → data transfer objects
- model → entity classes
- utils → error handling

## API Testing

All endpoints were tested using **Postman** and can also be accessed via Swagger UI. 

## Example Endpoints

### Movie
- GET /movie/all
- POST /movie/add
- PUT /movie/update/{id}
- DELETE /movie/delete/{id}

### Customer
- GET /customer/all
- POST /customer/add

### Reservation
- GET /reservation/all
- POST /reservation/add

## How to Run

1. Clone the repository
2. Open in IntelliJ IDEA
3. Configure database connection
4. Run the application
5. Test endpoints with Postman or Swagger

## Author

Buse Selin Yaman
