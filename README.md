# HRMS - Human Resource Management System (Spring Boot)
# HireHub 🚧

## 📌 Overview
HireHub (HRMS - Human Resource Management System) is a **Java 17 + Spring Boot** learning project.  
It started as a simple HRMS skeleton project and is being gradually evolved into a more complete **Recruitment & Talent Management platform**.

---

## ▶️ How to Run
1. Import the project into **IntelliJ IDEA** as a Maven project.
2. Run the main class:  
src/main/java/com/example/hrms/HrmsApplication.java
3. Open the **H2 Database Console**:  
[http://localhost:8080/h2-console](http://localhost:8080/h2-console)  
- JDBC URL: `jdbc:h2:mem:hrmsdb`  
- User: `sa`  
- Password: *(leave empty)*  

---

## ✅ Current Modules
- **Candidate** – register & list candidates
- **Employer** – register & list employers
- **City** – manage cities
- **Job Position** – manage job roles
- **Job Advertisement** – create & list job ads
- **Job Application** – apply to job ads

---

## ⚙️ Architecture & Features
- REST API with Spring Boot 3  
- **DTOs & Request objects** for clean data transfer  
- **Validation** using Jakarta annotations  
- **Global Exception Handling** with `@ControllerAdvice`  
- **Core Result Wrappers** (`Result`, `DataResult`, `SuccessResult`, `ErrorResult`)  
- **H2 in-memory DB** (can switch to PostgreSQL for persistence)  
- **Lombok** for reducing boilerplate (⚠️ enable annotation processing in IntelliJ)  

---

## 🚀 Future Improvements (WIP)
- 🔑 Authentication & Authorization (JWT login)  
- 💾 PostgreSQL integration for persistence  
- 🔍 Advanced job filtering (city, salary, position, etc.)  
- 🛠 Admin dashboard APIs  
- 🌐 React/Angular frontend integration  

---

## 📌 Status
🚧 **Work in Progress** – This project is still in development.  
It serves as both a **learning project** and a **skeleton** for future HR / Recruitment platforms.

---

👨‍💻 Built while learning **Spring Boot** 🚀
