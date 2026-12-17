# Job Application Management System

## Project Overview

The Job Application Management System is a web-based application developed using Java and Spring Boot. It allows applicants to browse active job openings, apply for jobs, and track their application status. Administrators can manage applications and approve or reject them.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA / Hibernate
- Spring Security
- MySQL
- Maven
- HTML
- CSS
- JavaScript
- REST APIs

## Main Features

### Applicant Features
- Applicant registration and login.
- View available active jobs.
- Search/filter jobs by location and category.
- Apply for a job.
- Prevent duplicate applications for the same job using the same applicant email.
- View personal job applications.
- Track application status: PENDING, APPROVED, REJECTED.

### Admin Features
- Admin login.
- View all job applications.
- Filter applications by status.
- View applicant name, email, job title and application date.
- Approve or reject applications.
- Update application status.

### Security
- Spring Security authentication.
- Password encryption using BCrypt.
- Role-based access control.
- ADMIN and APPLICANT roles.
- Applicants can access their own applications.
- Admin can access and manage all applications.

## Project Structure

```text
src/main/java/com/spb/
    controller/
    service/
    repository/
    entity/
    dto/
    config/
    exception/

src/main/resources/
    static/
        css/
        js/
        index.html
        apply.html
        login.html
        register.html
        admin.html
    application.properties
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE job_management;
```

Configure `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/job_management
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

Replace `YOUR_MYSQL_PASSWORD` with your MySQL password.

## How to Run the Project

1. Start MySQL.
2. Open the project in IntelliJ IDEA.
3. Configure the database credentials.
4. Reload the Maven project.
5. Run `JobApplicationManagementApplication.java`.
6. Open the application in your browser.

Application URL:

```text
http://localhost:8080
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/jobs` | Get active jobs |
| POST | `/api/applications` | Submit a job application |
| GET | `/api/applications` | Admin: view all applications |
| GET | `/api/applications/my` | Applicant: view own applications |
| PUT | `/api/applications/{id}/status` | Admin: update application status |
| POST | `/api/auth/register` | Register applicant |
| GET | `/api/auth/me` | Get logged-in user details |

## Application Status

- PENDING: Application submitted and waiting for review.
- APPROVED: Application approved by admin.
- REJECTED: Application rejected by admin.

## User Roles

**ADMIN**
- View all applications.
- Review applications.
- Approve or reject applications.

**APPLICANT**
- Browse jobs.
- Submit applications.
- View personal application history and status.


## Developer

Java Full Stack Development Project

**Project:** Job Application Management System