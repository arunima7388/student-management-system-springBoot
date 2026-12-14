# Student Management System – Spring Boot + MySQL

A beginner-friendly, GitHub-ready Student Management System with an admin panel.

## Features
- Admin login and session-based access control
- Admin dashboard with total, active, inactive and graduated student counts
- Add, edit, view and delete students
- Student joining date
- Student status: Active / Inactive / Graduated
- Search by name, email or course
- Responsive and smooth UI
- Confirmation before delete
- MySQL database support
- Validation for required student fields
- Clean MVC structure using Spring Boot, Thymeleaf, JPA and MySQL

## Default demo login
Username: `admin`
Password: `admin123`

For a real deployment, set environment variables:
`SMS_ADMIN_USERNAME` and `SMS_ADMIN_PASSWORD`.

## MySQL setup
1. Open MySQL Workbench.
2. Run `src/main/resources/schema.sql`.
3. Open `src/main/resources/application.properties`.
4. Replace `YOUR_MYSQL_PASSWORD` with your MySQL password.
5. Run: `mvn spring-boot:run`
6. Open: `http://localhost:8080/admin/login`

## Important
The demo admin login is intentionally simple for a student project. For production, replace it with Spring Security, BCrypt password hashing, CSRF protection and role-based authorization.

## Admin Security

Admin passwords should not be stored as plain text. Configure Spring Security/BCrypt
and create the initial administrator through the application's admin setup or a
BCrypt-generated database value. Do not commit real passwords or BCrypt credentials
to GitHub.
