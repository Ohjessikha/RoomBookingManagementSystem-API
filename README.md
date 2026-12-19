# Room Booking Management System – Backend

A secure REST API backend for a full-stack **Room Booking Management System**, developed using Java, Spring Boot, MongoDB, and JWT-based authentication.

The application supports user registration, authentication, room management, and booking operations with role-based access control for USER and ADMIN accounts.

## Project Links

- **Live Backend API (Render):** https://roombookingmanagementsystem-api.onrender.com
- **Live Frontend (Vercel):** https://room-booking-management-system-fron.vercel.app/
- **Live Frontend (Render):** https://roombookingmanagementsystem-frontend.onrender.com
- **Backend Repository:** https://github.com/Ohjessikha/RoomBookingManagementSystem-API
- **Frontend Repository:** https://github.com/Ohjessikha/RoomBookingManagementSystem-Frontend

## 1. Technologies Used

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Security
- Spring Data MongoDB
- MongoDB Atlas
- JWT Authentication (JJWT)
- BCrypt Password Encryption
- Maven
- JUnit and Spring Boot Test
- Springdoc OpenAPI / Swagger UI
- Render (Backend Deployment)

## 2. Features

### Authentication and Authorization
- User registration and login.
- JWT-based stateless authentication.
- Secure password hashing using BCrypt.
- Role-based access control with USER and ADMIN roles.
- Protected REST API endpoints.

### Room Management
- View all active rooms.
- Retrieve individual room details.
- Admin can create new rooms.
- Admin can update room information.
- Admin can deactivate rooms.

### Booking Management
- Users can book available rooms.
- Users can view their own bookings.
- Users can retrieve and cancel their own bookings.
- Admin can view all bookings.
- Prevention of overlapping room bookings.
- Booking time and room availability validation.

### Security
- JWT validation for protected endpoints.
- Admin-only access to administrative operations.
- Booking ownership verification at the service layer.
- Prevention of users accessing or cancelling other users' bookings.
- Backend validation of booking requests.
- CORS configuration for frontend applications.

## 3. Application Architecture

The backend follows a layered Spring Boot architecture:

- **Controller Layer:** Handles incoming REST API requests.
- **Service Layer:** Contains business logic, booking validation, and ownership checks.
- **Repository Layer:** Communicates with MongoDB.
- **Model Layer:** Defines application entities.
- **DTO Layer:** Handles request and response data.
- **Security Layer:** Manages JWT authentication and role-based authorization.
- **Configuration Layer:** Contains application and API documentation configurations.

## 4. User Roles and Permissions

### USER
- Register and log in.
- View available rooms.
- Book rooms.
- View personal bookings.
- Retrieve personal booking details.
- Cancel personal bookings.
- View own profile.

### ADMIN
- Log in to the admin account.
- Perform normal authenticated user operations.
- View all bookings.
- View registered users.
- Create rooms.
- Update room details.
- Deactivate rooms.

Administrative endpoints are protected using Spring Security's `@PreAuthorize("hasRole('ADMIN')")`.

## 5. REST API Endpoints

All endpoints except registration, login, and health check require JWT authentication.

### Authentication

| Method | Endpoint | Permission | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register a new user |
| POST | `/api/auth/login` | Public | Authenticate and receive JWT |

### Health Check

| Method | Endpoint | Permission | Purpose |
|---|---|---|---|
| GET | `/api/health` | Public | Check backend health |

### Room Management

| Method | Endpoint | Permission | Purpose |
|---|---|---|---|
| GET | `/api/rooms` | Authenticated | Get all active rooms |
| GET | `/api/rooms/{id}` | Authenticated | Get room details |
| POST | `/api/admin/rooms` | ADMIN | Create a room |
| PUT | `/api/admin/rooms/{id}` | ADMIN | Update a room |
| DELETE | `/api/admin/rooms/{id}` | ADMIN | Deactivate a room |

### Booking Management

| Method | Endpoint | Permission | Purpose |
|---|---|---|---|
| POST | `/api/bookings` | Authenticated | Create a booking |
| GET | `/api/bookings` | Authenticated | Get personal bookings |
| GET | `/api/bookings/{id}` | Authenticated | Get personal booking details |
| PATCH | `/api/bookings/{id}/cancel` | Authenticated | Cancel a personal booking |
| GET | `/api/admin/bookings` | ADMIN | View all bookings |

