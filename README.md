# 🚀 Servlet JDBC JSP Maven Project

## 📌 Overview

This project is a **Java Web Application** built using:

* Servlets
* JSP (Java Server Pages)
* JDBC (MySQL)
* Apache Tomcat Server

It demonstrates how to build a **basic MVC-based web application** where users can:

* Submit data through a form
* Store data in a database
* Retrieve and display data dynamically

---

## 🧠 Concepts Covered

* Servlet Lifecycle
* HTTP Methods (GET, POST)
* Request & Response Handling
* RequestDispatcher (Forwarding)
* Session Management (Basics)
* JDBC Connectivity
* MVC Architecture (Model-View-Controller)

---

## 🛠️ Tech Stack

* Java (JDK 8+)
* Servlets & JSP
* MySQL Database
* Apache Tomcat (v9)
* Maven (Project Build Tool)

---

## 📂 Project Structure

```
src/main/java/
    ├── controller (Servlets)
    ├── dao (Database Logic)
    ├── model (Java Beans)

src/main/webapp/
    ├── HTML/JSP Pages
    ├── WEB-INF/
        └── web.xml
```

---

## ⚙️ Features

### ✅ 1. Add Data (POST)

* User submits form data
* Data is stored in MySQL database

### ✅ 2. Fetch Data (GET)

* Retrieve data using ID
* Display using JSP

### ✅ 3. MVC Pattern

* Controller → Servlet
* Model → Java Class
* View → JSP

---

## 🧪 How to Run

1. Clone the repository:

```
git clone https://github.com/25955A0512/Servlet_JDBC_JSP_Maven_project.git
```

2. Import project into Eclipse as **Maven Project**

3. Configure Tomcat Server

4. Setup MySQL Database:

```sql
CREATE DATABASE su1;

USE su1;

CREATE TABLE techies (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    tech VARCHAR(50)
);
```

5. Update database credentials in DAO:

```java
String username = "root";
String password = "your_password";
```

6. Run the project on Tomcat

7. Open in browser:

```
http://localhost:8080/YourProjectName/
```

---

## ⚠️ Important Notes

* Do NOT upload real database passwords
* Use PreparedStatement to prevent SQL Injection
* Ensure MySQL server is running before testing

---

## 🔐 Future Improvements

* Add Login & Authentication System
* Use Connection Pooling
* Add Validation (Frontend + Backend)
* Implement REST APIs
* Deploy to cloud (Render / AWS)

---

## 👨‍💻 Author

**Laxman**

---

## ⭐ If you like this project

Give it a ⭐ on GitHub!
