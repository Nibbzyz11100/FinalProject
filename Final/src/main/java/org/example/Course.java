package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;

@Getter
@EqualsAndHashCode
public class Course {
    private String courseName;
    @Setter
    private double credits;
    @Setter
    private Department department;
    @Setter
    private ArrayList<Assignment> assignments;
    @Setter
    private ArrayList<Student> registeredStudents;
    private static int nextId = 0;
    @Setter
    private String courseId;

    public Course(String courseName, Department department) {
        this.courseName = Util.toTitleCase(courseName);
        this.credits = 0;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), ++nextId);
    }

    /**
     * Checks whether the weights of all assignments add up to 100 (within a small tolerance).
     *
     * @return true if the weights sum to 100, false otherwise (including when the list is null)
     */
    boolean isAssignmentWeightValid() {
        if (assignments != null) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                sum += assignment.getWeight();
            }
            return (sum >= 99.999999 && sum <= 100.0000001);
        } else {
            return false;
        }
    }

    /**
     * Registers a student in this course as its first student, which also adds a null placeholder score to each assignment, if not already registered.
     *
     * @param student the student to register
     * @return true if the student was registered, false if already registered
     */
    public boolean registerStudent(Student student) {
        if (!registeredStudents.contains(student)) {
            student.registerCourse(this);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Calculates the weighted average score of every registered student, counting null scores as 0 and rounding down.
     *
     * @return an array holding one weighted average per student, in the same order as the student list
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;

            for (Assignment assignment : assignments) {
                double weight = assignment.getWeight();
                if (assignment.getScores().toArray()[i] == null) {
                    sum += 0;
                } else {
                    sum += (Integer.parseInt(assignment.getScores().toArray()[i].toString()) * (weight / 100));
                }
            }
            averages[i] = (int) sum;
        }
        return averages;
    }

    /**
     * Generates a random score for each student without a score slot in each assignment, keeps existing scores and null placeholders, and adds a "Final Score" assignment with each student's weighted average, replacing the previous one.
     */
    public void generateScores() {
        if (registeredStudents.isEmpty() || assignments.isEmpty()) {
            return;
        }
        for (Assignment assignment : assignments) {
            for (Student student : registeredStudents) {
                assignment.getScores().add(registeredStudents.size());
                assignment.generateRandomScore();
            }
        }
        int[] avgs = calcStudentsAverage();
        this.addAssignment("Final Score", 0);
        for (int i = 0; i < registeredStudents.size(); i++) {
            this.getAssignments().getLast().getScores().add(i, avgs[i]);
        }
    }

    /**
     * Finds the length of the longest student name (at least the length of "Average") to align the score table.
     *
     * @return the length of the longest student name
     */
    int findLongestStudentName() {
        int longestLength = "Average".length();
        for (Student student : registeredStudents) {
            longestLength = Math.max(student.getStudentName().length(), longestLength);
        }
        return longestLength;
    }

    /**
     * Finds the length of the longest assignment name (at least the length of "Final Score") to align the score table.
     *
     * @return the length of the longest assignment name
     */
    int findLongestAssignmentName() {
        int longestLength = "Final Score".length();
        for (Assignment assignment : assignments) {
            longestLength = Math.max(assignment.getAssignmentName().length(), longestLength);
        }
        return longestLength;
    }

    /**
     * Adds a new assignment to this course, before the "Final Score" assignment if there is one, and a new "Final Score" assignment replaces the old one.
     *
     * @param assignmentName the name of the assignment to add
     * @param weight the weight of the assignment to add
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(Util.toTitleCase(assignmentName), weight);
        if (assignments.isEmpty() || !assignments.getLast().getAssignmentName().equalsIgnoreCase("final score")) {
            assignments.add(assignment);
        } else {
            assignments.add(assignments.size() - 1, assignment);
            if (assignmentName.equalsIgnoreCase("final score")) {
                assignments.removeLast();
            }
        }

        return true;
    }

    /**
     * Prints a table of each student's scores with a row of assignment averages, and prints nothing if the course has no assignments.
     */
    public void displayScores() {
        if (assignments.isEmpty()) {
            return;
        }

        System.out.printf("Course:%s(%s)\n", courseName, courseId);
        boolean hasFinalScore = assignments.getLast().getAssignmentName().equalsIgnoreCase("Final Score");
        int averageCount = hasFinalScore ? assignments.size() - 1 : assignments.size();

        for (Assignment assignment : assignments) {
            int columnWidth;
            if (assignments.indexOf(assignment) == 0) {
                columnWidth = findLongestAssignmentName() + findLongestStudentName();
            } else {
                columnWidth = findLongestAssignmentName();
            }
            String assignmentFormat = "%" + columnWidth + "s ";

            System.out.printf(assignmentFormat, assignment.getAssignmentName());
        }
        System.out.printf("\n");

        for (Student student : registeredStudents) {
            int studentIndex = registeredStudents.indexOf(student);
            System.out.printf("%s", student.getStudentName());
            for (Assignment assignment : assignments) {
                int columnWidth;
                if (assignments.indexOf(assignment) == 0) {
                    columnWidth = findLongestAssignmentName() + findLongestStudentName() - student.getStudentName().length();
                } else {
                    columnWidth = findLongestAssignmentName();
                }
                String scoreFormat = "%" + columnWidth + "s ";
                if (assignment.getScores().size() <= studentIndex) {
                    System.out.printf(scoreFormat, "TBD");
                } else {
                    System.out.printf(scoreFormat, assignment.getScores().get(studentIndex));
                }
            }
            System.out.printf("\n");
        }

        System.out.printf("Average");
        for (Assignment assignment : assignments) {
            int averageColumnWidth;
            if (assignments.indexOf(assignment) == 0) {
                averageColumnWidth = findLongestAssignmentName() + findLongestStudentName() - "Average".length();
            } else {
                averageColumnWidth = findLongestAssignmentName();
            }
            String averageFormat = "%" + averageColumnWidth + "s ";

            if (assignments.indexOf(assignment) < averageCount) {
                System.out.printf(averageFormat, Math.round(assignment.calcAssignmentAvg()));
            }
        }
        System.out.printf("\n");
    }

    /**
     * Converts the course to a short string with its name, credits, department name and ID.
     *
     * @return the simplified string representation of the course
     */
    public String toSimplifiedString() {
        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department.getDepartmentName() +
                ", courseId='" + courseId + '\'' +
                '}';
    }

    @Override
    public String toString() {
        ArrayList<String> studentSummaries = new ArrayList<>();
        for (Student student : registeredStudents) {
            studentSummaries.add(student.toSimplifiedString());
        }

        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department.getDepartmentName() +
                ", assignments=" + assignments +
                ", students=" + studentSummaries +
                ", courseId='" + courseId + '\'' +
                ", assignment weight valid=" + isAssignmentWeightValid() +
                '}';
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }
}