package com.quiz;

import java.util.List;
import java.util.Scanner;

public class Quiz {

    public void startQuiz(int userId) {

        QuestionDAO questionDAO = new QuestionDAO();
        ResultDAO resultDAO = new ResultDAO();

        List<Question> questions = questionDAO.getAllQuestions();

        Scanner scanner = new Scanner(System.in);

        int score = 0;

        System.out.println("================================");
        System.out.println("        ONLINE QUIZ");
        System.out.println("================================");

        for (int i = 0; i < questions.size(); i++) {

            Question question = questions.get(i);

            System.out.println();
            System.out.println("Question " + (i + 1) + ":");
            System.out.println(question.getQuestionText());

            System.out.println("A. " + question.getOptionA());
            System.out.println("B. " + question.getOptionB());
            System.out.println("C. " + question.getOptionC());
            System.out.println("D. " + question.getOptionD());

            System.out.print("Enter your answer (A/B/C/D): ");
            String answer = scanner.nextLine().trim().toUpperCase();

            if (answer.length() == 1 &&
                answer.charAt(0) == question.getCorrectAnswer()) {

                score++;
            }
        }

        System.out.println();
        System.out.println("================================");
        System.out.println("QUIZ COMPLETED!");
        System.out.println("Your Score: " + score + "/" + questions.size());
        System.out.println("================================");

        boolean saved = resultDAO.saveResult(userId, score, questions.size());

        if (saved) {
            System.out.println("Result saved successfully!");
        } else {
            System.out.println("Result could not be saved!");
        }
    }
}