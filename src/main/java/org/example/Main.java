package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        String testName = args[0];
        String path = "src/main/resources/" + testName + "/input.in";

        File file = new File(path);
        Scanner scanner = new Scanner(file);

        Platform platform = new Platform(testName);

        while (scanner.hasNext()) {
            String line = scanner.nextLine().trim();

            List<String> parts = new ArrayList<>();
            String[] tempParts = line.split("\\|");
            for (String p : tempParts)
                parts.add(p.trim());

            String dateString = parts.get(0);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");
            LocalDateTime date = LocalDateTime.parse(dateString, formatter);

            String cmd = parts.get(1);

            switch (cmd) {
                case "create_exam": {
                    String examName = parts.get(2);
                    LocalDateTime examStart = LocalDateTime.parse(parts.get(3), formatter);
                    LocalDateTime examFinish = LocalDateTime.parse(parts.get(4), formatter);
                    platform.createExam(examName, examStart, examFinish);
                    break;
                }
                case "add_question": {
                    String questionType = parts.get(2);
                    String examName = parts.get(3);
                    String whoAsked = parts.get(4);
                    int difficulty = Integer.parseInt(parts.get(5));
                    double maxPoints = Double.parseDouble(parts.get(6));
                    String theQuestion = parts.get(7);
                    String correctAnswer = parts.get(8);
                    platform.addQuestion(date, questionType, examName, whoAsked, difficulty, maxPoints, theQuestion, correctAnswer);
                    break;
                }
                case "list_questions_history": {
                    String examName = parts.get(2);
                    platform.listQuestionsHistory(date, examName);
                    break;
                }
//                case "print_exam": {
//                    String examName = parts.get(2);
//                    platform.printExam(date, examName);
//                    break;
//                }
//                case "register_student": {
//                    String studName = parts.get(2);
//                    String studGroup = parts.get(3);
//                    platform.registedStudent(date, studName, studGroup);
//                    break;
//                }
//                case "submit_exam": {
//                    String examName = parts.get(2);
//                    String studName = parts.get(3);
//                    List<String> studAnswers = new ArrayList<>();
//                    for (int i = 4; i < parts.size(); i++)
//                        studAnswers.add(parts.get(i));
//                    platform.submitExam(date, examName, studName, studAnswers);
//                    break;
//                }
//                case "show_student_score": {
//                    String studName = parts.get(2);
//                    String examName = parts.get(3);
//                    platform.showStudentScore(date, studName, examName);
//                    break;
//                }
//                case "generate_report": {
//                    String examName = parts.get(2);
//                    platform.generateReport(date, examName);
//                    break;
//                }
                case "exit": {
                    return;
                } default:
                    break;
                }
            }
        scanner.close();
        }
}