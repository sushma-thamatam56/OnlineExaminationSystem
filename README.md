# Online Examination System

## Project Overview
The Online Examination System is a Java-based web application designed to conduct online examinations. It allows students to register, log in, attend multiple-choice question (MCQ) exams, and view their results. Administrators can manage exams, add questions, and monitor student performance.

## Technologies Used
- Java
- JDBC
- Servlets
- JSP
- HTML
- CSS
- JavaScript
- MySQL
- Apache Tomcat 9
- Eclipse IDE

## Features

### Student Module
- Student registration and login.
- View available active examinations.
- Attend MCQ-based examinations.
- Countdown timer for examinations.
- Automatic submission when time expires.
- Manual exam submission with confirmation.
- Automatic result calculation.
- View examination results.
- One attempt per examination.

### Admin Module
- Admin login.
- Add examinations.
- Add examination questions.
- View all examination results.
- Delete examinations.
- Preserve examination history when results exist by making exams inactive.

## Project Structure

```text
OnlineExaminationSystem/
├── src/main/java/
│   └── com/exam/
│       ├── controller/
│       ├── dao/
│       ├── model/
│       ├── service/
│       └── util/
└── src/main/webapp/
    ├── css/
    ├── WEB-INF/
    ├── index.jsp
    ├── login.jsp
    ├── register.jsp
    ├── student-dashboard.jsp
    ├── admin-dashboard.jsp
    ├── exam.jsp
    └── result.jsp
```

## Database Setup

1. Install MySQL 8.0.
2. Create a database named `online_examination`.
3. Create the required tables for students, admins, exams, questions, results, and answers.
4. Update the database connection details in `DBConnection.java`.
5. Add the MySQL Connector/J library.

## How to Run the Project

1. Import the project into Eclipse IDE.
2. Configure Apache Tomcat 9.
3. Configure MySQL database connection details.
4. Start the MySQL server.
5. Run the project on Tomcat Server.
6. Open the application:

```text
http://localhost:8056/OnlineExaminationSystem/index.jsp
```

## Future Enhancements
- Password encryption using BCrypt.
- Email notifications.
- Question randomization.
- Detailed performance analytics.
- Responsive UI improvements.


**Sushma Thamatam**

**Institute:** Codegnan

---

*This project was developed as part of Java Full Stack training.*
