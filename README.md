# Banking System Backend

A Spring Boot application providing a RESTful API for banking operations such as user management, account handling, loans, transactions, and branches.

## Features

- RESTful services for user registration, account creation, transaction management, and loan processing
- Secure endpoints using Spring Security (Basic Authentication)
- Data persistence with Spring Data JPA and MySQL
- Validation and exception handling for robust API response
- Unit testing with JUnit 5 to ensure code quality

## Technologies

- Java 17
- Spring Boot 3.5.4
- Spring Data JPA
- Spring Security
- MySQL
- Maven (with Maven Wrapper included)
- JUnit 5

## Prerequisites

- JDK 17 or higher installed
- MySQL database up and running
- Maven (or use included Maven Wrapper)
- Git (optional for version control)


### Configure Database

Update `src/main/resources/application.properties` with appropriate MySQL connection details.

Example:
spring.datasource.url=jdbc:mysql://localhost:3306/banking_db
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

### Run Application

Using Maven Wrapper:

./mvnw spring-boot:run

text

Or with Maven installed:

mvn spring-boot:run

text

The application will start on `http://localhost:8080`.

### Testing API

Use Postman or any REST client to make requests:

- `POST /api/users` - Create a user
- `GET /api/users` - Get user list
- `POST /api/accounts` - Create an account
- `GET /api/accounts` - List accounts

**Authentication:** Use Basic Auth with username as `user` and the password printed in the console at startup.

## Running Tests

Execute unit tests with:

./mvnw test

text

## Project Structure

- `com.shubham.banking_system` - Base package
- `controller` - REST controllers
- `model` - Entity classes
- `repository` - Spring Data repositories
- `service` - Business logic
- `config` - Security and app configurations
- `exception` - Custom exception handling
- `dto` - Data transfer objects

## Contributing

Contributions are welcome! Please fork the repository and submit pull requests.

## License

This project is licensed under the MIT License.

---
