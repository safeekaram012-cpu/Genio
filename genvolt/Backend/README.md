# GenVolt Backend

Premium Digital Marketing & IT Company Backend Application

## Technology Stack

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL Database
- Hibernate ORM
- Maven
- Lombok

## Project Structure

```
Backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── genvolt/
│   │   │           ├── GenvoltApplication.java (Main Application)
│   │   │           ├── config/ (Configuration classes)
│   │   │           ├── controller/ (REST Controllers)
│   │   │           ├── dto/ (Data Transfer Objects)
│   │   │           ├── exception/ (Exception Handling)
│   │   │           ├── model/ (Entity Models)
│   │   │           ├── repository/ (Data Access Layer)
│   │   │           └── service/ (Business Logic Layer)
│   │   └── resources/
│   │       └── application.properties
└── pom.xml
```

## Database Setup

1. Create MySQL database:
```sql
CREATE DATABASE genvolt_db;
```

2. Update database credentials in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/genvolt_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## Running the Application

1. Build the project:
```bash
mvn clean install
```

2. Run the application:
```bash
mvn spring-boot:run
```

3. Access the API at: `http://localhost:8080/api`

## API Endpoints

### Enquiries
- GET `/api/enquiries` - Get all enquiries
- GET `/api/enquiries/{id}` - Get enquiry by ID
- POST `/api/enquiries` - Create new enquiry
- PUT `/api/enquiries/{id}` - Update enquiry
- DELETE `/api/enquiries/{id}` - Delete enquiry
- GET `/api/enquiries/status/{status}` - Get enquiries by status
- PATCH `/api/enquiries/{id}/status` - Update enquiry status
- GET `/api/enquiries/search` - Search enquiries
- GET `/api/enquiries/statistics` - Get enquiry statistics

### Portfolios
- GET `/api/portfolios` - Get all portfolios
- GET `/api/portfolios/{id}` - Get portfolio by ID
- POST `/api/portfolios` - Create new portfolio
- PUT `/api/portfolios/{id}` - Update portfolio
- DELETE `/api/portfolios/{id}` - Delete portfolio
- GET `/api/portfolios/published` - Get published portfolios
- GET `/api/portfolios/category/{category}` - Get portfolios by category
- GET `/api/portfolios/statistics` - Get portfolio statistics

### Blogs
- GET `/api/blogs` - Get all blogs
- GET `/api/blogs/{id}` - Get blog by ID
- POST `/api/blogs` - Create new blog
- PUT `/api/blogs/{id}` - Update blog
- DELETE `/api/blogs/{id}` - Delete blog
- GET `/api/blogs/published` - Get published blogs
- GET `/api/blogs/category/{category}` - Get blogs by category
- GET `/api/blogs/recent` - Get recent blogs
- PATCH `/api/blogs/{id}/views` - Increment blog views
- GET `/api/blogs/statistics` - Get blog statistics

### Services
- GET `/api/services` - Get all services
- GET `/api/services/{id}` - Get service by ID
- POST `/api/services` - Create new service
- PUT `/api/services/{id}` - Update service
- DELETE `/api/services/{id}` - Delete service
- GET `/api/services/active` - Get active services
- GET `/api/services/featured` - Get featured services
- PATCH `/api/services/{id}/featured` - Toggle featured status
- GET `/api/services/statistics` - Get service statistics

## Features

- RESTful API architecture
- CRUD operations for all entities
- Validation with Jakarta Validation
- Global exception handling
- CORS configuration
- Automatic timestamp management
- Status management for entities
- Search functionality
- Statistics endpoints

## Development

### Adding New Entities

1. Create Model in `model/` package
2. Create Repository interface in `repository/` package
3. Create Service class in `service/` package
4. Create Controller in `controller/` package
5. Add validation annotations as needed

## Testing

Run tests with:
```bash
mvn test
```

## License

Copyright © 2024 GenVolt. All rights reserved.
