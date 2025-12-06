# RideShare Backend API

A Spring Boot REST API for a ride-sharing service with JWT authentication, MongoDB, and role-based access control.

## Tech Stack

- **Spring Boot 3.2.0**
- **MongoDB** (Spring Data MongoDB)
- **JWT Authentication** (JSON Web Tokens)
- **Spring Security**
- **Jakarta Bean Validation**

## Features

- User registration and authentication with JWT
- Role-based authorization (ROLE_USER, ROLE_DRIVER)
- Ride management (request, accept, complete)
- Input validation
- Global exception handling
- BCrypt password encoding

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MongoDB (local or MongoDB Atlas)

## Configuration

1. Update `src/main/resources/application.properties` with your MongoDB connection string:
   ```properties
   spring.data.mongodb.uri=mongodb://localhost:27017/rideshare
   # OR for MongoDB Atlas:
   # spring.data.mongodb.uri=mongodb+srv://username:password@cluster.mongodb.net/rideshare?retryWrites=true&w=majority
   ```

## Running the Application

```bash
# Build the project
mvn clean package

# Run the application
mvn spring-boot:run
```

The API will be available at `http://localhost:8081`

## API Endpoints

### Authentication

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/api/auth/register` | Register a new user or driver | Public |
| POST | `/api/auth/login` | Login and get JWT token | Public |

### User Endpoints

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/api/v1/rides` | Create a ride request | ROLE_USER |
| GET | `/api/v1/user/rides` | Get user's rides | Authenticated |
| POST | `/api/v1/rides/{rideId}/complete` | Complete a ride | Authenticated |

### Driver Endpoints

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/v1/driver/rides/requests` | View pending ride requests | ROLE_DRIVER |
| POST | `/api/v1/driver/rides/{rideId}/accept` | Accept a ride | ROLE_DRIVER |
| POST | `/api/v1/rides/{rideId}/complete` | Complete a ride | Authenticated |

## API Usage Examples

### 1. Register a User

```bash
curl -X POST http://localhost:8081/api/auth/register \
     -H "Content-Type: application/json" \
     -d '{"username":"john","password":"1234","role":"ROLE_USER"}'
```

### 2. Register a Driver

```bash
curl -X POST http://localhost:8081/api/auth/register \
     -H "Content-Type: application/json" \
     -d '{"username":"driver1","password":"abcd","role":"ROLE_DRIVER"}'
```

### 3. Login

```bash
curl -X POST http://localhost:8081/api/auth/login \
     -H "Content-Type: application/json" \
     -d '{"username":"john","password":"1234"}'
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### 4. Create a Ride (User)

```bash
curl -X POST http://localhost:8081/api/v1/rides \
     -H "Authorization: Bearer <token>" \
     -H "Content-Type: application/json" \
     -d '{"pickupLocation":"LocationA","dropLocation":"LocationB"}'
```

### 5. View Pending Ride Requests (Driver)

```bash
curl -X GET http://localhost:8081/api/v1/driver/rides/requests \
     -H "Authorization: Bearer <token>"
```

### 6. Accept a Ride (Driver)

```bash
curl -X POST http://localhost:8081/api/v1/driver/rides/{rideId}/accept \
     -H "Authorization: Bearer <token>"
```

### 7. Complete a Ride

```bash
curl -X POST http://localhost:8081/api/v1/rides/{rideId}/complete \
     -H "Authorization: Bearer <token>"
```

### 8. Get User's Rides

```bash
curl -X GET http://localhost:8081/api/v1/user/rides \
     -H "Authorization: Bearer <token>"
```

## Request/Response Examples

### Register Request
```json
{
  "username": "john",
  "password": "1234",
  "role": "ROLE_USER"
}
```

### Login Request
```json
{
  "username": "john",
  "password": "1234"
}
```

### Create Ride Request
```json
{
  "pickupLocation": "LocationA",
  "dropLocation": "LocationB"
}
```

### Ride Response
```json
{
  "id": "69348fbbab2b2954b80f4ee7",
  "userId": "69348fb2ab2b2954b80f4ee5",
  "driverId": null,
  "pickupLocation": "LocationA",
  "dropLocation": "LocationB",
  "status": "REQUESTED",
  "createdAt": "2025-12-06T20:19:07.916+00:00"
}
```

### Error Response
```json
{
  "error": "VALIDATION_ERROR",
  "message": "Pickup location is required",
  "timestamp": "2025-12-06T19:36:11Z"
}
```

## Ride Status Flow

1. **REQUESTED** - User creates a ride request
2. **ACCEPTED** - Driver accepts the ride
3. **COMPLETED** - Ride is completed (by user or driver)

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── org/example/rideshare/
│   │       ├── model/          # Entity classes (User, Ride)
│   │       ├── repository/     # MongoDB repositories
│   │       ├── service/         # Business logic
│   │       ├── controller/      # REST controllers
│   │       ├── config/          # Security configuration
│   │       ├── dto/             # Data Transfer Objects
│   │       ├── exception/       # Exception handling
│   │       ├── filter/          # JWT authentication filter
│   │       └── util/            # Utility classes
│   └── resources/
│       └── application.properties
```

## Security

- All endpoints except `/api/auth/**` require JWT authentication
- JWT token must be included in the `Authorization` header: `Bearer <token>`
- Passwords are encoded using BCrypt
- Role-based access control for user and driver endpoints

## License

This project is for educational purposes.
