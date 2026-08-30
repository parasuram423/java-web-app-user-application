# Java Web User Application

A Java web application built using **Jakarta EE (Servlets)** and **JDBC** for user authentication and management. 
The application interfaces with a MySQL database to execute core CRUD and authentication operations, 
including user registration, sign-in validation, directory listing, password updates, and user deletions.

---

## Tech Stack
* **Language:** Java
* **Web Framework:** Jakarta Servlet API (`GenericServlet`)
* **Database & Driver:** MySQL, JDBC (`DriverManager`, `PreparedStatement`)
* **Frontend:** HTML5

---

## Features
* **User Registration (Sign Up):
       Registers a user by adding their details to the `users` table and linked credentials to the `credentials` table.
* **User Authentication (Sign In):
       Authenticates users via a SQL inner join query matching provided credentials.
* **User Directory:
       Displays an HTML table rendering details of registered users from the database.
* **Password Update:
       Updates stored passwords based on matching User ID and username parameters.
* **Account Deletion:
       Removes user records permanently from the database using their User ID.


---
