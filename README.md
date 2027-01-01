# Student Management System — Spring Boot

A RESTful backend application developed using Java and Spring Boot to manage student records through REST APIs with MySQL database integration.

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Jakarta Validation
- Postman

## Features

- Add new students
- Retrieve all students
- Find a student by ID
- Update student details
- Delete students
- Student data validation
- Global exception handling
- Database integration using Spring Data JPA

## Student Entity

| Field | Data Type | Description |
|---|---|---|
| id | Integer | Auto-generated primary key |
| name | String | Student name |
| age | Integer | Student age |
| marks | Integer | Student marks |
| email | String | Unique email address |

## API Endpoints

Base URL: `http://localhost:8080/student`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/student` | Retrieve all students |
| GET | `/student/{id}` | Retrieve student by ID |
| POST | `/student` | Add a new student |
| PUT | `/student/{id}` | Update student details |
| DELETE | `/student/{id}` | Delete a student |

## Sample API Request

### Add Student

**POST** `/student`

Request Body:

```json
{
  "name": "Ravi",
  "age": 22,
  "marks": 90,
  "email": "ravi@gmail.com"
}
```

**Note:** The `id` field is generated automatically by MySQL using `AUTO_INCREMENT`, so it is not included in the request body.

## Database Configuration

1. Create a MySQL database using the name configured in `application.properties`.
2. Configure the MySQL URL, username, and password.
3. Ensure the MySQL server is running before starting the application.

The application uses the `student` table for storing student records.

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/PavithraBL/SpringBoot-Student-Management-System.git
   ```

2. Open the project folder.

3. Configure your MySQL database connection in `application.properties`.

4. Run the application on Windows:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

5. The application will start at:

   `http://localhost:8080`

## API Testing

REST API endpoints were tested using Postman.

## Project Status

Completed.

This project was developed to practice Java backend development, Spring Boot, REST API development, database integration, validation, and exception handling.