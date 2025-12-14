# Smart Travel Booking Platform

A distributed microservices-based travel booking platform built with Spring Boot 3+ and Java 17+.


## Microservices

### 1. User Service (Port: 8081)
- Manages user information
- Endpoints:
  - `GET /api/users/{id}` - Get user by ID
  - `GET /api/users/{id}/exists` - Check if user exists

### 2. Flight Service (Port: 8082)
- Manages flight information and availability
- Endpoints:
  - `GET /api/flights/{id}/availability` - Check flight availability

### 3. Hotel Service (Port: 8083)
- Manages hotel information and availability
- Endpoints:
  - `GET /api/hotels/{id}/availability` - Check hotel availability

### 4. Payment Service (Port: 8084)
- Processes payments
- Uses WebClient to communicate with Booking Service
- Endpoints:
  - `POST /api/payments/process` - Process payment

### 5. Notification Service (Port: 8085)
- Sends notifications to users
- Endpoints:
  - `POST /api/notifications/send` - Send notification

### 6. Booking Service (Port: 8086)
- Main orchestrator service
- Coordinates booking flow across all services
- Uses:
  - **WebClient** for User Service and Notification Service
  - **Feign Client** for Flight Service and Hotel Service
- Endpoints:
  - `POST /api/bookings` - Create a new booking
  - `GET /api/bookings/{id}` - Get booking by ID
  - `PUT /api/bookings/{id}/status` - Update booking status

## Communication Patterns

### WebClient Usage
- Booking Service → User Service
- Booking Service → Notification Service
- Payment Service → Booking Service

### Feign Client Usage
- Booking Service → Flight Service
- Booking Service → Hotel Service

## Booking Flow

1. User sends booking request with:
   - `userId`
   - `flightId`
   - `hotelId`
   - `travelDate`

2. Booking Service orchestrates:
   - Validates user via WebClient (User Service)
   - Checks flight availability via Feign Client (Flight Service)
   - Checks hotel availability via Feign Client (Hotel Service)
   - Calculates total cost
   - Stores booking as PENDING
   - Calls Payment Service via WebClient
   - Calls Notification Service via WebClient
   - Updates booking to CONFIRMED

## Technology Stack

- **Java**: 17+
- **Spring Boot**: 3.2.0
- **Spring Cloud**: 2023.0.0
- **Feign Client**: For service-to-service communication
- **WebClient**: For reactive REST calls
- **SpringDoc OpenAPI**: For API documentation (Swagger UI)
- **PostgreSQL**: Database for each service
- **Maven**: Build tool

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL database server running on localhost:5432
- PostgreSQL databases created:
  - `userdb`
  - `flightdb`
  - `hoteldb`
  - `paymentdb`
  - `notificationdb`
  - `bookingdb`

## Setup Instructions

1. **Create PostgreSQL databases**
   
   Connect to PostgreSQL and create the required databases:
   ```sql
   CREATE DATABASE userdb;
   CREATE DATABASE flightdb;
   CREATE DATABASE hoteldb;
   CREATE DATABASE paymentdb;
   CREATE DATABASE notificationdb;
   CREATE DATABASE bookingdb;
   ```

2. **Clone the repository**
   ```bash
   cd smart-travel-platform
   ```

3. **Build all services**
   ```bash
   mvn clean install
   ```

4. **Run each service** (in separate terminals or as background processes)

   ```bash
   # Terminal 1 - User Service
   cd user-service
   mvn spring-boot:run

   # Terminal 2 - Flight Service
   cd flight-service
   mvn spring-boot:run

   # Terminal 3 - Hotel Service
   cd hotel-service
   mvn spring-boot:run

   # Terminal 4 - Payment Service
   cd payment-service
   mvn spring-boot:run

   # Terminal 5 - Notification Service
   cd notification-service
   mvn spring-boot:run

   # Terminal 6 - Booking Service
   cd booking-service
   mvn spring-boot:run
   ```

   Or run all services from the parent directory:
   ```bash
   mvn spring-boot:run -pl user-service &
   mvn spring-boot:run -pl flight-service &
   mvn spring-boot:run -pl hotel-service &
   mvn spring-boot:run -pl payment-service &
   mvn spring-boot:run -pl notification-service &
   mvn spring-boot:run -pl booking-service
   ```

## API Testing

### Create a Booking

**Request:**
```bash
POST http://localhost:8086/api/bookings
Content-Type: application/json

{
  "userId": 1,
  "flightId": 1,
  "hotelId": 1,
  "travelDate": "2025-01-10"
}
```

