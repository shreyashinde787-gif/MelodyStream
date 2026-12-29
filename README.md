# MelodyStream – Music Library Management System

MelodyStream is a Java Swing and MySQL-based music library management application demonstrating relational database design, SQL programming, and JDBC integration.

## Technologies Used
- Java
- Java Swing
- MySQL
- JDBC
- MySQL Connector/J

## Features
- Manage music library data through a Java Swing interface.
- Search and display songs.
- Perform database operations using JDBC.
- Organise songs, artists, albums, playlists, and subscription plans.
- Maintain data integrity using primary keys, foreign keys, and constraints.

## Database Design

The database consists of seven tables:
1. SUBSCRIPTION_PLAN
2. USER
3. PLAYLIST
4. ARTIST
5. ALBUM
6. SONGS
7. PLAYLIST_SONG

## SQL Concepts Implemented
- DDL and DML operations
- Primary keys, foreign keys, and integrity constraints
- INSERT, UPDATE, and DELETE
- Filtering, sorting, and aggregate functions
- GROUP BY and HAVING
- INNER JOIN and LEFT JOIN
- Subqueries
- 2 stored procedures
- 2 user-defined functions
- 2 triggers

## Project Structure
```text
MelodyStream/
├── database/
│   ├── melodystream.sql
│   └── melodystream.txt
├── .gitignore
├── DBConnection.java
├── ConnectionTest.java
├── MelodyStreamGUI.java
└── README.md
```

## Prerequisites
- JDK
- MySQL Server
- MySQL Connector/J

## Setup Instructions

### 1. Database Setup
Open MySQL Workbench and execute `database/melodystream.sql` on a fresh MySQL setup.

The script creates the database, tables, sample records, and database objects. Do not run it over an existing populated MelodyStream database.

### 2. Configure Database Credentials
The application reads the MySQL password from the `MELODY_DB_PASSWORD` environment variable.

Set this variable locally before running the application. Never commit your actual password.

### 3. Configure JDBC
Download MySQL Connector/J and note the location of its JAR file.

### 4. Compile Java Files
From the project directory, run these PowerShell commands, replacing the JAR path with your local path:

```powershell
$connector = "path\to\mysql-connector-j.jar"
javac -cp ".;$connector" DBConnection.java ConnectionTest.java MelodyStreamGUI.java
```

### 5. Test the Connection
```powershell
java -cp ".;$connector" ConnectionTest
```

### 6. Run the Application
```powershell
java -cp ".;$connector" MelodyStreamGUI
```

## My Contribution

I personally worked on the database implementation, including:
- Designing and creating the relational database schema.
- Defining tables, primary keys, foreign keys, and constraints.
- Writing SQL queries using joins, subqueries, and aggregate functions.
- Implementing stored procedures and user-defined functions.
- Creating triggers for database validation and automatic operations.
- Inserting and manipulating sample records to test database functionality.

## Learning Outcomes

Practical experience with relational database design, SQL programming, data integrity, and integrating Java applications with MySQL using JDBC.