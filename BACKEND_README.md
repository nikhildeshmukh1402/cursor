# Dealer Management System - Spring Boot Backend

This is a complete Spring Boot backend implementation for the Mahindra Truck and Bus Dealer Management System, designed to handle vehicle enquiry management with full CRUD operations, business logic, and REST APIs.

## 🚀 Features

- **Complete Enquiry Management**: Create, read, update, delete vehicle enquiries
- **Customer Management**: Handle customer information and relationships
- **Vehicle Specifications**: Comprehensive vehicle detail management
- **User & Role Management**: Multi-role access control
- **Auto-Number Generation**: Automatic enquiry and prospect number generation
- **Advanced Search**: Full-text search across enquiries and customers
- **RESTful APIs**: Complete REST API with OpenAPI/Swagger documentation
- **Data Validation**: Comprehensive input validation
- **Error Handling**: Standardized error responses
- **Pagination**: Paginated responses for large datasets
- **Auditing**: Automatic creation and update timestamps

## 🏗️ Architecture

### Technology Stack
- **Framework**: Spring Boot 3.2.1
- **Java Version**: 17
- **Database**: MySQL 8.0+
- **ORM**: Spring Data JPA / Hibernate
- **Security**: Spring Security (JWT ready)
- **Documentation**: OpenAPI 3 / Swagger UI
- **Build Tool**: Maven
- **Validation**: Jakarta Validation (Bean Validation)

### Project Structure
```
src/main/java/com/mahindra/dealermanagement/
├── DealerManagementSystemApplication.java    # Main application class
├── common/
│   └── enums/                                 # All enum definitions
├── config/
│   └── OpenApiConfig.java                     # Swagger configuration
├── controller/                                # REST controllers
│   ├── EnquiryController.java
│   └── CustomerController.java
├── dto/
│   ├── request/                               # Request DTOs
│   │   ├── EnquiryCreateRequest.java
│   │   ├── EnquiryVehicleDetailRequest.java
│   │   └── CustomerCreateRequest.java
│   └── response/                              # Response DTOs
│       ├── EnquiryResponse.java
│       ├── CustomerResponse.java
│       ├── UserResponse.java
│       └── ApiResponse.java
├── entity/                                    # JPA entities
│   ├── BaseEntity.java
│   ├── Enquiry.java
│   ├── EnquiryVehicleDetail.java
│   ├── Customer.java
│   ├── User.java
│   ├── Microhub.java
│   ├── VehicleModel.java
│   └── LookupTable.java
├── repository/                                # JPA repositories
│   ├── EnquiryRepository.java
│   ├── CustomerRepository.java
│   └── [Other repositories...]
└── service/                                   # Business logic services
    ├── EnquiryService.java
    ├── CustomerService.java
    └── [Other services...]
```

## 🛠️ Setup Instructions

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

### Database Setup
1. **Create Database**: Execute the SQL file from the database setup:
   ```sql
   mysql -u root -p < dealer_management_system.sql
   ```

2. **Update Configuration**: Modify `src/main/resources/application.yml`:
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/dealer_management_system
       username: your_username
       password: your_password
   ```

### Running the Application

1. **Clone and Navigate**:
   ```bash
   cd /workspace
   ```

2. **Build Project**:
   ```bash
   mvn clean compile
   ```

3. **Run Application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Verify Setup**:
   - Application: http://localhost:8080/api
   - Swagger UI: http://localhost:8080/api/swagger-ui.html
   - Health Check: http://localhost:8080/api/actuator/health

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Main Endpoints

#### Enquiry Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/enquiries` | Create new enquiry |
| GET | `/enquiries` | Get all enquiries (paginated) |
| GET | `/enquiries/{id}` | Get enquiry by ID |
| GET | `/enquiries/number/{enquiryNo}` | Get enquiry by number |
| GET | `/enquiries/customer/{customerId}` | Get customer enquiries |
| GET | `/enquiries/stage/{stage}` | Get enquiries by stage |
| PUT | `/enquiries/{id}/stage/{stage}` | Update enquiry stage |
| DELETE | `/enquiries/{id}` | Soft delete enquiry |
| GET | `/enquiries/search?q={term}` | Search enquiries |

#### Customer Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/customers` | Create new customer |
| GET | `/customers` | Get all customers |
| GET | `/customers/{id}` | Get customer by ID |

### Sample API Requests