**Note:** Flight and Hotel IDs are auto-generated starting from 1. Use the first available flight (ID: 1) and hotel (ID: 1) for testing.

**Response:**
```json
{
  "id": 1,
  "userId": 1,
  "flightId": 1,
  "hotelId": 1,
  "travelDate": "2025-01-10",
  "totalCost": 650.00,
  "status": "CONFIRMED",
  "createdAt": "2025-01-01T10:00:00",
  "updatedAt": "2025-01-01T10:00:05"
}
```

### Get Booking by ID

```bash
GET http://localhost:8086/api/bookings/1
```

### Check User

```bash
GET http://localhost:8081/api/users/1
```

### Check Flight Availability

```bash
GET http://localhost:8082/api/flights/1/availability
```

### Check Hotel Availability

```bash
GET http://localhost:8083/api/hotels/1/availability
```

## API Documentation (Swagger UI)

All services are equipped with **Swagger/OpenAPI** documentation for interactive API testing and exploration.

### Accessing Swagger UI

Once a service is running, access its Swagger UI documentation at:

| Service | Swagger UI URL | OpenAPI JSON |
|---------|---------------|--------------|
| User Service | http://localhost:8081/swagger-ui.html | http://localhost:8081/v3/api-docs |
| Flight Service | http://localhost:8082/swagger-ui.html | http://localhost:8082/v3/api-docs |
| Hotel Service | http://localhost:8083/swagger-ui.html | http://localhost:8083/v3/api-docs |
| Payment Service | http://localhost:8084/swagger-ui.html | http://localhost:8084/v3/api-docs |
| Notification Service | http://localhost:8085/swagger-ui.html | http://localhost:8085/v3/api-docs |
| Booking Service | http://localhost:8086/swagger-ui.html | http://localhost:8086/v3/api-docs |

### Features

- **Interactive API Testing**: Test all endpoints directly from the browser
- **Request/Response Examples**: View example requests and responses
- **Schema Documentation**: Explore data models and DTOs
- **Try It Out**: Execute API calls with real-time responses
- **API Grouping**: APIs are organized by service tags

### Usage

1. Start any service (e.g., `mvn spring-boot:run` in the service directory)
2. Open the Swagger UI URL in your browser (e.g., `http://localhost:8081/swagger-ui.html`)
3. Explore the API endpoints, view schemas, and test requests directly from the interface

## Service Ports

| Service | Port | Database |
|---------|------|----------|
| User Service | 8081 | userdb |
| Flight Service | 8082 | flightdb |
| Hotel Service | 8083 | hoteldb |
| Payment Service | 8084 | paymentdb |
| Notification Service | 8085 | notificationdb |
| Booking Service | 8086 | bookingdb |

## Project Structure

```
smart-travel-platform/
├── user-service/
│   ├── src/main/java/com/smarttravel/user/
│   └── pom.xml
├── flight-service/
│   ├── src/main/java/com/smarttravel/flight/
│   └── pom.xml
├── hotel-service/
│   ├── src/main/java/com/smarttravel/hotel/
│   └── pom.xml
├── payment-service/
│   ├── src/main/java/com/smarttravel/payment/
│   └── pom.xml
├── notification-service/
│   ├── src/main/java/com/smarttravel/notification/
│   └── pom.xml
├── booking-service/
│   ├── src/main/java/com/smarttravel/booking/
│   └── pom.xml
└── pom.xml
```

## Features

- ✅ RESTful API design
- ✅ Inter-service communication using Feign Client and WebClient
- ✅ Exception handling with proper error responses
- ✅ Data validation
- ✅ PostgreSQL database with sample data
- ✅ Clean architecture with separation of concerns
- ✅ DTOs for request/response mapping
- ✅ Global exception handlers
- ✅ Swagger/OpenAPI documentation for all services
- ✅ Interactive API testing via Swagger UI

## Notes

- All services use PostgreSQL databases (userdb, flightdb, hoteldb, paymentdb, notificationdb, bookingdb)
- Database credentials: username=`postgres`, password=`hasini123`
- Sample data is loaded via `data.sql` files on first startup
- Each service runs independently on its own port
- No service discovery or API gateway is used (direct URL configuration)
- Make sure PostgreSQL is running on localhost:5432 before starting services

## Postman Collection

A Postman collection is provided in `Smart_Travel_Platform.postman_collection.json` for easy API testing.

