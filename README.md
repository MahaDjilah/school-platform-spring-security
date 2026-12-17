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

## Installation and Setup

Follow these steps to run the project locally.

### Prerequisites

Make sure you have installed:

- Java 17 or later
- Maven (or use the included Maven Wrapper)
- XAMPP
- MySQL

### 1. Start MySQL using XAMPP

1. Open the XAMPP Control Panel.
2. Start the MySQL service.
3. Make sure MySQL is running on port `3307`.

### 2. Create the Database

1. Open your browser and go to `http://localhost/phpmyadmin`.
2. Create a new database named `securityDb`.

### 3. Configure the Database

Check `src/main/resources/application.properties` and make sure the database configuration matches your local MySQL settings.

### 4. Run the Application

Open a terminal in the project directory and execute:

**Windows:**
```bash
.\mvnw.cmd spring-boot:run
```

Alternatively, you can run the project directly from your IDE.

### 5. Access the Application

Once the application has started, open your browser and visit:

`http://localhost:8080`

### 6. Create an Account

Use the registration form to create a new account with the USER role. Other roles (ADMIN, TEACHER, and STUDENT) are managed separately.


## Demonstrating Role-Based Access Control

This project demonstrates how Spring Security restricts access to application resources based on user roles.

For demonstration purposes, some navigation links remain visible even when a user does not have permission to access the corresponding pages.

For example, when logged in with the **USER** role:
- Home and About Us are accessible.
- Courses and Contact Us remain visible in the navigation bar, but attempting to access them results in a default Spring Boot **403 Forbidden (Whitelabel Error Page)**.

This behavior is intentional and demonstrates that access control is enforced on the server side, not just through the user interface.

### Note on Real-World Applications

In a real-world application, the user interface would be more refined.

Navigation links and features that are not authorized for a particular role would be hidden from the user's interface.

For example, a USER would only see Home and About Us in the navigation bar, while Courses and Contact Us would not be displayed.

However, backend authorization would still be enforced to prevent unauthorized access, even if someone manually enters a restricted URL.


## Project Purpose

This project was developed as part of an academic assignment to practice Spring Boot development and understand how security mechanisms can protect web applications and control access to resources.
