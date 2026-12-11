package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Objects;

@Setter
@Getter
@EqualsAndHashCode
public class Student {

    enum Gender{MALE, FEMALE}

    private String studentId;
    private static int nextId = 0;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private ArrayList<Course> registeredCourses;

    public boolean registerCourse (Course course) {

        if (!this.registeredCourses.contains(course)) {
            this.registeredCourses.add(course);
            course.getStudents().add(this);

            for (Assignment assignment: course.getAssignments()) {
                assignment.getScores().add(0);
            }
            return true;

        }
        else {
            return false;
        }

    }

    public boolean dropCourse (Course course) {

        if (this.registeredCourses.contains(course)) {

            for (Assignment assignment: course.getAssignments()) {
                int idx = course.getStudents().indexOf(this);
                assignment.getScores().remove(idx);
            }
            this.registeredCourses.remove(course);
            course.getStudents().remove(this);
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



    public String toSimpleString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", department=" + department.getDepartmentName() +
                '}';
    }



    @Override
    public String toString() {
        ArrayList<String> courseData = new ArrayList<>();
        for(Course course: registeredCourses) {
            courseData.add(course.getCourseId());
            courseData.add(course.getCourseName());
            courseData.add(course.getDepartment().toString());
        }
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department+
                ", registeredCourses=" + courseData +
                '}';
    }
}
