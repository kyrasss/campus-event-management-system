Campus Event Management System
Author: Kyra Sexton Course: CMSC 440 – Full-Stack Web Development University: University of Maryland Global Campus Assignment: Unit 8 Capstone Project
Project Overview
The Campus Event Management System is a full-stack web application developed using Spring Boot. The application allows users to create, retrieve, update, delete, and search for campus events through a RESTful API and a browser-based Thymeleaf interface.
The application implements a layered architecture, relational database persistence, input validation, exception handling, automated testing, and profile-based configuration. It is deployed to Railway using a PostgreSQL database.

Technology Stack
* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* Thymeleaf
* HTML and CSS
* H2 Database (Development)
* PostgreSQL (Production)
* Maven
* JUnit and MockMvc
* Git and GitHub
* Railway
  
Main Features
* Complete RESTful CRUD functionality
* Search for events by location
* Database-generated event IDs
* Browser-based event management interface
* Duplicate event prevention
* Annotation-based and service-level validation
* Global exception handling with structured error responses
* Separate development and production configurations
* Cloud deployment with PostgreSQL
  Application Architecture
  The application follows a layered architecture consisting of a controller layer, service layer, repository layer, and database. The service layer manages business logic and validation, while the repository layer handles database operations through Spring Data JPA.
  REST API Endpoints
  Method	Endpoint	Description
  GET	/api/events	Retrieve all events
  GET	/api/events/{id}	Retrieve an event by ID
  POST	/api/events	Create an event
  PUT	/api/events/{id}	Update an event
  DELETE	/api/events/{id}	Delete an event
  GET	/api/events/location/{location}	Search by location
  Local Run Instructions
1. Clone the GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Load the Maven dependencies.
4. Run the following command:
   ./mvnw spring-boot:run
   The application uses the development profile and an H2 database by default.
   Frontend: http://localhost:8080/events/view
   REST API: http://localhost:8080/api/events
   To build and run the packaged application:
   ./mvnw clean package
   java -jar target/event-api-0.0.1-SNAPSHOT.jar
   Automated Testing
   The application was tested using JUnit, Spring Boot integration testing, and MockMvc.
   Test results:
* Total tests: 15
* Passed: 15
* Failures: 0
* Errors: 0
* Skipped: 0
  All automated tests passed successfully.
  To run the tests:
  ./mvnw clean test
  Production Deployment
  The application is deployed to Railway using the production Spring Boot profile and a PostgreSQL database. Database credentials are configured through environment variables rather than hardcoded in the source code.
  Project Links
  GitHub Repository:https://github.com/kyrasss/campus-event-management-system
  Deployed Application:https://campus-event-management-system-production-ae0bbf3b.up.railway.app/events/view
  Deployed REST API:https://campus-event-management-system-production-ae0bbf3b.up.railway.app/api/events
  Screenshots:
Thymeleaf Interface
REST API Response
Railway Deployment
Automated Test Results

Conclusion
This project demonstrates the integration of backend development, relational database management, frontend development, automated testing, and cloud deployment into a functional full-stack web application.
