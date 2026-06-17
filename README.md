# Bus Ticket Booking System

A full-stack bus ticket booking application built with Spring Boot for the backend and React with Vite for the frontend.

## Repository structure

- `bus_ticket_booking_system/` - legacy or separate backend directory (not currently the main root app)
- `bus_ticket_booking_system_frontend/bus_ticket_booking_system/` - main application folder containing both backend and frontend source code
  - `src/main/java/` - Spring Boot backend Java sources
  - `src/main/resources/` - backend application resources and configuration
  - `src/` - React frontend source files
  - `public/` - frontend static assets
  - `target/` - generated build output for Maven
  - `pom.xml` - Maven build configuration
  - `package.json` - npm package configuration for frontend dependencies

## Prerequisites

- Java JDK 17+ installed
- Maven installed, or use the bundled Maven wrapper (`mvnw` / `mvnw.cmd`)
- Node.js 16+ installed
- npm installed

## Backend setup and run

1. Open a terminal in:
   `bus_ticket_booking_system_frontend/bus_ticket_booking_system`

2. Build the backend and run the Spring Boot application:

```powershell
./mvnw clean package
./mvnw spring-boot:run
```

If you already have Maven installed:

```powershell
mvn clean package
mvn spring-boot:run
```

3. The backend should start on `http://localhost:8080` by default.

## Frontend setup and run

1. Open a terminal in:
   `bus_ticket_booking_system_frontend/bus_ticket_booking_system`

2. Install frontend dependencies:

```powershell
npm install
```

3. Start the Vite development server:

```powershell
npm run dev
```

4. Open the URL shown in the terminal (usually `http://localhost:5173`).

## Common workflows

### Run backend and frontend together

- Start the backend first using Maven.
- Then start the frontend with `npm run dev`.
- Use the frontend app in the browser to interact with the backend APIs.

### Build for production

The project currently does not include a separate production build flow for the frontend and backend together. The main build is managed through Maven.

### Clean build artifacts

```powershell
./mvnw clean
```

## Useful commands

- `npm install` - install frontend dependencies
- `npm run dev` - start frontend development server
- `./mvnw clean package` - build backend and package the application
- `./mvnw spring-boot:run` - run Spring Boot backend

## Notes

- The backend is implemented in Spring Boot and uses JWT security, repositories, and services.
- The frontend is a React application using Vite.
- The repository contains generated Maven `target/` files. You can remove them by running `./mvnw clean`.

## License

Add your preferred license information here.
