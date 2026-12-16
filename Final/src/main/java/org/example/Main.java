package org.example;

import java.util.ArrayList;

public class Main {
    static void main() {
        Address address1 = new Address(12, "street", "Montreal", Address.Province.QC, "A1A1B1");
        Address address2 = new Address(13, "love", "Montreal", Address.Province.QC, "A2E1B1");
        Address address3 = new Address(25, "hope", "Montreal", Address.Province.QC, "A1A9K1");

        Department department = new Department("defartment");

        Student student = new Student("bingus dingus", Student.Gender.MALE, address1, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.FEMALE, address2, department);
        Student student3 = new Student("bingus dingus the second", Student.Gender.MALE, address1, department);

        Course course = new Course("Intro to Farting", department);
        Course course2 = new Course("Farting class intro", department);
        Course course3 = new Course("null", department);
        course.addAssignment("poop",1);
        course.registerStudent(student);

        course3.displayScores();
        course.registerStudent(student2);
        student3.dropCourse(course);
        course.addAssignment("fart quiz 1", 10);
        course.addAssignment("fart quiz 2", 10);
        course.addAssignment("fart quiz 3/4", 20);
        course.addAssignment("fart exam 1", 30);
        course.addAssignment("fart exam 2", 30);
        course.generateScores();
        course.registerStudent(student3);
        course.displayScores();

        student.registerCourse(course2);
        student2.registerCourse(course2);
        student2.dropCourse(course2);

        course2.addAssignment("fart quiz1", 10);
        course2.addAssignment("fart quiz2", 10);
        course2.addAssignment("fart quiz3", 10);
        course2.addAssignment("fart exam4", 10);
        course2.generateScores();

        course2.displayScores();
        student3.registerCourse(course2);
        student3.dropCourse(course2);
        course2.addAssignment("fart exam5", 10);
        course2.addAssignment("fart quiz6", 10);
        course2.addAssignment("fart quiz7", 10);
        course2.addAssignment("fart quiz8", 10);
        course2.addAssignment("fart exam9", 10);
        course2.addAssignment("fart exam0", 10);
        course2.generateScores();
        course2.generateScores();

        course2.displayScores();
    }
}