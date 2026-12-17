# CineBook – Movie Ticket Booking System

CineBook is a full-stack movie ticket booking application that allows users to explore movies, view available shows, select seats, and book tickets.

## Features

- Browse available movies.
- Manage theatres, screens, and seats.
- Create and view movie shows.
- View seat availability for each show.
- Book available seats.
- Track booking status.

## Technologies Used

**Backend:** Java 17, Spring Boot, Spring Data JPA, Hibernate, REST APIs

**Frontend:** React.js, JavaScript, HTML, CSS, Vite

**Database:** MySQL

**Tools:** IntelliJ IDEA, VS Code, Postman, Maven, Git, GitHub

## Architecture

CineBook follows a simple client-server architecture.

- React frontend communicates with the backend through REST APIs.
- Spring Boot handles business logic and API requests.
- Spring Data JPA manages database operations.
- MySQL stores movies, theatres, screens, seats, shows, and bookings.

## Installation and Execution

### Backend

1. Clone the repository.
2. Configure MySQL credentials in `src/main/resources/application.properties`.
3. Run the Spring Boot application.

```bash
mvn spring-boot:run
```

Backend runs at `http://localhost:8080`.

### Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend runs at `http://localhost:5173`.

## Testing

- REST API testing using Postman and Swagger.
- Manual testing of movie, theatre, show, and booking operations.

## Known Limitations

- No temporary seat locking yet.
- No online payment integration.
- Basic frontend functionality; additional booking UI is under development.
- Concurrent booking protection is not implemented yet.

## Future Enhancements

- Temporary seat locking and concurrency handling.
- User authentication and authorization.
- Online payment integration.
- Booking history and cancellation.
- Improved responsive UI.
