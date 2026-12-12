package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.Arrays;

@Getter
@Setter
@EqualsAndHashCode
public class Course {

    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> registeredStudents;
    private static int nextId = 0;
    private String courseId;


    public Course(String courseName, Department department) {
        this.courseName = courseName;
        this.credits = 0;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), ++nextId);
    }

    /**
     * Checks whether the weights of all assignments add up to exactly 1.00.
     *
     * @return true if the weights sum to 1.00, false otherwise (including when the list is null)
     */
    boolean isAssignmentWeightValid() {
        if (assignments != null) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                sum += assignment.getWeight();
            }
            return (sum >= 0.9999 && sum <= 1.0001);
        } else {
            return false;
        }
    }

    /**
     * Adds a student to this course's student list if not already present.
     *
     * @param student the student to add
     * @return true if the student was added, false if already registered
     */
    boolean registerStudent(Student student) {
        if (!registeredStudents.contains(student)) {
            student.registerCourse(this);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Calculates the weighted average score of every registered student, in the same order as the student list.
     *
     * @return an array holding one weighted average per student
     */
    int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;

            for (Assignment assignment : assignments) {
                double weight = assignment.getWeight();
                if (assignment.getScores().toArray()[i] == null){
                    sum = -1;
                }
                else{
                    sum = (sum + (Integer.parseInt(assignment.getScores().toArray()[i].toString()) * weight));
                }
             }
            averages[i] = (int)sum;
        }
        return averages;
    }

    /**
     * Generates one random score for each student in each assignment of this course.
     */
    void generateScores() {

        for (Assignment assignment : assignments) {
            for (Student student : registeredStudents) {
                assignment.generateRandomScore();
            }

        }
        int[] avgs = calcStudentsAverage();
        this.addAssignment("Final Score", 0);
        System.out.println(this.getAssignments().getLast().getScores());
        for (int i = 0; i < avgs.length; i++) {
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
     * Adds an assignment to this course if it is not already in the list.
     *
     * @param weight the weight of assignment to add
     * @param assignmentName the name of assignment to add
     * @return true if the assignment was added, false if it already exists
     */
    boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(Util.toTitleCase(assignmentName), weight);
        for (Assignment assignment1 : assignments) {
            if (assignment.equals(assignment1)){
                return false;
            }
        }
        assignments.add(assignment);
        return true;

    }

    /**
     * Prints a table of each student's assignment scores and final score, followed by a row of assignment averages.
     */
    void displayScores() {
        int longestStudentName = findLongestStudentName();

        System.out.printf("Course:%s(%s)\n", courseName, courseId);
        int finalColumnWidth = longestStudentName;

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


                String scoreFormat = "%" + (columnWidth) + "s ";

                System.out.printf(scoreFormat, assignment.getScores().get(studentIndex));

            }
            System.out.printf("\n");
        }
        System.out.printf("Average");
        int averageColumnWidth;
        for (Assignment assignment : assignments) {

            if (assignments.indexOf(assignment) == 0) {
                averageColumnWidth = findLongestAssignmentName() + findLongestStudentName() - "average".length();
            } else {
                averageColumnWidth = findLongestAssignmentName();
            }
            String averageFormat = "%" + (averageColumnWidth) + "s ";
            if (assignments.indexOf(assignment) != assignments.indexOf(assignments.getLast())) {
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
        for(Student student: registeredStudents) {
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
}