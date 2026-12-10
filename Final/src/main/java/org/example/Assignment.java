package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

@Getter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private ArrayList<Integer> scores;
    private static int nextId = 0;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("%03d",++ nextId);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    public void generateRandomScores() {
        Random randy = new Random();

        int scoreRange = randy.nextInt(0, 11);

        this.getScores().add(switch (scoreRange) {
            case 0 -> randy.nextInt(0, 60);
            case 1, 2 -> randy.nextInt(60, 70);
            case 3, 4 -> randy.nextInt(70, 80);
            case 5, 6, 7, 8 -> randy.nextInt(80, 90);
            case 9, 10 -> randy.nextInt(90, 100);
            default -> 0;

        });

    }

    double calcAssignmentAvg() {
        double sum = 0;

        for (Integer score: scores) {
            sum += score;
        }

        return sum/scores.size();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Assignment that = (Assignment) o;
        return Double.compare(weight, that.weight) == 0 && Objects.equals(assignmentId, that.assignmentId) && Objects.equals(assignmentName, that.assignmentName) && Objects.equals(scores, that.scores);
    }

}
