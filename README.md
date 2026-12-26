# Student Management System – Spring Framework

## Project Overview
A console-based Student Management System developed using Java and the Spring Framework (without Spring Boot).

This project demonstrates Spring IoC, Dependency Injection, Spring Beans, Java-based configuration and layered architecture.

## Technologies Used
- Java 11
- Spring Framework 5.3.39
- Maven
- Eclipse IDE
- Java Collections Framework

## Project Architecture

```text
Main.java
    |
    v
StudentService
    |
    v
StudentRepository
    |
    v
InMemoryStudentRepository
    |
    v
ArrayList<Student>
```

## Project Structure

- **model:** Student data model.
- **repository:** Repository interface and in-memory implementation.
- **service:** Business logic and input validation.
- **config:** Spring Java configuration.
- **Main.java:** Application entry point.

## Features

1. Register students.
2. Display all students.
3. Search students by ID.
4. Update student details.
5. Delete student records.
6. Validate student inputs.
7. Handle missing student IDs.

## Spring Framework Concepts

- Inversion of Control (IoC).
- Dependency Injection (DI).
- Spring IoC Container.
- Spring Beans.
- Java-based configuration using `@Configuration` and `@Bean`.
- Component scanning using `@ComponentScan`.
- `@Service` and `@Repository`.
- Constructor Injection.

## Configuration Approaches

**Option A – Java-based Bean Configuration**

Uses `@Configuration` and `@Bean` to explicitly register repository and service beans.

**Option B – Component Scanning**

Uses `@ComponentScan`, `@Repository` and `@Service` to automatically discover and register beans.

## How to Run

1. Clone or download this repository.
2. Import the project into Eclipse as an existing Maven project.
3. Allow Maven to download dependencies.
4. Open `Main.java`.
5. Run it as a Java Application.

## Testing

The application was tested for:
- Student registration.
- Listing all students.
- Searching existing and missing students.
- Updating student details.
- Deleting students.
- Invalid student names, ages and email addresses.

## Note

This project uses an in-memory `ArrayList` for storing student records. Data is not permanently stored after the application closes.

**Project Type:** Spring Framework (Without Spring Boot)