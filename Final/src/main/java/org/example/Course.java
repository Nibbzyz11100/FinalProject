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
     * Checks whether the weights of all assignments add up to 1.00 (within a tolerance of 0.0001).
     *
     * @return true if the weights sum to 1.00, false otherwise (including when the list is null)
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
     * Registers a student in this course, which also adds a null placeholder score to each assignment, if not already registered.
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
     * Calculates the weighted average score of every registered student, in the same order as the student list.
     *
     * @return an array holding one weighted average per student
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
     * Generates one random score for each student in each assignment and adds a "Final Score" assignment with each student's weighted average.
     */
    public void generateScores() {
        if(registeredStudents.isEmpty() || assignments.isEmpty()){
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
     * Adds an assignment to this course unless an equal assignment is already in the list.
     *
     * @param assignmentName the name of the assignment to add
     * @param weight the weight of the assignment to add
     * @return always true, even when an equal assignment already exists and nothing is added
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(Util.toTitleCase(assignmentName), weight);

        assignments.add(assignment);
        return true;
    }

    /**
     * Prints a table of each student's assignment scores and final score, followed by a row of assignment averages.
     */
    public void displayScores() {

        boolean scorefull = false;

        if (!this.getAssignments().isEmpty() ) {
            for (Assignment assignment : assignments) {
                if (!assignment.getScores().isEmpty()) {
                    scorefull = true;
                }
            }
        }

        if (scorefull) {
            System.out.printf("Course:%s(%s)\n", courseName, courseId);
            int i = (assignments.size() == 1)? 2 : assignments.size();
            while (assignments.get(i - 2).getAssignmentName().equalsIgnoreCase("Final Score")) {
                --i;
                assignments.removeLast();
            }

            for (Assignment assignment : assignments) {
                if (!(assignment.getAssignmentName().equalsIgnoreCase("Final Score") && assignments.indexOf(assignment) != assignments.indexOf(assignments.getLast()))) {
                    int columnWidth;
                    if (assignments.indexOf(assignment) == 0) {
                        columnWidth = findLongestAssignmentName() + findLongestStudentName();
                    } else {
                        columnWidth = findLongestAssignmentName();
                    }
                    String assignmentFormat = "%" + columnWidth + "s ";

                    System.out.printf(assignmentFormat, assignment.getAssignmentName());
                }
            }
            System.out.printf("\n");

            for (Student student : registeredStudents) {
                int studentIndex = registeredStudents.indexOf(student);
                System.out.printf("%s", student.getStudentName());
                for (Assignment assignment : assignments) {
                    if (!(assignment.getAssignmentName().equalsIgnoreCase("Final Score") && assignments.indexOf(assignment) != assignments.indexOf(assignments.getLast()))) {
                        int columnWidth;
                        if (assignments.indexOf(assignment) == 0) {
                            columnWidth = findLongestAssignmentName() + findLongestStudentName() - student.getStudentName().length();
                        } else {
                            columnWidth = findLongestAssignmentName();
                        }
                        if (assignment.getScores().size() <= studentIndex) {
                            String scoreFormat = "%" + (columnWidth) + "s ";
                            System.out.printf(scoreFormat, "TBD");
                        }
                        else {
                            String scoreFormat = "%" + (columnWidth) + "s ";
                            System.out.printf(scoreFormat, assignment.getScores().get(studentIndex));
                        }
                    }


                }
                System.out.printf("\n");
            }
            System.out.printf("Average");
            int averageColumnWidth;
            for (Assignment assignment : assignments) {
                if (assignments.indexOf(assignment) == 0) {
                    averageColumnWidth = findLongestAssignmentName() + findLongestStudentName() - "Average".length();
                } else {
                    averageColumnWidth = findLongestAssignmentName();
                }
                String averageFormat = "%" + (averageColumnWidth) + "s ";
                int avgLen = i - 1;

                if (assignments.indexOf(assignment) < avgLen && !(assignment.getAssignmentName().equalsIgnoreCase("Final Score") && assignments.indexOf(assignment) != assignments.indexOf(assignments.getLast()))) {
                    System.out.printf(averageFormat, Math.round(assignment.calcAssignmentAvg()));
                }
            }
            System.out.printf("\n");
        }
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