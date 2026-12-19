# AI Invoice Verification System

A Spring Boot application for a City Council AI Invoice
Extraction and Verification project.

## Technologies

- Java 21
- Spring Boot
- Maven
- Apache Tomcat 10.1
- Jenkins
- GitHub

## Current Features

- Application home page
- Application health-check API
- Spring Boot deployment as a WAR file

## Run Locally

Build the project:

    mvn clean test package

Run the application:

    java -jar target/invoice-app.war

Open:

    http://localhost:8080/

Health API:

    http://localhost:8080/api/health

## Future Features

- Invoice PDF upload
- Invoice data extraction
- AI-assisted invoice verification
- Duplicate invoice detection
- Tax and total calculation validation
- Human approval and audit history
