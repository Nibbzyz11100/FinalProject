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


    public Course(String courseName,Department department) {
        this.courseName = courseName;
        this.credits = 0;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.students = new ArrayList<>();
        this.courseId = String.format("C-%s-%02d",department.getDeparmentId(), ++nextId);
    }

    boolean isAssignmentWeightValid() {
        if (assignments != null) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                sum += assignment.getWeight();
            }
            return (sum == 1.00);
        }
        else {
            return false;
        }
    }

    boolean registerStudent (Student student) {
        if (!students.contains(student)) {
            students.add(student);
            return true;
        }
        else {
            return false;
        }
    }

    double[] calcStudentsAverage() {
        double[] avgs = new double[students.size()];

        for (int i = 0; i < students.size(); i++) {
            double sum = 0;
            for (Assignment assignment: assignments) {
                double weight = assignment.getWeight();
                sum += (double) assignment.getScores().toArray()[i] * weight;
            }
            avgs[i] = sum;
        }

        return avgs;
    }

    void generateScores() {
        Random randy2 = new Random();
        for (Assignment assignment: assignments) {
            for (Integer score: assignment.getScores()) {
                assignment.getScores().add(randy2.nextInt(0, 101));
            }
        }
    }

    void displayScores() {
        int studentLen = students.size();
        int assignmentLen = assignments.size();

        System.out.printf("COURSE:%s(%s)", courseName,courseId);

        for (Assignment assignment: assignments) {
            System.out.printf("%10s",assignment.getAssignmentName());
        }
        System.out.printf("%3s","Final Score");

        for (Student student:students) {
            int studentIdx = students.indexOf(student);
            System.out.printf("%05s",student.getStudentName());
            for (Assignment assignment: assignments) {
                System.out.printf("%10s",assignment.getScores().get(studentIdx));
            }
            System.out.printf("%10s", calcStudentsAverage()[studentIdx]);
            System.out.printf("\n");
        }

    }

    public String toSimpleString() {
        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department.getDepartmentName() +
                ", assignments=" + assignments +
                ", students=" + students.toString() +
                ", courseId='" + courseId + '\'' +
                ", assignment weight valid=" + isAssignmentWeightValid() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Double.compare(credits, course.credits) == 0 && Objects.equals(courseName, course.courseName) && Objects.equals(department, course.department) && Objects.equals(assignments, course.assignments) && Objects.equals(students, course.students) && Objects.equals(courseId, course.courseId);
    }

}
