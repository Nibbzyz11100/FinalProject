package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

@Getter
@Setter
public class Course {

    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> students;
    private static int nextId = 0;
    private String courseId;


    public Course(String courseName, Department department) {
        this.courseName = courseName;
        this.credits = 0;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.students = new ArrayList<>();
        this.courseId = String.format("C-D%s-%02d", department.getDeparmentId(), ++nextId);
    }

    boolean isAssignmentWeightValid() {
        if (assignments != null) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                sum += assignment.getWeight();
            }
            return (sum == 1.00);
        } else {
            return false;
        }
    }

    boolean registerStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
            return true;
        } else {
            return false;
        }
    }

    double[] calcStudentsAverage() {
        double[] avgs = new double[students.size()];

        for (int i = 0; i < students.size(); i++) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                double weight = assignment.getWeight();
                sum += (Integer.parseInt(assignment.getScores().toArray()[i].toString()) * weight);
            }
            avgs[i] = sum;
        }

        return avgs;
    }

    void generateScores() {
        for (Assignment assignment : assignments) {
            for (Student student : students) {
                assignment.generateRandomScores();
            }
        }
    }

    int findLongestName() {
        int studentNameLen = "Average".length();
        for (Student student : students) {
            studentNameLen = Math.max(student.getStudentName().length(), studentNameLen);
        }
        return studentNameLen;
    }

    int findLongestAssignmentName() {
        int assignmentNameLen = "Final Score".length();
        for (Assignment assignment : assignments) {
            assignmentNameLen = Math.max(assignment.getAssignmentName().length(), assignmentNameLen);
        }
        return assignmentNameLen;
    }

    boolean addAssignment(Assignment assignment) {
        if (!assignments.contains(assignment)) {
            assignments.add(assignment);
            return true;
        } else {
            return false;
        }

    }

    void displayScores() {
        int longestName = findLongestName();

        System.out.printf("COURSE:%s(%s)\n", courseName, courseId);
        int titleIdxfinal = longestName;

        for (Assignment assignment : assignments) {
            int titleIdx;
            if (assignments.indexOf(assignment) == 0) {
                titleIdx = findLongestAssignmentName() + findLongestName();
            } else {
                titleIdx = findLongestAssignmentName();
            }
            String alignAssignment = "%" + titleIdx + "s ";

            System.out.printf(alignAssignment, assignment.getAssignmentName());
        }
        String finalScoreAlign = "%" + (titleIdxfinal + 5) + "s\n";
        System.out.printf(finalScoreAlign, "Final Score");

        for (Student student : students) {
            int studentIdx = students.indexOf(student);
            System.out.printf("%s", student.getStudentName());
            int scoreIdxFinal = longestName - student.getStudentName().length();
            for (Assignment assignment : assignments) {
                int titleIdx;
                if (assignments.indexOf(assignment) == 0) {
                    titleIdx = findLongestAssignmentName() + findLongestName() - student.getStudentName().length();
                } else {
                    titleIdx = findLongestAssignmentName();
                }


                String alignAssignmentScore = "%" + (titleIdx) + "s ";
                System.out.printf(alignAssignmentScore, assignment.getScores().get(studentIdx).toString());

            }
            String finalScoreAlign2 = "%" + ("final score".length() + 5) + "s\n";
            System.out.printf(finalScoreAlign2, Math.round(calcStudentsAverage()[studentIdx]) + "");
        }
        System.out.printf("Average");
        int titleIdxAverage;
        for (Assignment assignment : assignments) {

            if (assignments.indexOf(assignment) == 0) {
                titleIdxAverage = findLongestAssignmentName() + findLongestName() - "average".length();
            } else {
                titleIdxAverage = findLongestAssignmentName();
            }
            String alignAssignmentScore = "%" + (titleIdxAverage) + "s ";
            System.out.printf(alignAssignmentScore, Math.round(assignment.calcAssignmentAvg()));
        }




    }

    public String toSimpleString() {
        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department.getDepartmentName() +
                ", courseId='" + courseId + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Double.compare(credits, course.credits) == 0 && Objects.equals(courseName, course.courseName) && Objects.equals(department, course.department) && Objects.equals(assignments, course.assignments) && Objects.equals(students, course.students) && Objects.equals(courseId, course.courseId);
    }

    @Override
    public String toString() {
        ArrayList<String> studentsData = new ArrayList<>();
        for(Student student: students) {
            studentsData.add(student.toSimpleString());
        }

        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department.getDepartmentName() +
                ", assignments=" + assignments +
                ", students=" + studentsData +
                ", courseId='" + courseId + '\'' +
                ", assignment weight valid=" + isAssignmentWeightValid() +
                '}';
    }
}
