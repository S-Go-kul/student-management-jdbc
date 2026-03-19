#  Student Management System (JDBC Project)

##  Project Description

This is a simple **Student Management System** developed using **Java, JDBC, and MySQL**.
The application performs basic CRUD (Create, Read, Update, Delete) operations on student data.

---

##  Features

*  Add Student
*  View Students
*  Update Student
*  Delete Student
*  Menu-driven console application

---

##  Technologies Used

* Java
* JDBC (Java Database Connectivity)
* MySQL
* Eclipse IDE

---

##  Project Structure

```
src/
 └── jdbc/
      └── Student_Management.java


---

##  Database Setup

### Step 1: Create Database


CREATE DATABASE studentdb;
USE studentdb;


### Step 2: Create Table


CREATE TABLE student (
    id INT PRIMARY KEY,
    firstname VARCHAR(50),
    lastname VARCHAR(50),
    email VARCHAR(100),
    city VARCHAR(50),
    phone VARCHAR(15),
    dob DATE
);


---

##  How to Run the Project

1. Open project in Eclipse
2. Add MySQL Connector (JDBC Driver)
3. Update database username & password in code
4. Run the Java file

---

## 🖥️ Sample Output


===== Student Management System =====
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Exit


---

##  Screenshots

<img width="842" height="423" alt="image" src="https://github.com/user-attachments/assets/93f4e296-10f4-4357-a31c-81fbad837f5d" />


---

##  Author

* Gokul

---

##  Conclusion

This project demonstrates how to connect Java with MySQL using JDBC and perform CRUD operations. It is useful for beginners to understand database connectivity in Java.

---
