#  Student Management System V2

A Java console-based CRUD application integrated with a MySQL database using JDBC (Java Database Connectivity). The application allows users to manage student academic records efficiently through a simple command-line interface.

---

##  Features

-  **Add Student**
  - Store complete student records including ID, Name, Email, Semester, and CGPA.

-  **View All Students**
  - Retrieve and display all student records in a clean tabular format.

-  **Update Student**
  - Modify existing student details using safe parameterized SQL queries.

-  **Delete Student**
  - Remove student records permanently using their unique ID.

-  **Search Students**
  - Search by:
    - Student ID
    - Student Name (supports partial matches using SQL `LIKE`)

-  **Persistent Storage**
  - Data is stored in a MySQL database and remains available after restarting the application.

-  **Secure Database Operations**
  - Uses `PreparedStatement` to prevent SQL Injection.
  - Uses `try-with-resources` for automatic resource management and leak-free database connections.

---

## Tech Stack

| Technology | Version |
|------------|---------|
| Java | JDK 8+ |
| Database | MySQL 8.0+ |
| Connectivity | JDBC |
| Driver | MySQL Connector/J |

---

## Database Setup

Open **MySQL Workbench** or your preferred MySQL client and execute the following SQL script:

```sql
CREATE DATABASE IF NOT EXISTS school_db;
USE school_db;

DROP TABLE IF EXISTS students;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    semester INT NOT NULL,
    cgpa DECIMAL(3,2) NOT NULL
);
```

---

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/NomadBeetle/student-management-system.git
```

### 2. Open the Project

Import the project into your preferred Java IDE (IntelliJ IDEA, Eclipse, VS Code, etc.).

### 3. Configure MySQL

Ensure your MySQL server is running on:

```
localhost:3306
```

Open `SMS.java` and update the database password:

```java
private static final String PASSWORD = "your_password";
```

### 4. Add JDBC Driver

Download **MySQL Connector/J** and add the JAR file to your project's classpath/referenced libraries.

### 5. Compile & Run

```bash
javac SMS.java
java SMS
```

---

## Application Flow

```
Main Menu
│
├── Add Student
├── View Students
├── Update Student
├── Delete Student
├── Search Student
└── Exit
```

---

## Concepts Demonstrated

- JDBC Connectivity
- CRUD Operations
- Prepared Statements
- SQL Queries
- Exception Handling
- try-with-resources
- Java Collections
- MySQL Integration
- Console-based Menu System

---

## Project Structure

```
Student-Management-System/
│
├── SMS.java
├── README.md
└── mysql-connector-j.jar (external dependency)
```

---

## Future Improvements

- Login & Authentication
- GPA Calculator
- Course Management
- Attendance Tracking
- Export Records to CSV/PDF
- GUI using JavaFX or Swing
- Maven/Gradle Dependency Management
- Dockerized MySQL Setup

---

## Author

**Azaan Ahmed**

GitHub: https://github.com/NomadBeetle
