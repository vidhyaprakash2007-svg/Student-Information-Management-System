# Student Information System
**Internship task:** JV-ED-003  
**Organization shown in task brief:** Data Alcott Systems  
**Stack:** Java 21, Spring Boot, Spring Data JPA/Hibernate, MySQL, Thymeleaf, HTML/CSS

## Current working scope
- Student registration with validation
- Student directory/list
- Edit student details
- Delete student record
- MySQL persistence
- Responsive web interface

This is the first functional milestone, not the entire advanced checklist in the internship brief. Authentication, roles, teacher/class management, enrollment, attendance, grades, report cards, parent portal, tests, and deployment should be added and verified as subsequent milestones.

## Requirements
- JDK 21
- Maven 3.9+ (or use the included Maven wrapper if added later)
- MySQL 8+

## Database setup
Create the database in MySQL:
```sql
CREATE DATABASE student_info_db;
```
Set environment variables before running:
```bash
export DB_URL='jdbc:mysql://localhost:3306/student_info_db'
export DB_USERNAME='root'
export DB_PASSWORD='your_actual_password'
```
Do not commit real database passwords to GitHub.

## Run
```bash
mvn spring-boot:run
```
Open `http://localhost:8080`.

## Main routes
- `GET /students` — student list
- `GET /students/new` — registration form
- `POST /students` — save a student
- `GET /students/{id}/edit` — edit form
- `POST /students/{id}/edit` — update
- `POST /students/{id}/delete` — delete

## Project structure
```text
src/main/java/com/studentinfo/
  StudentInfoApplication.java
  controller/StudentController.java
  model/Student.java
  repository/StudentRepository.java
src/main/resources/
  application.properties
  templates/students/list.html
  templates/students/form.html
  static/css/style.css
```

## Task reference
https://www.freeinternships.in/java-full-stack-internship/remote-java-full-stack-internship-student-information-system-jv-ed-003.php
