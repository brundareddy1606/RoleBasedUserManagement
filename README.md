Role-Based User Management & Access Control

Project Overview

The Role-Based User Management & Access Control System is a Java-based application developed as part of the CodeNova Java Programming Internship – Batch 02.

This project provides secure user registration, authentication, password hashing, and role-based access control.

It uses Object-Oriented Programming concepts and Java security libraries to manage users with different access permissions.

Features

- User registration.
- Secure user login.
- Password complexity validation.
- Password hashing using PBKDF2 with HMAC-SHA256.
- Unique salt generation for every user.
- Admin and User roles.
- Role-based access control.
- Admin-only user management.
- View registered users.
- Create new user accounts as Admin.
- Store user information using CSV files.
- Passwords are never stored in plaintext.

Technologies Used

- Java
- Object-Oriented Programming
- Java Collections Framework
- Java Security API
- PBKDF2WithHmacSHA256
- SecureRandom
- File Handling
- CSV Data Storage
- Visual Studio Code

Project Structure

RoleBasedUserManagement/
│
├── data/
│   └── users.csv
│
├── out/
│
├── src/
│   ├── model/
│   │   ├── Role.java
│   │   └── User.java
│   │
│   ├── repository/
│   │   └── UserRepository.java
│   │
│   ├── service/
│   │   └── AuthService.java
│   │
│   ├── security/
│   │   └── PasswordUtil.java
│   │
│   ├── ui/
│   │   └── AuthUI.java
│   │
│   └── Main.java
│
└── README.md

Class Description

1. Role.java

Defines the available user roles:

- ADMIN
- USER

2. User.java

Stores user information such as username, password salt, password hash, and assigned role.

3. PasswordUtil.java

Handles password validation, secure salt generation, password hashing, and password verification.

4. UserRepository.java

Handles saving and retrieving user information using CSV file storage.

5. AuthService.java

Manages user registration, login authentication, duplicate username checking, and role-based authorization.

6. AuthUI.java

Provides the console-based user interface for registration, login, Admin dashboard, and User dashboard.

7. Main.java

The starting point of the application.

Security Features

Password Validation

Passwords must satisfy the following requirements:

- Minimum 8 characters.
- At least one digit.
- At least one special character.

Password Hashing

The application uses PBKDF2WithHmacSHA256 for password hashing.

Each user receives a randomly generated salt using SecureRandom.

The application stores the salt and password hash instead of the original password.

Role-Based Access Control

The application supports two roles:

ADMIN

- View all registered users.
- Create new user accounts.
- Assign ADMIN or USER roles.

USER

- View personal profile.
- Access the User dashboard.

The first registered account automatically receives the ADMIN role. Subsequent public registrations receive the USER role.

How to Run the Project

Step 1: Install Java

Install JDK 11 or later.

Step 2: Open the Project

Open the RoleBasedUserManagement folder in Visual Studio Code.

Step 3: Compile the Project

Open the terminal and execute:

javac -d out src/Main.java src/model/*.java src/repository/*.java src/service/*.java src/security/*.java src/ui/*.java

Step 4: Run the Application

java -cp out Main

Application Menu

1. Register
2. Login
3. Exit

Testing

The application can be tested using the following scenarios:

1. Register the first user and verify ADMIN role assignment.
2. Register another user and verify USER role assignment.
3. Login using valid credentials.
4. Test login using incorrect credentials.
5. Verify password complexity validation.
6. Login as Admin and view registered users.
7. Create a new user account as Admin.
8. Login as a normal User and verify restricted access.

Learning Outcomes

- Understanding authentication and authorization.
- Implementing role-based access control.
- Learning secure password hashing.
- Using Java security libraries.
- Working with file handling and CSV storage.
- Applying Object-Oriented Programming concepts.
- Understanding user permissions and access restrictions.

Internship Details

Program: CodeNova Java Programming Internship

Batch: 02

Task: Task 4 – Role-Based User Management & Access Control

Developed by: Brunda VS

Email: brundareddy1606@gmail.com

---

Developed as part of the CodeNova Java Programming Internship – Batch 02.