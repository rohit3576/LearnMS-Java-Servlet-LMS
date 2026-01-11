📘 LearnMS – Learning Management System


A full-stack Learning Management System (LMS) built using Java Servlets, JDBC, HTML/CSS/JS, and MySQL — deployed on Apache Tomcat.
LearnMS supports teacher & student roles, online MCQ testing with timers, automatic scoring, session-based authentication, and role-based access control.

🚀 Features
🧑‍🏫 Teacher

Create subjects

Create tests with duration and total marks

Add MCQ questions for tests

View results of students

👩‍🎓 Student

View all available tests

Take timed MCQ tests

Auto-submit when time expires

Instant score calculation

View personal test results

🔐 Auth & Security

Register & login system

Password hashing

Session management

Role-based authorization using Servlet filters

🖥️ Screenshots (recommended to add some!)

(Add screenshots of the UI here to help users visualize the system.)

🧱 Technologies Used
Layer	Technology
Backend	Java Servlets
Frontend	HTML5, CSS3, JavaScript
Server	Apache Tomcat (8.5 or above)
Database	MySQL (via XAMPP)
Tools	NetBeans IDE, phpMyAdmin
Authentication	Session + Servlet Filter
Build	Ant (NetBeans default)
📂 Project Structure
LearnMS-Java-Servlet-LMS/
│
├── Web Pages/
│   ├── index.html
│   ├── login.html
│   ├── register.html
│   ├── teacher-dashboard.html
│   ├── student-dashboard.html
│   ├── create-subject.html
│   ├── create-test.html
│   ├── add-questions.html
│   ├── available-tests.html
│   └── take-test.html
│
├── Source Packages/
│   ├── com.lms.dao
│   ├── com.lms.filter
│   ├── com.lms.model
│   ├── com.lms.servlet
│   └── com.lms.util
│
├── .gitignore
├── README.md
├── LICENSE
└── pom.xml (if added later)

🧠 Database Schema

Database: lms_db

Tables
users
Column	Type	Description
id	INT PK AI	User ID
name	VARCHAR	Full name
email	VARCHAR	Login email
password	VARCHAR	Hashed password
role	ENUM	STUDENT or TEACHER
subjects
Column	Type	Description
id	INT PK AI	Subject ID
name	VARCHAR	Subject name
teacher_id	INT	Teacher who created
tests
Column	Type	Description
id	INT PK AI	Test ID
subject_id	INT	Subject reference
title	VARCHAR	Test title
duration	INT	Min allocated
total_marks	INT	Total marks
questions
Column	Type	Description
id	INT PK AI	Question ID
test_id	INT	Test reference
question_text	TEXT	MCQ text
option_a	VARCHAR	Option A
option_b	VARCHAR	Option B
option_c	VARCHAR	Option C
option_d	VARCHAR	Option D
correct_option	CHAR	One of A/B/C/D
results
Column	Type	Description
id	INT PK AI	Result ID
test_id	INT	Which test
student_id	INT	Which student
score	INT	Total correct
submitted_at	TIMESTAMP	When submitted
🎯 Setup & Installation
Requirements

✔ Java JDK 8 or above
✔ NetBeans IDE (or any Java IDE)
✔ Apache Tomcat 8.5+
✔ XAMPP (MySQL + phpMyAdmin)
✔ MySQL Connector/J JDBC driver

Step-by-Step
1. Clone repository
git clone https://github.com/rohit3576/LearnMS-Java-Servlet-LMS.git
cd LearnMS-Java-Servlet-LMS

2. Create database

Go to phpMyAdmin and run:

CREATE DATABASE lms_db;


Then run the SQL schema to create tables.

3. Update DBConnection.java

Set your database credentials:

private static final String URL =
    "jdbc:mysql://localhost:3306/lms_db"
    + "?useSSL=false"
    + "&allowPublicKeyRetrieval=true"
    + "&serverTimezone=UTC";

private static final String USER = "root";
private static final String PASSWORD = ""; // XAMPP default

4. Add MySQL Connector/J to project

Download: https://dev.mysql.com/downloads/connector/j/

In NetBeans:
Right-click LearnMS → Properties → Libraries → Add JAR/Folder

Select the JDBC driver JAR.

5. Run the Project

From NetBeans:

Right-click LearnMS → Run


Open in browser:

http://localhost:8080/LearnMS/index.html

🧠 Authentication Flow
Page	Action
index.html	Landing page
login.html	Login form → LoginServlet
register.html	Register form → RegisterServlet
Various protected pages	Guarded by AuthFilter
📌 How the Timer Works

The test timer:

Loads test duration from DB

Starts countdown via JavaScript

On zero → auto-submits

Answers are evaluated in SubmitTestServlet

🧠 Important Code Concepts

✔ Servlet Filters (AuthFilter)
✔ DAO pattern
✔ Session management
✔ PreparedStatement to prevent SQL injection
✔ JSON + Fetch API for dynamic pages

🚀 Future Enhancements

✔ Prevent multiple attempts
✔ Add negative marking
✔ Role-based dashboards with stats
✔ Deployment with Docker
✔ Admin panel
✔ JWT-based authentication

💼 Author

Rohit Pawar
📧 rohit3576@gmail.com

💼 Java / Backend / Full-stack Enthusiast

📣 Support

If you find this project useful, ★ Star ⭐ the repo!
Share any issues or improvements via GitHub Issues.