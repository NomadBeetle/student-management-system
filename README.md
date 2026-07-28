# Student Management System (Console)

A Java console application that interacts with a MySQL database using JDBC (Java Database Connectivity) to manage student records.

## Features
- **Add Student**: Insert student details into the database.
- **View Students**: Fetch and display all active student records.
- **Delete Student**: Remove a student record by their unique ID.
- **Data Persistence**: Uses MySQL so records remain saved across program restarts.
- **SQL Injection Safe**: Implements `PreparedStatement` parameterized queries.

## Tech Stack
- **Language**: Java (JDK 8+)
- **Database**: MySQL Server
- **Database Driver**: MySQL Connector/J

## Database Setup

1. Open **MySQL Workbench** or MySQL CLI.
2. Run the following script to set up the schema and table:

```sql
CREATE DATABASE school_db;
USE school_db;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL
);
```

## How to Run

1. Clone the repository:
   ```bash
   git clone [https://github.com/YOUR_USERNAME/student-management-system.git](https://github.com/YOUR_USERNAME/student-management-system.git)
   ```
2. Make sure your MySQL server is running on `localhost:3006`.
3. Update the database password inside `JDBC.java` to match your local MySQL setup.
4. Add the `mysql-connector-j.jar` file to your classpath.
5. Compile and run:
   ```bash
   javac JDBC.java
   java JDBC
   ```