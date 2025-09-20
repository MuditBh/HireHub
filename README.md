# HRMS - Human Resource Management System (Spring Boot)

This is a learning/full-skeleton HRMS project built with Java 17 and Spring Boot.

## How to run

1. Import the project into IntelliJ as a Maven project.
2. Run `HrmsApplication` (src/main/java/com/example/hrms/HrmsApplication.java).
3. H2 console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:hrmsdb)

## Modules included

- Candidate, Employer, City, JobPosition, JobAdvertisement, JobApplication
- DTOs, Requests, Validation, Global Exception Handler, Core Result wrapper classes

## Notes

- Uses H2 in-memory DB. To persist, switch to PostgreSQL and update application.properties.
- Lombok is used; enable annotation processing in IntelliJ preferences.