### User Management

| Method | Endpoint | Permission | Purpose |
|---|---|---|---|
| GET | `/api/users/me` | Authenticated | View current user's profile |
| GET | `/api/admin/users` | ADMIN | View all registered users |

## 6. Database

The application uses MongoDB for persistent storage.

Main collections include:

- `users` – Stores registered user information and roles.
- `rooms` – Stores room details and active status.
- `bookings` – Stores booking information, user references, room references, time slots, and booking status.

MongoDB Atlas can be used for cloud database hosting.

## 7. Booking Validation and Security

The backend performs validation before creating a booking.

- Checks that the requested room exists.
- Checks that the room is active.
- Ensures the end time is after the start time.
- Prevents overlapping bookings for the same room when existing bookings are PENDING or CONFIRMED.
- Associates each booking with the authenticated user's ID.
- Retrieves only the authenticated user's bookings through normal user booking endpoints.
- Checks booking ownership before viewing or cancelling an individual booking.
- Rejects attempts to access another user's booking with HTTP 403 Forbidden.

If a room is already booked for the requested time slot, the API rejects the booking request with HTTP 409 Conflict.

## 8. Authentication Flow

1. Register an account using `POST /api/auth/register`.
2. Log in using `POST /api/auth/login`.
3. Receive a JWT token after successful authentication.
4. Include the token in protected API requests.

Authorization header:

`Authorization: Bearer <your-jwt-token>`

The backend validates the token and identifies the authenticated user before processing protected requests.

## 9. API Documentation – Swagger

The project includes Swagger UI through Springdoc OpenAPI.

**Local Swagger UI:**

http://localhost:8080/swagger-ui/index.html

**Local OpenAPI JSON:**

http://localhost:8080/v3/api-docs

Swagger supports interactive API testing and JWT bearer-token authorization through the Authorize option.

The deployed Swagger URLs are available when the deployed backend includes the Swagger configuration and dependency.

## 10. Run Locally

### Prerequisites

- Java JDK 21
- Maven
- MongoDB or MongoDB Atlas
- Git

### Step 1: Clone the repository

```bash
git clone https://github.com/Ohjessikha/RoomBookingManagementSystem-API.git
```

### Step 2: Open the project directory

```bash
cd RoomBookingManagementSystem-API
```

### Step 3: Configure environment variables

The application requires the following environment variables:

- `MONGODB_URI` – MongoDB connection string.
- `JWT_SECRET` – Secret key used for JWT signing.
- `JWT_EXPIRATION_MS` – JWT expiration duration (optional; defaults to 86400000 milliseconds).

Example for Windows CMD:

```cmd
set "MONGODB_URI=your_mongodb_connection_string"
set "JWT_SECRET=your_secure_jwt_secret"
set "JWT_EXPIRATION_MS=86400000"
```

Use your actual MongoDB connection string and a securely generated JWT secret. Never commit database credentials or JWT secrets to GitHub.

### Step 4: Run the application

```bash
mvn spring-boot:run
```

The backend runs on:

http://localhost:8080

### Step 5: Run tests

```bash
mvn clean test
```

## 11. Deployment

The backend is deployed using Render.

**Production API URL:**

https://roombookingmanagementsystem-api.onrender.com

The frontend communicates with the backend through REST API requests.

The production deployment requires its own environment variables for MongoDB connectivity and JWT configuration.

## 12. Testing

Backend tests are executed using Maven and Spring Boot testing tools.

Latest confirmed test result:

| Test Result | Value |
|---|---:|
| Tests run | 10 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build status | SUCCESS |

Authentication and authorization were also manually verified:

- Successful login returned HTTP 200.
- Authenticated user profile access returned HTTP 200.
- USER access to the admin users endpoint returned HTTP 403.
- ADMIN access to the admin users endpoint returned HTTP 200.

## 13. Future Enhancements

- Email notifications for booking confirmations.
- Advanced room availability calendar.
- Booking history and reporting.
- Improved administrative analytics.
- Additional automated integration tests.

---

**Project:** Room Booking Management System  
**Backend:** Spring Boot REST API  
**Database:** MongoDB  
**Authentication:**JWT
**Deployment:** Render