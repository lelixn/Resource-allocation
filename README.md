# Resource Management System (RMS)

A full-stack application for managing resources, allocations, and requests.

## Project Structure

- `frontend/`: Angular-based frontend application.
- `backend/backend/`: Spring Boot-based backend application.
- `database/`: Contains the SQL schema for the project.

## Prerequisites

- **Java 17+**
- **Node.js 18+**
- **Angular CLI** (`npm install -g @angular/cli`)
- **MySQL Database**
- **Maven** (optional, uses `./mvnw` wrapper)

## Setup Instructions

### 1. Database Setup

1. Create a MySQL database named `rms_db`.
2. Run the script located at `database/schema.sql` to initialize the tables.
3. Update `backend/backend/src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/rms_db
   spring.datasource.username=YOUR_USERNAME
   spring.datasource.password=YOUR_PASSWORD
   ```

### 2. Backend Setup

1. Navigate to the backend directory:
   ```bash
   cd backend/backend
   ```
2. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
   The backend will start on `http://localhost:8080`.

### 3. Frontend Setup

1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the development server:
   ```bash
   ng serve
   ```
   The frontend will be available at `http://localhost:4200`.

## Features

- User Authentication & Authorization (Admin, Manager, Employee)
- Resource Allocation & Tracking
- Activity Logging
- Dashboard Analytics
- Request Management System

## License

MIT
