# Student Management System V2 (Console + MySQL)

A Java console-based CRUD application integrated with a MySQL database via JDBC (Java Database Connectivity) to manage complete student academic profiles.

## Features
- **Add Student**: Insert full academic records (ID, Name, Email, Semester, CGPA).
- **View All Students**: Retrieve and format all active student records from MySQL.
- **Update Student**: Modify existing student records safely using parameterized `UPDATE` queries.
- **Delete Student**: Remove student records permanently by their unique ID.
- **Flexible Search**: Search for students by **ID** or **Name** (supports partial/wildcard matching).
- **Data Persistence**: Records are saved in a relational database and persist across restarts.
- **Security & Safety**: Built with `PreparedStatement` to prevent SQL injection and `try-with-resources` to eliminate connection leaks.

## Tech Stack
- **Language**: Java (JDK 8+)
- **Database**: MySQL Server 8.0+
- **Driver**: MySQL Connector/J

## Database Schema & Setup

1. Open **MySQL Workbench** or your MySQL Command Line Client.
2. Run the following SQL script to initialize the `school_db` database and `students` table:

```sql
CREATE DATABASE IF NOT EXISTS school_db;
USE school_db;

DROP TABLE IF EXISTS students;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    semester INT NOT NULL,
    cgpa DECIMAL(3, 2) NOT NULL
);
```

## How to Run

1. Clone the repository:
   ```bash
<<<<<<< HEAD
   git clone [https://github.com/NomadBeetle/student-management-system](https://github.com/NomadBeetle/student-management-system)
=======
   git clone [https://github.com/NomadBeetle/student-management-system.git](https://github.com/NomadBeetle/student-management-system.git)
>>>>>>> 431d70b (upgrade to SMS V2 with full CRUD, search, and updated schema)
   ```
2. Ensure your local MySQL Server is running on `localhost:3306`.
3. Open `SMS.java` and update the `PASSWORD` constant with your local MySQL password.
4. Add the `mysql-connector-j.jar` driver to your project dependencies / referenced libraries.
5. Compile and run:
   ```bash
<<<<<<< HEAD
   javac JDBC.java
   java JDBC
   ```
=======
   javac SMS.java
   java SMS
   ```
>>>>>>> 431d70b (upgrade to SMS V2 with full CRUD, search, and updated schema)
