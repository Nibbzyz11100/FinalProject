package org.example;

import java.util.ArrayList;

public class Main {
    static void main() {
        // Addresses (the postal codes are valid, so every field is kept)
        Address address1 = new Address(12, "street", "Montreal", Address.Province.QC, "A1A1B1");
        Address address2 = new Address(13, "love", "Montreal", Address.Province.QC, "A2E1B1");
        Address address3 = new Address(25, "hope", "Montreal", Address.Province.QC, "A1A9K1");

        // One department shared by everyone (its name is stored in title case)
        Department department = new Department("defartment");

        // Three students (names are stored in title case, and student3 never registers in the first course)
        Student student = new Student("bingus dingus", Student.Gender.MALE, address1, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.FEMALE, address2, department);
        Student student3 = new Student("bingus dingus the second", Student.Gender.MALE, address1, department);

        // Three courses: course and course2 get scores, course3 stays empty
        Course course = new Course("Intro to Farting", department);
        Course course2 = new Course("Farting class intro", department);
        Course course3 = new Course("null", department);
        student.dropCourse(course);
        student.setStudentName("bongus dongus");
        course.generateScores();
        course.displayScores();
        // ---- course: assignments and students registered in a mixed order ----

        // Poop is added first, so every student who registers after it has no score for it (null)
        course.addAssignment("poop", 0);
        course.registerStudent(student);

        // course3 has no assignments, so displayScores prints nothing
        course3.displayScores();

        // student3 was never registered in course, so this returns false and changes nothing
        student2.dropCourse(course);

        // Five more assignments are added now that two students are registered, so their score lists start empty
        course.addAssignment("fart quiz 1", 10);

        course.addAssignment("fart quiz 2", 10);
        course.addAssignment("fart quiz 3/4", 20);
        course.addAssignment("fart exam 1", 30);
        course.addAssignment("fart exam 2", 30);
        course.registerStudent(student2);
        // Gives both students a random score on each of the five new assignments, leaves Poop as null,
        // and adds a "Final Score" assignment holding each student's weighted average (null counts as 0)
        course.displayScores();

        // student3 registers after the scores exist, so student3 gets a null in every assignment, including Final Score
        course.registerStudent(student3);
        course.generateScores();
        // Prints the table: student3's row and the Poop column show null, and the Average row skips Final Score
        course.displayScores();

        // ---- course2: students register and drop before any assignments exist ----

        // student and student2 register, then student2 drops, so only student is left in course2
        student.registerCourse(course2);
        student2.registerCourse(course2);
        student2.dropCourse(course2);

        // Four assignments for the one remaining student (weights add up to 40)
        course2.addAssignment("fart quiz1", 10);
        course2.addAssignment("fart quiz2", 10);
        course2.addAssignment("fart quiz3", 10);
        course2.addAssignment("fart exam4", 10);

        // One random score per assignment, plus a Final Score assignment
        course2.generateScores();

        // Prints a one-student table
        course2.displayScores();

        // student3 registers (a null is added to every assignment) and drops right away (those nulls are removed again)
        student3.registerCourse(course2);
        student3.dropCourse(course2);

        // Six more assignments, which brings the weights to 100
        course2.addAssignment("fart exam5", 10);
        course2.addAssignment("fart quiz6", 10);
        course2.addAssignment("fart quiz7", 10);
        course2.addAssignment("fart quiz8", 10);
        course2.addAssignment("fart exam9", 10);
        course2.addAssignment("fart exam0", 10);

        // Scores the six new assignments and keeps the earlier scores.
        // Every call adds another Final Score assignment, so two calls leave extra copies behind
        course2.generateScores();
        course2.generateScores();

        // Prints the final table: displayScores removes the extra Final Scores, hides the old one,
        // and shows the ten assignments followed by one Final Score
        course2.displayScores();
    }
}