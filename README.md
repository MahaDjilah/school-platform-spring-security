# School Platform – Spring Security

## About the Project

School Platform is a small web application developed using Spring Boot. The main goal of this project is to demonstrate practical skills in web application security, authentication, and access control.

The platform provides different levels of access depending on the user's role.

## Technologies Used

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- Thymeleaf
- MySQL
- HTML / CSS
- Maven

## Security Features

This project implements several security mechanisms:

- **Form-Based Authentication:** Users log in using a username and password.
- **Password Encryption:** BCrypt is used to hash passwords before storing them in the database.
- **Role-Based Access Control (RBAC):** Access to application pages is restricted according to four roles: ADMIN, TEACHER, STUDENT, and USER.
- **Custom UserDetailsService:** Loads user credentials and authorities from the database during authentication.
- **User Registration:** New users can create an account and are automatically assigned the USER role.
- **Session-Based Authentication:** Spring Security manages authenticated users through HTTP sessions.
- **Access Restrictions:** USER accounts can only access Home and About Us, while unauthorized access to restricted pages results in an HTTP 403 Forbidden error.

## User Roles

| Role | Permissions |
|---|---|
| ADMIN | Full administrative access |
| TEACHER | Course management and authorized pages |
| STUDENT | Access to student pages and courses |
| USER | Home and About Us only |

## Main Features

- Welcome page and login system
- User registration
- Role-based navigation
- Course management
- Contact form
- Admin dashboard and user management

## Project Purpose

This project was developed as part of an academic assignment to practice Spring Boot development and understand how security mechanisms can protect web applications and control access to resources.