#### Create New Enquiry
```bash
curl -X POST http://localhost:8080/api/enquiries \
  -H "Content-Type: application/json" \
  -d '{
    "enquiryDate": "2025-01-20",
    "customerId": "CUST001",
    "userId": 1,
    "sourceOfEnquiry": "PHONE_CALL",
    "segment": "SCV",
    "vehicleDetails": [{
      "modelCode": "BOLERO_PU",
      "modelOffered": "Bolero Pickup Single Cab",
      "vehicleCategory": "PICKUP",
      "quantityRequired": 1
    }]
  }'
```

#### Get All Enquiries
```bash
curl -X GET "http://localhost:8080/api/enquiries?page=0&size=10"
```

#### Search Enquiries
```bash
curl -X GET "http://localhost:8080/api/enquiries/search?q=CUST001"
```

### Response Format
All API responses follow this standardized format:
```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": { ... },
  "error": null,
  "timestamp": "2025-01-20T10:30:00"
}
```

## 🗃️ Database Integration

### Entity Relationships
- **Enquiry** ↔ **Customer** (Many-to-One)
- **Enquiry** ↔ **User** (Many-to-One)
- **Enquiry** ↔ **Microhub** (Many-to-One)
- **Enquiry** ↔ **EnquiryVehicleDetail** (One-to-Many)

### Key Features
- **Auto-generated IDs**: Enquiry and Prospect numbers auto-generated
- **Soft Deletes**: Records marked as inactive instead of deletion
- **Audit Fields**: Automatic creation and update timestamps
- **Data Validation**: Comprehensive validation at entity and DTO levels

## 🔧 Configuration Options

### Application Properties (`application.yml`)
```yaml
# Server Configuration
server:
  port: 8080
  servlet:
    context-path: /api

# Database Configuration
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dealer_management_system
    username: root
    password: password
  
  jpa:
    hibernate:
      ddl-auto: validate  # Options: create, update, validate, none
    show-sql: false       # Set to true for SQL debugging

# Logging Configuration
logging:
  level:
    com.mahindra: DEBUG
    org.springframework.security: DEBUG
```

## 🧪 Testing

### API Testing with Swagger
1. Navigate to: http://localhost:8080/api/swagger-ui.html
2. Explore all available endpoints
3. Test API calls directly from the browser

### Sample Test Data
The database includes sample data:
- 3 Customers (CUST001, CUST002, CUST003)
- 4 Users with different roles
- 3 Microhub locations
- 5 Vehicle models
- Sample enquiries for testing

## 🚦 Error Handling

### Common HTTP Status Codes
- **200 OK**: Successful retrieval
- **201 Created**: Successful creation
- **400 Bad Request**: Validation errors
- **404 Not Found**: Resource not found
- **500 Internal Server Error**: System errors

### Error Response Format
```json
{
  "success": false,
  "message": "Validation failed",
  "data": null,
  "error": "Customer not found with ID: CUST999",
  "timestamp": "2025-01-20T10:30:00"
}
```

## 📈 Business Logic

### Enquiry Stage Flow
```
PROSPECT → QUALIFIED → PROPOSAL → NEGOTIATION → CLOSED_WON/CLOSED_LOST
```

### Number Generation
- **Enquiry Numbers**: ENQ{YEAR}{SEQUENCE} (e.g., ENQ2025001)
- **Prospect Numbers**: PROS{YEAR}{SEQUENCE} (e.g., PROS2025001)

### Validation Rules
- Customer ID must exist
- User ID must exist and be active
- Enquiry numbers are unique
- Vehicle details are optional but validated if provided

## 🔍 Advanced Features

### Search Functionality
- Search across enquiry numbers, prospect numbers, customer IDs
- Case-insensitive partial matching
- Paginated results

### Filtering Options
- By enquiry stage
- By customer
- By date range
- By user/sales person

### Pagination
- Default page size: 20 records
- Maximum page size: 100 records
- Sort by any field

## 🚀 Deployment

### Production Considerations
1. **Environment Variables**: Use environment-specific configurations
2. **Database**: Configure production MySQL settings
3. **Security**: Enable Spring Security with JWT
4. **Logging**: Configure appropriate log levels
5. **Monitoring**: Enable actuator endpoints for health checks

### Docker Deployment (Optional)
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/dealer-management-system-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 📞 Support

### Troubleshooting
1. **Database Connection Issues**: Check MySQL service and credentials
2. **Port Conflicts**: Change server port in application.yml
3. **Build Failures**: Ensure Java 17 and Maven are installed correctly

### Development Tips
1. Use Swagger UI for API testing
2. Enable SQL logging for debugging: `spring.jpa.show-sql=true`
3. Check application logs in `logs/dealer-management-system.log`

---

**Note**: This backend is fully compatible with the MySQL database schema and provides a complete foundation for the Dealer Management System frontend integration.