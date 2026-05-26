
# Digital Banking Project

This project is a web-based digital banking application. It provides a platform for managing bank accounts, customers, and transactions.

## Project Structure

The project is divided into two main parts:

*   **`DigitalBankingBack`**: A Spring Boot application that serves as the backend API.
*   **`DigitalBankingFront`**: An Angular application that provides the user interface.

## Backend (Spring Boot)

The backend is a Spring Boot application that provides a RESTful API for managing the banking system.

### Technologies Used

*   Java 21
*   Spring Boot 3.5.14
*   Spring Data JPA
*   Spring Web
*   Spring AI
*   PostgreSQL
*   Telegram Bots
*   Spring Security (OAuth2)
*   Lombok
*   Maven

### How to Run

1.  Navigate to the `DigitalBankingBack` directory.
2.  Make sure you have a PostgreSQL database running and configure the connection details in `src/main/resources/application.properties`.
3.  Run the application using the following Maven command:

    ```bash
    ./mvnw spring-boot:run
    ```

## Frontend (Angular)

The frontend is an Angular application that provides a user-friendly interface for interacting with the banking system.

### Technologies Used

*   Angular 19.2.0
*   Bootstrap 5.3.8
*   RxJS
*   JWT Decode

### How to Run

1.  Navigate to the `DigitalBankingFront` directory.
2.  Install the dependencies using npm:

    ```bash
    npm install
    ```

3.  Run the application using the following command:

    ```bash
    ng serve
    ```

## Features

*   Customer management (CRUD)
*   Bank account management (CRUD)
*   Fund transfers between accounts
*   View account transaction history
*   AI-powered chatbot for assistance
*   Telegram bot integration
*   Secure authentication with JWT

## Architecture

The application follows a classic client-server architecture. The Angular frontend communicates with the Spring Boot backend via a RESTful API. The backend handles all business logic and data persistence.
