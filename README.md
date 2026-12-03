# Student Mark Management System

**Live Project:** https://student-mark-management-system-production.up.railway.app/

A web-based Student Mark Management System developed using Java, Spring Boot, REST API, MySQL, HTML, CSS, Bootstrap, and JavaScript. The application allows users to add, view, update, delete, and search student examination records through a simple and user-friendly interface. It also provides reports based on minimum marks, subjects, and top-performing students.

## Features

- Add new student mark records.
- Manually enter Student ID and Student Name.
- Automatically generate database Mark ID.
- View all student records.
- Search records using minimum marks.
- Search records by subject.
- Generate top scorers reports.
- Update existing student details and marks.
- Delete student records.
- Select subjects from a predefined dropdown list.
- Validate student names and input fields.
- Restrict marks to the range of 0–100.
- Prevent duplicate records for the same Student ID, Subject, and Exam Date.
- Clear search filters when displaying all records.
- Responsive and user-friendly interface.


## Project Structure

The project is organized into frontend, backend, and database components following a layered architecture.

```text
StudentMarkManagementSystem/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/studentmarks/
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── MarkController.java
│   │   │       │
│   │   │       ├── dto/
│   │   │       │   └── StudentMarkDTO.java
│   │   │       │
│   │   │       ├── entity/
│   │   │       │   └── StudentMark.java
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   └── MarkRepository.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   ├── MarkService.java
│   │   │       │   └── MarkServiceImpl.java
│   │   │       │
│   │   │       └── StudentMarkManagementApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   └── style.css
│   │       │   │
│   │       │   ├── js/
│   │       │   │   └── app.js
│   │       │   │
│   │       │   └── index.html
│   │       │
│   │       └── application.properties
│   │
│   └── test/
│
├── database/
│   └── student_marks.sql
│
├── screenshots/
│
├── pom.xml
│
├── mvnw
├── mvnw.cmd
│
├── .gitignore
│
└── README.md
```

### Folder Description

| Folder / File | Description |
|---|---|
| `controller/` | Handles REST API requests. |
| `dto/` | Contains data transfer objects and validation rules. |
| `entity/` | Defines the Student Mark database entity. |
| `repository/` | Handles database operations using Spring Data JPA. |
| `service/` | Contains business logic and application operations. |
| `static/css/` | Contains frontend styling. |
| `static/js/` | Handles frontend interactions and API communication. |
| `static/index.html` | Main user interface. |
| `application.properties` | Contains application and database configuration. |
| `database/` | Contains SQL database scripts. |
| `screenshots/` | Contains application and API testing screenshots. |
| `pom.xml` | Manages Maven dependencies and project configuration. |



## Technologies Used

**Frontend**
- HTML5
- CSS3
- Bootstrap 5
- JavaScript
- Fetch API

**Backend**
- Java
- Spring Boot 3.5.7
- Spring Data JPA
- Hibernate
- REST API

**Database**
- MySQL

**Tools**
- Eclipse IDE
- MySQL Workbench
- Postman
- Git and GitHub

## Project Architecture

The project follows a layered architecture:

1. **Controller Layer:** Handles HTTP requests and REST API endpoints.
2. **Service Layer:** Contains business logic, validation, and student mark management operations.
3. **Repository Layer:** Communicates with the MySQL database using Spring Data JPA.
4. **Entity Layer:** Represents the student marks database table.
5. **DTO Layer:** Transfers and validates student mark data between frontend and backend.
6. **Frontend Layer:** Provides the user interface using HTML, CSS, Bootstrap, and JavaScript.

## REST API Endpoints

**Base URL:**

```text
http://localhost:8080/api/v1/marks
```

| Operation | HTTP Method | Endpoint |
|---|---|---|
| Add Student Record | POST | `/` |
| Get All Student Records | GET | `/` |
| Get Student Record by ID | GET | `/{id}` |
| Update Student Record | PUT | `/{id}` |
| Delete Student Record | DELETE | `/{id}` |
| Search by Minimum Marks | GET | As configured in MarkController |
| Search by Subject | GET | As configured in MarkController |
| Get Top Scorers | GET | As configured in MarkController |

## Database Configuration

The application uses MySQL as its relational database.

**Database Name:** `student_marks_db`

To configure the database locally:

1. Install MySQL Server.
2. Open MySQL Workbench.
3. Create the database:

```sql
CREATE DATABASE student_marks_db;
```

4. Configure the database connection in `application.properties` using your local MySQL credentials.
5. Run the Spring Boot application.

**Note:** Do not commit actual database passwords or other sensitive credentials to GitHub.

## How to Run the Project Locally

### Prerequisites

- Java JDK 17 or later
- Maven
- MySQL Server
- Eclipse IDE / Spring Tools Suite

### Steps

1. Clone the project repository.
2. Open the project in Eclipse or Spring Tools Suite.
3. Create the MySQL database:

```sql
CREATE DATABASE student_marks_db;
```

4. Configure your local MySQL database connection in `application.properties`.
5. Run the main Spring Boot application.
6. Open the application in your browser:

```text
http://localhost:8080/
```

## Screenshots

### Application User Interface

#### 1. Dashboard

![Dashboard](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/dashboard.png)

#### 2. Add Student

![Add Student](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/add%20student.png)

#### 3. Search by Top Score

![Search Top Score](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/seacrh%20by%20top%20score.png)

#### 4. Search by Minimum Marks

![Search by Marks](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/search%20by%20marks.png)

#### 5. Search by Subject

![Search by Subject](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/search%20by%20subjeect.png)

#### 6. Edit Student Details

![Edit Student](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/edit.png)

### REST API Testing – Postman

#### 1. Display Student Details

![Display Students](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/display%20students.png)

#### 2. Delete Student

![Delete Student](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/delete%20student.png)

#### 3. Subject-wise Report

![Subject Wise Report](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/Subject-wise%20Report.png)

#### 4. Top Scorers Report

![Top Scorers Report](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/Top%20Scorers%20Report.png)

#### 5. Add Student – POST

![Add Student Endpoint](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/add%20student%20%20endpoint.png)

#### 6. Update Student Details – PUT

![Modify Student Details](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/edit%20stud%20detail.png)

#### 7. Minimum Marks Report

![Minimum Marks Report](https://github.com/vighneshpoojary/Student-Mark-Management-System/blob/main/Minimum%20Marks.png)

## Deployment

The application is deployed using **Railway**.

- **Live Application:** https://student-mark-management-system-production.up.railway.app/
- **Backend:** Spring Boot
- **Database:** MySQL

## Author

**Vighnesh Poojary**

- GitHub Profile: https://github.com/vighneshpoojary

---

*This project was developed as an academic mini project to demonstrate full-stack web development, REST API development, database integration, CRUD operations, data validation, and report generation using Spring Boot and MySQL.*
