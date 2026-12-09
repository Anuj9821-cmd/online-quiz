# 🎓 Java-Based Online Quiz Platform

A Java Swing and MySQL-based desktop application designed to simplify online examinations through role-based access for Administrators, Teachers, and Students.

The platform provides timed quizzes, question management, automatic evaluation, result tracking, leaderboards, Excel result export, and dark and light themes through a user-friendly graphical interface.

## 🚀 Features

### 1. Admin Module
- View and manage registered users.
- Manage user roles.
- Access quiz question management.
- View dashboard statistics.
- Access the leaderboard.
- Export quiz results to Excel.

### 2. Teacher Module
- View available quiz questions.
- Add, edit, and delete questions.
- View quiz results and student performance.
- Access the leaderboard.

### 3. Student Module
- Register and log in.
- Attempt timed examinations.
- Select answers through an interactive quiz interface.
- View quiz results and previous attempts.
- Access the leaderboard.

### 4. Additional Features
- Role-based authentication and access control.
- 30-minute total quiz timer.
- Automatic submission when the timer expires.
- Automatic answer evaluation.
- MySQL database integration.
- Excel result export.
- Dark and Light theme support.
- User-friendly Java Swing interface.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 18 | Core programming language |
| Java Swing | Graphical User Interface |
| MySQL 8 | Database management |
| JDBC | Database connectivity |
| Apache Maven | Build and dependency management |
| Apache POI | Excel report generation |

## 📸 Application Screenshots

### 1. Login Page
![Login Page](Screenshots/login.png)

### 2. Admin Dashboard
![Admin Dashboard](Screenshots/Admin-Dashboard.png)

### 3. Teacher Dashboard
![Teacher Dashboard](Screenshots/teacher-dashboard.png)

### 4. Quiz Interface
![Quiz Interface](Screenshots/quiz-interface.png)

### 5. Result Page
![Result Page](Screenshots/result-page.png)

### 6. Leaderboard
![Leaderboard](Screenshots/leaderboard.png)

### 7. Registration Page
![Registration Page](Screenshots/registration-page.png)

## 📂 Project Structure

```text
online-quiz/
│
├── pom.xml
├── README.md
├── .gitignore
│
├── Screenshots/
│   ├── Admin-Dashboard.png
│   ├── leaderboard.png
│   ├── login.png
│   ├── quiz-interface.png
│   ├── registration-page.png
│   ├── result-page.png
│   └── teacher-dashboard.png
│
└── src/
    └── main/
        └── java/
            └── com/
                └── quiz/
                    ├── App.java
                    ├── DatabaseConnection.java
                    ├── LoginDAO.java
                    ├── User.java
                    ├── UserDAO.java
                    ├── ResultDAO.java
                    ├── ExcelExport.java
                    └── gui/
                        ├── LoginFrame.java
                        ├── RegistrationFrame.java
                        ├── QuizFrame.java
                        ├── Question.java
                        ├── QuestionDAO.java
                        ├── QuestionManagementFrame.java
                        ├── AdminDashboardFrame.java
                        ├── LeaderboardFrame.java
                        ├── ResultFrame.java
                        └── ResultHistoryFrame.java
```

## ⚙️ Prerequisites

Before running the application, install:

1. Java Development Kit (JDK 18 or compatible version).
2. Apache Maven 3.9 or later.
3. MySQL Server 8 or later.
4. MySQL Workbench (recommended).

## 🗄️ Database Setup

1. Start MySQL Server.
2. Open MySQL Workbench.
3. Create the database:

```sql
CREATE DATABASE online_quiz;
USE online_quiz;
```

4. Create the required tables for users, questions, and results according to the application's database schema.
5. Configure your local MySQL connection settings in `DatabaseConnection.java`.

**Important:** Do not publish real database passwords or other private credentials in this public repository.

## ▶️ Installation and Execution

### Step 1: Clone the Repository

```bash
git clone https://github.com/Anuj9821-cmd/online-quiz.git
```

### Step 2: Open the Project Directory

```bash
cd online-quiz
```

### Step 3: Compile the Project

```bash
mvn clean compile
```

### Step 4: Run the Application

```bash
mvn compile exec:java -Dexec.mainClass="com.quiz.App"
```

Make sure MySQL Server is running and the database configuration is correct before launching the application.

## 🔄 Application Workflow

1. Launch the application.
2. Register a new user or log in.
3. Access features according to the assigned role.
4. Administrators manage users and platform activities.
5. Teachers manage quiz questions.
6. Students attempt quizzes within the allotted time.
7. The system evaluates submitted answers.
8. Results are saved in the MySQL database.
9. Users can view results and access leaderboards.
10. Administrators can export results for reporting.

## 🔮 Future Enhancements

- Web-based deployment.
- Stronger authentication using password hashing.
- Advanced performance analytics.
- Class-wise and institution-wise leaderboards.
- Question import through Excel.
- Enhanced administrator controls.

## 🎯 Learning Outcomes

This project demonstrates practical implementation of:

- Java programming and Object-Oriented Programming.
- Java Swing graphical user interfaces.
- JDBC and MySQL database connectivity.
- SQL operations and database management.
- Maven-based project management.
- Role-based authentication and authorization.
- Quiz evaluation and result processing.
- Excel report generation.

## 👨‍💻 Author

**Anuj**

B.Tech Academic Project

## 📄 License

This project is intended for educational purposes and academic submission.