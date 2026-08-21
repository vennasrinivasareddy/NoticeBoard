# Notice Board Management System

Academic project for Module 13: **Notice Board**.

## Technology Stack
- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA / Hibernate
- Thymeleaf
- MySQL
- HTML5, CSS3, Bootstrap 5
- Maven

## Main Features

### Student/User
- Register and login
- View active notices
- Search notices
- Filter by category
- View full notice details
- See priority, author, published date and expiry date

### Admin
- Admin login
- Dashboard with notice statistics
- Create notice
- Update notice
- Delete notice
- Pin/unpin important notices
- Publish/unpublish notices
- Search and filter notices

## Database
Database name:
`notice_board_db`

Create it in MySQL:

```sql
CREATE DATABASE notice_board_db;
```

Then update:
`src/main/resources/application.properties`

## Default Admin
The application automatically creates an admin account if no admin exists:

- Username: `admin`
- Password: `admin123`

Change the password after the first login in a real deployment.

## Run

1. Install Java 17 and MySQL.
2. Create `notice_board_db`.
3. Check database username/password in `application.properties`.
4. Open the project in IntelliJ IDEA / Eclipse / VS Code.
5. Run:

```bash
mvn spring-boot:run
```

Or:

```bash
mvn clean package
java -jar target/notice-board-1.0.0.jar
```

Open:
`http://localhost:8080`

## Academic Viva Topics
1. What is Spring Boot?
2. Why Spring MVC?
3. What is JPA?
4. What is ORM?
5. What is Thymeleaf?
6. What is dependency injection?
7. How does login/session work?
8. How are notices stored in MySQL?
9. Difference between GET and POST.
10. What is CRUD?
11. What is the role of Repository, Service and Controller?
12. Why use BCrypt for passwords?
