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
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── quiz/
│                   ├── gui/
│                   ├── App.java
│                   ├── DatabaseConnection.java
│                   ├── LoginDAO.java
│                   ├── User.java
│                   ├── UserDAO.java
│                   ├── ResultDAO.java
│                   └── ExcelExport.java
├── Screenshots/
├── pom.xml
├── .gitignore
└── README.md
```

## ⚙️ Prerequisites

Before running the project, install:

- Java JDK 18 or later.
- MySQL Server 8.
- Apache Maven.
- An IDE such as Visual Studio Code or IntelliJ IDEA.

## 🗄️ Database Setup

1. Start your MySQL Server.
2. Open MySQL Workbench.
3. Create a database named `online_quiz`.
4. Configure the database connection in `DatabaseConnection.java`.
5. Ensure the required database tables are created.

**Database credentials:** The application reads the database password from the `QUIZ_DB_PASSWORD` environment variable. Set this variable on your computer before running the application. Never commit your actual database password to GitHub.

## ▶️ How to Run

1. Clone or download this repository.
2. Open the project folder in your IDE or terminal.
3. Ensure MySQL Server is running.
4. Configure the `QUIZ_DB_PASSWORD` environment variable.
5. Run the following Maven command:

```bash
mvn clean compile
```

6. Start the application:

```bash
mvn compile exec:java -Dexec.mainClass="com.quiz.App"
```

## 🔄 Application Workflow

1. Users register or log in.
2. The system identifies the user's role.
3. Administrators manage users and access dashboard features.
4. Teachers manage quiz questions and review student performance.
5. Students attempt timed quizzes.
6. The system evaluates answers automatically.
7. Results are saved in MySQL.
8. Users can view results and access the leaderboard.

## 🎯 Future Enhancements

- Multiple quiz categories.
- More detailed performance analytics.
- Additional question types.
- Improved reporting and dashboard visualizations.

## 📚 Learning Outcomes

This project demonstrates practical implementation of:

- Core Java and Object-Oriented Programming.
- Java Swing GUI development.
- MySQL database integration using JDBC.
- CRUD operations.
- Role-based authentication.
- Exception handling.
- Maven project management.
- Excel report generation.

## 👨‍💻 Author

**Anuj**

Java-Based Online Quiz Platform

## 📄 License

This project is intended for educational purposes and academic submission.
