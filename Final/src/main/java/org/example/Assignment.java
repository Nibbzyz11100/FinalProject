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
        this.assignmentId = String.format("%03d", ++nextId);
        this.assignmentName = (assignmentName.isEmpty()) ? "[Null]" : assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Replaces the student count stored as the last score with one random score, picked by a random band from 0 to 10, then trims the scores list to that student count.
     */
    public void generateRandomScore() {
        Random random = new Random();
        int studentNum = this.getScores().getLast();
        this.getScores().removeLast();
        int scoreBand = random.nextInt(0, 11);

        this.getScores().add(switch (scoreBand) {
            case 0 -> random.nextInt(0, 60);
            case 1, 2 -> random.nextInt(60, 70);
            case 3, 4 -> random.nextInt(70, 80);
            case 5, 6, 7, 8 -> random.nextInt(80, 90);
            case 9, 10 -> random.nextInt(90, 101);
            default -> 0;
        });

        while (this.getScores().size() > studentNum) {
            this.getScores().removeLast();
        }
    }

    /**
     * Calculates the average of all scores of this assignment.
     *
     * @return the average score (NaN if there are no scores)
     */
    public double calcAssignmentAvg() {
        double sum = 0;
        int size = scores.size();
        for (Integer score : scores) {
            if (score == null) {
                size += -1;
            } else {
                sum += score;
            }
        }
        return sum / size;
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Assignment that = (Assignment) o;
        return Double.compare(weight, that.weight) == 0 && Objects.equals(assignmentName, that.assignmentName) && Objects.equals(scores, that.scores);
    }
}