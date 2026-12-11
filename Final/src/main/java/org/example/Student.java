package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import util.Util;

import java.util.ArrayList;
import java.util.Objects;


@Getter
@EqualsAndHashCode
public class Student {

    enum Gender{MALE, FEMALE}

    private String studentId;
    private static int nextId = 0;
    private String studentName;
    private Gender gender;
    @Setter
    private Address address;
    @Setter
    private Department department;
    @Setter
    private ArrayList<Course> registeredCourses;

    /**
     * Registers this student in a course and adds a placeholder score of 0 to each of its assignments.
     *
     * @param course the course to register in
     * @return true if the registration succeeded, false if already registered
     */
    public boolean registerCourse (Course course) {

        if (!this.registeredCourses.contains(course)) {
            this.registeredCourses.add(course);
            course.getRegisteredStudents().add(this);

            for (Assignment assignment: course.getAssignments()) {
                assignment.getScores().add(null);
            }
            return true;

        }
        else {
            return false;
        }

    }

    /**
     * Drops this student from a course and removes their scores from each of its assignments.
     *
     * @param course the course to drop
     * @return true if the course was dropped, false if the student was not registered in it
     */
    public boolean dropCourse (Course course) {

        if (this.registeredCourses.contains(course)) {

            for (Assignment assignment: course.getAssignments()) {
                int studentIndex = course.getRegisteredStudents().indexOf(this);
                assignment.getScores().remove(studentIndex);
            }
            this.registeredCourses.remove(course);
            course.getRegisteredStudents().remove(this);
            return true;
        }
        else {
            return false;
        }

    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
        this.studentId = String.format("S%06d", ++nextId);
    }



    /**
     * Converts the student to a short string with the ID, name and department name, as used by the course's toString.
     *
     * @return the simplified string representation of the student
     */
    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", department=" + department.getDepartmentName() +
                '}';
    }



    @Override
    public String toString() {
        ArrayList<String> courseDetails = new ArrayList<>();
        for(Course course: registeredCourses) {
            courseDetails.add(course.getCourseId());
            courseDetails.add(course.getCourseName());
            courseDetails.add(course.getDepartment().toString());
        }
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department.getDepartmentName()+
                ", registeredCourses=" + courseDetails +
                '}';
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }
}