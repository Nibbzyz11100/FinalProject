package org.example;

import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class CourseTest {
    /*
    case 1: general case, weights add up to 1 (0.3, 0.3, 0.4)
    case 2: floating-point, same weights in unlucky order (0.7, 0.2, 0.1)
    case 3: ten weights of 0.1 (0.1 ten times)
    case 4: no assignments ([])
    case 5: weights add up to less than 1 (0.3, 0.3, 0.3)
    case 6: weights add up to more than 1 (0.6, 0.6)
     */
    @Test
    public void isAssignmentWeightValid1() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        Assignment assignment1 = new Assignment("1",0.3);
        Assignment assignment2 = new Assignment("2",0.3);
        Assignment assignment3 = new Assignment("3",0.4);
        course.addAssignment(assignment1);
        course.addAssignment(assignment2);
        course.addAssignment(assignment3);
        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isAssignmentWeightValid2() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        Assignment assignment1 = new Assignment("1",0.7);
        Assignment assignment2 = new Assignment("2",0.2);
        Assignment assignment3 = new Assignment("3",0.1);

        course.addAssignment(assignment1);
        course.addAssignment(assignment2);
        course.addAssignment(assignment3);

        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isAssignmentWeightValid3() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        Assignment assignment1 = new Assignment("1",0.1);
        Assignment assignment2 = new Assignment("2",0.1);
        Assignment assignment3 = new Assignment("3",0.1);
        Assignment assignment4 = new Assignment("4",0.1);
        Assignment assignment5 = new Assignment("5",0.1);
        Assignment assignment6 = new Assignment("6",0.1);
        Assignment assignment7 = new Assignment("7",0.1);
        Assignment assignment8 = new Assignment("8",0.1);
        Assignment assignment9 = new Assignment("9",0.1);
        Assignment assignment0 = new Assignment("0",0.1);
        course.addAssignment(assignment1);
        course.addAssignment(assignment2);
        course.addAssignment(assignment3);
        course.addAssignment(assignment4);
        course.addAssignment(assignment5);
        course.addAssignment(assignment6);
        course.addAssignment(assignment7);
        course.addAssignment(assignment8);
        course.addAssignment(assignment9);
        course.addAssignment(assignment0);
        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isAssignmentWeightValid4() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);

        boolean expResult = false;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isAssignmentWeightValid5() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        Assignment assignment1 = new Assignment("1",0.3);
        Assignment assignment2 = new Assignment("2",0.3);
        Assignment assignment3 = new Assignment("3",0.3);
        course.addAssignment(assignment1);
        course.addAssignment(assignment2);
        course.addAssignment(assignment3);
        boolean expResult = false;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isAssignmentWeightValid6() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        Assignment assignment1 = new Assignment("1",0.6);
        Assignment assignment2 = new Assignment("2",0.6);
        course.addAssignment(assignment1);
        course.addAssignment(assignment2);
        boolean expResult = false;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult,result);
    }

    /*
    case 1: general case, student appears exactly once in the course (course1 without assignments, stu1)
    case 2: same student twice (course1, stu1, stu1)
    case 3: course with 3 assignments, each gets exactly one entry for the student (course1 with 3 assignments, stu1)
    case 4: opposite direction first, then registerStudent (stu1.registerCourse(course1), then course1.registerStudent(stu1))
    case 5: two students, order kept, each assignment has 2 entries (course1, stu1, stu2)
     */
    @Test
    public void registerStudent1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        boolean expResult = true;
        boolean Result = course.registerStudent(student);
        Assert.assertEquals(expResult, Result);

    }
    @Test
    public void registerStudent2() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        course.registerStudent(student);
        boolean expResult = false;
        boolean Result = course.registerStudent(student);
        Assert.assertEquals(expResult, Result);

    }
    @Test
    public void registerStudent3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        Assignment assignment = new Assignment("test",1);
        course.addAssignment(assignment);
        Assignment assignment2 = new Assignment("test2",1);
        course.addAssignment(assignment2);
        Assignment assignment3 = new Assignment("test3",1);
        course.addAssignment(assignment3);

        boolean expResult = true;
        boolean Result = course.registerStudent(student);
        Assert.assertEquals(expResult, Result);

    }
    @Test
    public void registerStudent4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        course.registerStudent(student);
        boolean expResult = false;
        boolean Result = course.registerStudent(student);
        Assert.assertEquals(expResult, Result);

    }
    @Test
    public void registerStudent5() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        course.registerStudent(student2);
        boolean expResult = true;
        boolean Result = course.registerStudent(student);
        Assert.assertEquals(expResult, Result);

    }
    /*
    case 1: general case, all scores equal (scores 85, 85, 85, weights 0.3, 0.3, 0.4)
    case 2: mixed scores (scores 80, 90, 100, weights 0.3, 0.3, 0.4)
    case 3: two students, results in registration order (stu1 all 100, stu2 all 50)
    case 4: no students ([])
    case 5: a null placeholder, relevant once placeholders become null (stu1 scores null, null, null)
     */

    @Test
    public void calcStudentAvg1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Student student3 = new Student("emploice muswushhens", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",0.3);
        Assignment assignment2 = new Assignment("test",0.3);
        Assignment assignment3 = new Assignment("test",0.4);
        student.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);
        course.addAssignment(assignment);
        course.addAssignment(assignment2);
        course.addAssignment(assignment3);
        course.generateScores();
        ArrayList<Integer> scores1 = course.getAssignments().getFirst().getScores();
        ArrayList<Integer> scores2 = course.getAssignments().get(1).getScores();
        ArrayList<Integer> scores3 = course.getAssignments().getLast().getScores();
        scores1.set(0,85);
        scores2.set(0,85);
        scores3.set(0,85);
        scores1.set(1,85);
        scores2.set(1,85);
        scores3.set(1,85);
        scores1.set(2,85);
        scores2.set(2,85);
        scores3.set(2,85);
        int[] expResult = {85,85,85};
        int[] Result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(Result));
    }

    @Test
    public void calcStudentAvg2() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Student student3 = new Student("emploice muswushhens", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",0.3);
        Assignment assignment2 = new Assignment("test",0.3);
        Assignment assignment3 = new Assignment("test",0.4);
        student.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);
        course.addAssignment(assignment);
        course.addAssignment(assignment2);
        course.addAssignment(assignment3);
        course.generateScores();
        ArrayList<Integer> scores1 = course.getAssignments().getFirst().getScores();
        ArrayList<Integer> scores2 = course.getAssignments().get(1).getScores();
        ArrayList<Integer> scores3 = course.getAssignments().getLast().getScores();
        scores1.set(0,80);
        scores2.set(0,90);
        scores3.set(0,100);
        scores1.set(1,80);
        scores2.set(1,90);
        scores3.set(1,100);
        scores1.set(2,80);
        scores2.set(2,90);
        scores3.set(2,100);
        int[] expResult = {91,91,91};
        int[] Result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(Result));
    }

    @Test
    public void calcStudentAvg3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",0.5);
        Assignment assignment2 = new Assignment("test",0.5);
        student.registerCourse(course);
        student2.registerCourse(course);
        course.addAssignment(assignment);
        course.addAssignment(assignment2);
        course.generateScores();
        ArrayList<Integer> scores1 = course.getAssignments().getFirst().getScores();
        ArrayList<Integer> scores2 = course.getAssignments().get(1).getScores();
        scores1.set(0,100);
        scores2.set(0,100);
        scores1.set(1,50);
        scores2.set(1,50);
        int[] expResult = {100,50};
        int[] Result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(Result));
    }

    @Test
    public void calcStudentAvg4() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",0.3);
        Assignment assignment2 = new Assignment("test",0.3);
        Assignment assignment3 = new Assignment("test",0.4);

        course.addAssignment(assignment);
        course.addAssignment(assignment2);
        course.addAssignment(assignment3);
        course.generateScores();


        int[] expResult = new int[0];
        int[] Result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(Result));
    }

    @Test
    public void calcStudentAvg5() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Student student3 = new Student("emploice muswushhens", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",0.3);
        Assignment assignment2 = new Assignment("test",0.3);
        Assignment assignment3 = new Assignment("test",0.4);
        student.registerCourse(course);
        student2.registerCourse(course);

        course.addAssignment(assignment);
        course.addAssignment(assignment2);
        course.addAssignment(assignment3);
        course.generateScores();
        ArrayList<Integer> scores1 = course.getAssignments().getFirst().getScores();
        ArrayList<Integer> scores2 = course.getAssignments().get(1).getScores();
        ArrayList<Integer> scores3 = course.getAssignments().getLast().getScores();
        scores1.set(0,85);
        scores2.set(0,85);
        scores3.set(0,85);
        scores1.set(1,85);
        scores2.set(1,85);
        scores3.set(1,85);

        student3.registerCourse(course);
        int[] expResult = {85,85,0};
        int[] Result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(Result));
    }

    /*
    case 1: general case, by name and weight (addAssignment("quiz", 0.3))
    case 2: same name and weight twice, always true with 2 distinct IDs (addAssignment("quiz", 0.3) twice)
    case 3: added after students registered, one entry per student (stu1, stu2 registered, then add "quiz")
    case 4: added after generateScores, displayScores must not throw (3 students, generateScores, then add "quiz")
    case 5: order of several assignments is kept ("a", "b", "c")
     */
    @Test
    public void addAssignment1() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",0.3);

        boolean expResult = true;
        boolean result = course.addAssignment(assignment);
        Assert.assertEquals(expResult,result);
    }

    @Test
    public void addAssignment2() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",0.3);
        course.addAssignment(assignment);
        boolean expResult = false;
        boolean result = course.addAssignment(assignment);
        Assert.assertEquals(expResult,result);
    }

    @Test
    public void addAssignment3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);

        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",0.3);
        student.registerCourse(course);
        boolean expResult = true;
        boolean result = course.addAssignment(assignment);
        Assert.assertEquals(expResult,result);
    }

    @Test
    public void addAssignment4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);

        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",0.3);
        student.registerCourse(course);
        course.generateScores();
        boolean expResult = true;
        boolean result = course.addAssignment(assignment);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void addAssignment5() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);

        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",0.3);
        Assignment assignment2 = new Assignment("test2",0.3);
        Assignment assignment3 = new Assignment("test3",0.4);
        student.registerCourse(course);
        course.addAssignment(assignment);
        course.addAssignment(assignment2);
        boolean expResult = true;
        boolean result = course.addAssignment(assignment3);
        Assert.assertEquals(expResult,result);
    }

}
