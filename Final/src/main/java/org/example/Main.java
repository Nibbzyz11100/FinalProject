package org.example;


import java.util.ArrayList;

public class Main {
    static void main() {

        Address address1 = new Address(12,"hi","Mtl", Address.Province.QC, "a1a1a1");
        Address address2 = new Address(15,"yo","Mtl", Address.Province.QC, "a1g4a1");
        Address address3 = new Address(45,"yoo","Mtl", Address.Province.QC, "a1a1f4");

        Department dep1 = new Department("programming");

        Student stu1 = new Student("yi wang", Student.Gender.MALE, address1, dep1);
        Student stu2 = new Student("wi yang", Student.Gender.FEMALE, address2, dep1);
        Student stu3 = new Student("gnaw iyyyyy", Student.Gender.MALE, address3,dep1);

        Course course1 = new Course("bondage class", dep1);
        course1.setCourseName("hai");
        course1.setDepartment(dep1);



        stu1.registerCourse(course1);
        stu2.registerCourse(course1);


        Assignment assignment = new Assignment("", 0.3);
        Assignment assignment2 = new Assignment("piss", 0.3);
        Assignment assignment3 = new Assignment("1", 0.4);

        course1.addAssignment(assignment);
        course1.addAssignment(assignment3);
        course1.addAssignment(assignment2);

        System.out.println(course1);
        course1.generateScores();
        course1.displayScores();
        stu3.registerCourse(course1);
        course1.displayScores();
        stu2.dropCourse(course1);
        course1.displayScores();

    }
}
