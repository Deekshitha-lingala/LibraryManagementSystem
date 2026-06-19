# Library Management System

A Java-based Library Management System developed using JDBC and MySQL. The application implements CRUD operations for managing library records and follows the DAO (Data Access Object) design pattern to ensure clean separation of concerns and maintainable code.

## Features

* Add new books
* View available books
* Update book quantity
* Delete books
* MySQL database integration
* DAO Pattern implementation
* Secure SQL execution using PreparedStatement

## Tech Stack

* Java
* JDBC
* MySQL
* Git & GitHub

## Project Structure

```text
src/
├── main/
│   └── Main.java
├── dao/
│   └── BookDAO.java
└── util/
    └── DBConnection.java
```

## Database Schema

```sql
CREATE DATABASE library;

USE library;

CREATE TABLE books (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255),
    author VARCHAR(255),
    quantity INT
);
```

## Getting Started

1. Start MySQL Server.
2. Create the database and table.
3. Configure database credentials in `DBConnection.java`.
4. Run `Main.java`.

## Key Concepts Demonstrated

* Object-Oriented Programming (OOP)
* JDBC Connectivity
* DAO Design Pattern
* CRUD Operations
* Database Management
* Exception Handling

## Author

**Deekshitha Lingala**
