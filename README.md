# Student Mark Management System

A beginner-friendly Spring Boot REST API with a Bootstrap, HTML, CSS and JavaScript frontend.

## Technologies

- Java 21
- Spring Boot 3.5.7
- Spring Web (REST API)
- Spring Data JPA
- MySQL
- HTML, CSS, Bootstrap 5 and JavaScript
- Maven

## 1. Requirements

Install these before running the project:

1. JDK 21 (not only a JRE).
2. MySQL Server and preferably MySQL Workbench.
3. Eclipse IDE for Enterprise Java and Web Developers, or another Java IDE.
4. Internet access the first time Maven downloads project dependencies.

Spring Tools 4 in Eclipse is helpful, but the project can also be imported as an existing Maven project.

## 2. Create the database

1. Open MySQL Workbench.
2. Connect to your local MySQL server.
3. Open `database/student_marks.sql`.
4. Execute the script.

The database is named `student_marks_db`.

## 3. Set your MySQL password

Open:

`src/main/resources/application.properties`

The default username is `root` and the default password is blank.

Change this line if your MySQL root account has a password:

`spring.datasource.password=YOUR_MYSQL_PASSWORD`

Alternatively, set environment variables `DB_USERNAME` and `DB_PASSWORD`. The project uses environment-variable defaults in `application.properties`.

## 4. Import into Eclipse

1. Extract the ZIP file.
2. Open Eclipse.
3. Select **File -> Import**.
4. Select **Maven -> Existing Maven Projects**.
5. Browse to the extracted `StudentMarkManagementSystem` folder.
6. Select the project and click **Finish**.
7. Wait for Maven to download dependencies.
8. If needed, right-click the project -> **Maven -> Update Project**.

## 5. Run the application

Find:

`src/main/java/com/example/studentmarks/StudentMarkManagementApplication.java`

Right-click it -> **Run As -> Java Application** (or **Spring Boot App** if Spring Tools is installed).

The server starts at:

`http://localhost:8080`

Open the frontend:

`http://localhost:8080/`

The first run may take a little time while Maven downloads dependencies.

## 6. REST API endpoints

| Operation | Method | URL |
|---|---|---|
| Add record | POST | `/api/v1/marks` |
| Display all | GET | `/api/v1/marks` |
| Get by ID | GET | `/api/v1/marks/{studentId}` |
| Update | PUT | `/api/v1/marks/{studentId}` |
| Delete | DELETE | `/api/v1/marks/{studentId}` |
| Threshold report | GET | `/api/v1/marks/reports/threshold?minMarks=40` |
| Subject report | GET | `/api/v1/marks/reports/subject?subject=Java` |
| Top scorers | GET | `/api/v1/marks/reports/top?limit=5` |

### Example JSON request

Use this body for POST `/api/v1/marks`:

```json
{
  "studentName": "Asha Rao",
  "subject": "Java",
  "marks": 86,
  "examDate": "2026-11-20"
}
```

Do not send `studentID` when creating a record. MySQL generates it automatically.

## 7. Validation rules

- Student name is required and maximum 100 characters.
- Subject is required, cannot be blank, and maximum 50 characters.
- Marks must be from 0 to 100.
- Exam date is required.
- Report `minMarks` must be from 0 to 100.
- Report `limit` must be from 1 to 100.
- If a record ID does not exist, the API returns HTTP 404.
- Invalid input returns HTTP 400.

## 8. Four-layer project structure

- **Presentation layer:** `controller` – REST endpoints and error handling.
- **Business layer:** `service` – validations, CRUD processing and top-scorer logic.
- **Persistence layer:** `repository` – Spring Data JPA database queries.
- **Database layer:** `entity` and MySQL `StudentMarks` table.

The `dto` package contains the request/response object used by the API.

## 9. Important note about the Top-N repository method

The requirement describes `findTopNByOrderByMarksDesc(Pageable pageable)`. Spring Data derived query names use a fixed number after `Top` (for example, `findTop5By...`); `N` is not a dynamic placeholder.

This project uses:

`findByOrderByMarksDesc(Pageable pageable)`

and calls it with:

`PageRequest.of(0, limit)`

This is the correct way to make the number of top records dynamic while following the requested Pageable approach.

## 10. Frontend note

The HTML page is served by Spring Boot from `src/main/resources/static`. Bootstrap is loaded from a CDN, so an internet connection is needed for Bootstrap styling. The frontend calls the REST API using JavaScript `fetch()`.

## 11. Troubleshooting

- **Access denied for MySQL:** check the username and password in `application.properties`.
- **Communications link failure:** make sure MySQL Server is running.
- **Port 8080 already in use:** stop the other application using port 8080, or change `server.port` in `application.properties`.
- **Maven dependencies not loading:** check internet access, then right-click project -> Maven -> Update Project.
- **Wrong Java version:** configure Eclipse to use JDK 21 under **Window -> Preferences -> Java -> Installed JREs**.
