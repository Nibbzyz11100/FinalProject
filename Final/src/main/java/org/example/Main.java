package org.example;

public class Main {
    static void main() {
        Address address1 = new Address(12, "street", "Montreal", Address.Province.QC, "A1A1B1");
        Address address2 = new Address(13, "love", "Montreal", Address.Province.QC, "A2E1B1");

        Department department = new Department("defartment");

        Student student = new Student("bingus dingus", Student.Gender.MALE, address1, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.FEMALE, address2, department);
        Student student3 = new Student("bingus dingus the second", Student.Gender.MALE, address1, department);

        Course course = new Course("Intro to Farting", department);
        student.setStudentName("bongus dongus");

        course.registerStudent(student);
        course.registerStudent(student2);
        course.addAssignment("fart quiz 1", 10);
        course.addAssignment("fart quiz 2", 10);
        course.addAssignment("fart quiz 3/4", 20);
        course.addAssignment("fart exam 1", 30);
        course.addAssignment("fart exam 2", 30);

        System.out.println("\n[NO SCORES HAVE BEEN GENERATED]");
        course.displayScores();

        System.out.println("\n[STUDENT 3 REGISTERED]");
        course.registerStudent(student3);
        course.displayScores();

        System.out.println("\n[SCORES HAVE BEEN GENERATED]");
        course.generateScores();
        course.displayScores();

        System.out.println("\n[EXTRA ASSIGNMENT HAS BEEN ADDED]");
        course.addAssignment("BONUS exam", 50);
        course.displayScores();

        System.out.println("\n[EXTRA ASSIGNMENT HAS BEEN GRADED]");
        course.generateScores();
        course.displayScores();

        System.out.println("\n[STUDENT DROPPED]");
        student.dropCourse(course);
        course.displayScores();

        System.out.println("\n[STUDENT REREGISTERED]");
        course.registerStudent(student);
        course.displayScores();
    }
}