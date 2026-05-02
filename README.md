# Book-Author Management System

A Spring Boot web application for managing books and authors in a library system.

## Features

- CRUD operations for Authors and Books
- MySQL database integration
- JSP-based UI with responsive design
- JPA/Hibernate ORM
- Comprehensive test suite

## Prerequisites

- Java 21
- MySQL 8.0 or higher
- Maven 3.6+

## Setup Instructions

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd bookauthor
   ```

2. **Database Setup**
   - Create a MySQL database named `library_db`

3. **Configuration (Choose one method)**

   **Method 1: Environment Variables (Recommended)**
   ```bash
   export DB_URL="jdbc:mysql://localhost:3306/library_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC"
   export DB_USERNAME="your_db_username"
   export DB_PASSWORD="your_db_password"
   ```

   **Method 2: Local Properties File**
   ```bash
   cp src/main/resources/application-example.properties src/main/resources/application.properties
   # Edit application.properties with your database credentials
   ```

4. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

5. **Access the Application**
   Open your browser and go to: `http://localhost:8080`

## Configuration

The application uses `src/main/resources/application.properties` for configuration, which is gitignored for security. 

- **For development**: Use environment variables or create a local `application.properties` file
- **Template**: `application-example.properties` contains the configuration structure with placeholder values
- **Database**: The application will automatically create the necessary tables using JPA/Hibernate

## Testing

Run the test suite:
```bash
mvn test
```

## Project Structure

- `src/main/java/` - Java source code
- `src/main/resources/` - Configuration files
- `src/main/webapp/` - JSP views and static assets
- `src/test/` - Test files

## Technologies Used

- Spring Boot 3.2.0
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL
- JSP/JSTL
- Maven
- H2 (for testing)

## Author

Sai Shashank Chinthala

## Security

- Database credentials are externalized using environment variables
- `application.properties` is gitignored to prevent credential exposure
- Use `application-example.properties` as a configuration template

## License

This project is for educational purposes.