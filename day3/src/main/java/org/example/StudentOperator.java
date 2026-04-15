package org.example;

public class StudentOperator {
    public double getAverageScore(Student student) {
        int sum = 0;
        for (int score : student.getScores()) {
            sum += score;
        }
        return (double) sum / student.getScores().length;
    }
}
