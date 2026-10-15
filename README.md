# Java-Based Online Quiz Platform

## Project Overview

The **Online Quiz Platform** is a desktop-based application developed using Java and MySQL that allows students to participate in quizzes and enables teachers and administrators to manage quiz-related activities. The system provides a user-friendly interface, timed examinations, question management, result tracking, and performance evaluation.

The project aims to make the quiz process simple, efficient, and organized while maintaining student and examination data in a database.

## Features

- **User Authentication:** Login and registration functionality.
- **Role-Based Access:** Separate access for students, teachers, and administrators.
- **Quiz Management:** Authorized teachers can add, edit, and delete quiz questions.
- **Timed Examination:** A countdown timer for completing the quiz within the allotted time.
- **Automatic Evaluation:** Calculates scores based on submitted answers.
- **Result Management:** Stores quiz results in the MySQL database.
- **Result History:** Allows users to review previous quiz attempts.
- **Excel Export:** Supports exporting quiz results for reporting.
- **Dark and Light Themes:** Provides options for different interface preferences.
- **Database Integration:** Stores user information, questions, and results persistently.

## Technologies Used

- **Programming Language:** Java
- **GUI Framework:** Java Swing
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **Build Tool:** Apache Maven
- **IDE:** Any Java IDE supporting Maven projects

## Project Structure

```text
online-quiz/
├── pom.xml
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── quiz/
│                   ├── App.java
│                   ├── DatabaseConnection.java
│                   ├── LoginDAO.java
│                   ├── User.java
│                   ├── ResultDAO.java
│                   └── gui/
│                       ├── LoginFrame.java
│                       ├── QuizFrame.java
│                       ├── Question.java
│                       ├── QuestionDAO.java
│                       ├── QuestionManagementFrame.java
│                       ├── ResultFrame.java
│                       └── ResultHistoryFrame.java
└── README.md
```

*Note: The structure above shows the main project files. Include any additional classes present in your actual project.*

## Prerequisites

Before running the application, install the following:

1. Java Development Kit (JDK 18 or a compatible configured version).
2. Apache Maven.
3. MySQL Server.
4. MySQL Workbench (recommended for database management).

## Database Setup

1. Start MySQL Server.
2. Open MySQL Workbench and connect to your local server.
3. Create the database:

```sql
CREATE DATABASE online_quiz;
USE online_quiz;
```

4. Create the required tables for users, questions, and results according to the application's database schema.
5. Configure the database connection details in `DatabaseConnection.java`.

Make sure the database credentials match your local MySQL configuration.

## Installation and Execution

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Replace `YOUR_GITHUB_REPOSITORY_URL` with the URL of your GitHub repository.

### Step 2: Open the Project Directory

```bash
cd online-quiz
```

### Step 3: Compile the Project

```bash
mvn compile
```

### Step 4: Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.quiz.App"
```

Ensure that the required Maven dependencies and database configuration are available before running the application.

## Application Workflow

1. Launch the application.
2. Register a new user or log in with existing credentials.
3. Access the features permitted for the user's role.
4. Teachers can manage quiz questions through the question management interface.
5. Students can attempt quizzes within the specified time limit.
6. The system evaluates submitted answers and displays the result.
7. Quiz results are stored for future reference and can be exported for reporting.

## Future Enhancements

- Online deployment with a web-based interface.
- Improved security using password hashing and stronger authentication.
- Advanced analytics and performance reports.
- Class-wise and institution-wise leaderboards.
- Enhanced administrator controls and system monitoring.

## Learning Outcomes

This project demonstrates practical implementation of Java programming, object-oriented design, graphical user interfaces, database connectivity, SQL operations, Maven-based project management, and result processing.

## Author

**Anuj**

## License

This project is intended for educational purposes and academic submission.
