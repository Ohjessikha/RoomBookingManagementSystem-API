# Room Booking Management System – Backend

A full-stack **Room Booking Management System** backend built using Spring Boot, Java, MongoDB, and JWT-based authentication. The application provides secure REST APIs for user authentication, room management, and booking operations with role-based access control.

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
- JWT Authentication
- BCrypt Password Encryption
- Maven
- JUnit and Spring Boot Test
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
- Users can cancel their bookings.
- Admin can view all bookings.
- Booking status management.
- Prevention of overlapping room bookings.

### Security
- JWT validation for protected endpoints.
- Admin-only room management operations.
- Users can access their own booking information.
- Backend validation of booking requests.
- CORS configuration for local and deployed frontend applications.

## 3. Application Architecture

The backend follows a layered Spring Boot architecture:

- **Controller Layer:** Handles incoming REST API requests.
- **Service Layer:** Contains business logic and booking validation.
- **Repository Layer:** Communicates with MongoDB.
- **Model Layer:** Defines application entities.
- **DTO Layer:** Handles request and response data.
- **Security Layer:** Manages JWT authentication and role-based authorization.

## 4. User Roles and Permissions

### USER
- Register and log in.
- View available rooms.
- Book rooms.
- View personal bookings.
- Cancel personal bookings.

### ADMIN
- Log in to the admin dashboard.
- View room and booking information.
- Create rooms.
- Edit room details.
- Deactivate rooms.
- View all bookings.

## 5. REST API Endpoints

All endpoints except registration and login require JWT authentication.

### Authentication

| Method | Endpoint | Permission | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register a new user |
| POST | `/api/auth/login` | Public | Authenticate and receive JWT |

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
| GET | `/api/bookings/{id}` | Authenticated | Get booking details |
| PATCH | `/api/bookings/{id}/cancel` | Authenticated | Cancel a booking |
| GET | `/api/admin/bookings` | ADMIN | View all bookings |

## 6. Database

The application uses MongoDB for persistent storage.

Main collections include:

- `users` – Stores registered user information and roles.
- `rooms` – Stores room details and active status.
- `bookings` – Stores booking information, user references, room references, time slots, and booking status.

## 7. Booking Validation

The backend performs booking validation before creating a reservation.

- Validates the requested room.
- Checks the selected start and end times.
- Prevents overlapping bookings for the same room.
- Prevents unauthorized users from accessing other users' bookings.
- Supports booking cancellation.

If a room is already booked for the requested time slot, the API rejects the booking request.

## 8. Authentication Flow

1. Register a new account using `POST /api/auth/register`.
2. Log in using `POST /api/auth/login`.
3. Receive a JWT token after successful authentication.
4. Include the token in protected API requests.

Authorization header:

`Authorization: Bearer <your-jwt-token>`

## 9. Run Locally

### Prerequisites

- Java JDK 21
- Maven
- MongoDB or MongoDB Atlas
- Git

### Step 1: Clone the repository

```bash
git clone https://github.com/Ohjessikha/RoomBookingManagementSystem-API.git
```

### Step 2: Open the project

```bash
cd RoomBookingManagementSystem-API
```

### Step 3: Configure MongoDB

Configure the MongoDB connection string using the application's environment configuration.

Example:

```text
MONGODB_URI=your_mongodb_connection_string
```

Do not commit database credentials or secrets to GitHub.

### Step 4: Run the application

```bash
mvn spring-boot:run
```

The backend runs on:

`http://localhost:8080`

### Step 5: Run tests

```bash
mvn clean test
```

## 10. Deployment

The backend is deployed on Render.

**Production API URL:**

https://roombookingmanagementsystem-api.onrender.com

The frontend communicates with this backend through REST API requests.

## 11. Testing

Backend testing is performed using Maven and Spring Boot testing tools.

The latest confirmed test result:

- Tests run: 10
- Failures: 0
- Errors: 0
- Skipped: 0
- Build status: SUCCESS

## 12. Future Enhancements

- Email notifications for booking confirmations.
- Advanced room availability calendar.
- Booking history and reporting.
- Improved administrative analytics.
- Additional automated integration tests.

---

**Project:** Room Booking Management System  
**Backend:** Spring Boot REST API  
**Database:** MongoDB  
**Deployment:** Render