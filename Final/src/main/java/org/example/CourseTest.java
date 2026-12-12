package org.example;

import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class CourseTest {
    /*
    isAssignmentWeightValid
    case 1: general case, weights add up to 1 (0.3, 0.3, 0.4)
    case 2: weights whose floating-point sum is slightly below 1 are still valid (0.7, 0.2, 0.1)
    case 3: ten weights of 0.1 add up to 1 and are valid (0.1 ten times)
    case 4: course with no assignments is not valid ([])
    case 5: weights add up to less than 1 and are not valid (0.3, 0.3, 0.3)
    case 6: weights add up to more than 1 and are not valid (0.6, 0.6)
     */
    @Test
    public void isAssignmentWeightValid1() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        course.addAssignment("1",0.3);
        course.addAssignment("2",0.3);
        course.addAssignment("3",0.4);
        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isAssignmentWeightValid2() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);

        course.addAssignment("1",0.7);
        course.addAssignment("2",0.2);
        course.addAssignment("3",0.1);

        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isAssignmentWeightValid3() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        course.addAssignment("1",0.1);
        course.addAssignment("2",0.1);
        course.addAssignment("3",0.1);
        course.addAssignment("4",0.1);
        course.addAssignment("5",0.1);
        course.addAssignment("6",0.1);
        course.addAssignment("7",0.1);
        course.addAssignment("8",0.1);
        course.addAssignment("9",0.1);
        course.addAssignment("0",0.1);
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
        course.addAssignment("1",0.3);
        course.addAssignment("2",0.3);
        course.addAssignment("3",0.3);
        boolean expResult = false;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isAssignmentWeightValid6() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        course.addAssignment("1",0.6);
        course.addAssignment("2",0.6);
        boolean expResult = false;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult,result);
    }

    /*
    registerStudent
    Only the returned boolean is checked in these cases.
    case 1: general case, new student on a course with no assignments returns true (course, stu1)
    case 2: same student registered a second time returns false (course, stu1, stu1)
    case 3: new student on a course with 3 assignments returns true (course with 3 assignments, stu1)
    case 4: same student registered a second time returns false, repeats case 2 (course, stu1, stu1)
    case 5: second student on a course that already has a student returns true (course, stu2 first, then stu1)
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
        course.addAssignment("test",1);
        course.addAssignment("test2",1);
        course.addAssignment("test3",1);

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
    calcStudentsAverage
    Scores are first generated through the course, then overwritten with the listed values.
    case 1: general case, every score is 85 and the average stays 85 (3 students, weights 0.3, 0.3, 0.4)
    case 2: a different score per assignment, same for every student (scores 80, 90, 100, weights 0.3, 0.3, 0.4)
    case 3: two students, averages come back in registration order (stu1 all 100, stu2 all 50, weights 0.5, 0.5)
    case 4: course with no students gives an empty array ([])
    case 5: student who registers after the scores exist gets a placeholder 0 and averages 0 (stu1 and stu2 all 85, stu3 registered later)
     */

    @Test
    public void calcStudentAvg1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Student student3 = new Student("emploice muswushhens", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        student.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);
        course.addAssignment("test",0.3);
        course.addAssignment("test2",0.3);
        course.addAssignment("test3",0.4);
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


        student.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);
        course.addAssignment("test",0.3);
        course.addAssignment("test2",0.3);
        course.addAssignment("test3",0.4);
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

        student.registerCourse(course);
        student2.registerCourse(course);
        course.addAssignment("test",0.5);
        course.addAssignment("test2",0.5);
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


        course.addAssignment("test1",0.3);
        course.addAssignment("test2",0.3);
        course.addAssignment("test3",0.4);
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


        student.registerCourse(course);
        student2.registerCourse(course);

        course.addAssignment("test1",0.4);
        course.addAssignment("test2",0.3);
        course.addAssignment("test3",0.3);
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
        int[] expResult = {85,85,-1};
        int[] Result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(Result));
    }

    /*
    addAssignment
    These cases call addAssignment with an Assignment object, and only the returned boolean is checked.
    case 1: general case, new assignment is added and returns true (assignment "test", weight 0.3)
    case 2: same assignment added a second time returns false (assignment "test" added twice)
    case 3: assignment added after a student has registered returns true (stu1 registered, then add "test")
    case 4: assignment added after generateScores was called returns true (stu1 registered, generateScores, then add "test")
    case 5: third assignment added after two others returns true (stu1 registered, add "test" and "test2", then "test3")
     */
    @Test
    public void addAssignment1() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);


        boolean expResult = true;
        boolean result = course.addAssignment("test",0.3);
        Assert.assertEquals(expResult,result);
    }

    @Test
    public void addAssignment2() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);

        course.addAssignment("test",0.3);
        boolean expResult = false;
        boolean result = course.addAssignment("test",0.3);

        Assert.assertEquals(expResult,result);
    }

    @Test
    public void addAssignment3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);

        Course course = new Course("Evil math", department);

        student.registerCourse(course);
        boolean expResult = true;
        boolean result = course.addAssignment("test",0.3);
        Assert.assertEquals(expResult,result);
    }

    @Test
    public void addAssignment4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);

        Course course = new Course("Evil math", department);

        student.registerCourse(course);
        course.generateScores();
        boolean expResult = true;
        boolean result = course.addAssignment("test",0.3);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void addAssignment5() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);

        Course course = new Course("Evil math", department);


        student.registerCourse(course);
        course.addAssignment("test",0.3);
        course.addAssignment("test2",0.3);
        boolean expResult = true;
        boolean result = course.addAssignment("test3",0.4);
        Assert.assertEquals(expResult,result);


    }
    /*
    findLongestStudentName
    case 1: general case, the longest name wins, returns 14 ("Ethan Collins", "Lucas Bennett", "Ava Harrington")
    case 2: course with no students returns the minimum, 7 ([])
    case 3: every name is shorter than "Average", so the minimum is returned, 7 ("Al", "Bo")
    case 4: one name just over the minimum, returns 8 ("Mia Chen")
     */
    @Test
    public void findLongestStudentName1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Student student2 = new Student("lucas bennett", Student.Gender.MALE, address, department);
        Student student3 = new Student("ava harrington", Student.Gender.FEMALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);
        int expResult = 14;
        int result = course.findLongestStudentName();
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void findLongestStudentName2() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);

        int expResult = 7;
        int result = course.findLongestStudentName();
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void findLongestStudentName3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bo", Student.Gender.MALE, address, department);
        Student student2 = new Student("al", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        student2.registerCourse(course);
        int expResult = 7;
        int result = course.findLongestStudentName();
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void findLongestStudentName4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("mia chen", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        int expResult = 8;
        int result = course.findLongestStudentName();
        Assert.assertEquals(expResult, result);
    }
    /*
    findLongestAssignmentName
    case 1: general case, the longest name wins, returns 20 ("quiz", "midterm exam", "final project report")
    case 2: course with no assignments returns the minimum, 11 ([])
    case 3: every name is shorter than "Final Score", so the minimum is returned, 11 ("a", "bb")
    case 4: one name just over the minimum, returns 12 ("midterm exam")
     */
    @Test
    public void findLongestAssignmentName1() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("quiz", 0.3);
        course.addAssignment("midterm exam", 0.3);
        course.addAssignment("final project report", 0.4);
        int expResult = 20;
        int result = course.findLongestAssignmentName();
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void findLongestAssignmentName2() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);

        int expResult = 11;
        int result = course.findLongestAssignmentName();
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void findLongestAssignmentName3() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("quiz1", 0.3);
        course.addAssignment("quiz2", 0.3);
        course.addAssignment("quiz3", 0.4);
        int expResult = 11;
        int result = course.findLongestAssignmentName();
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void findLongestAssignmentName4() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("midterm exam", 0.3);
        int expResult = 12;
        int result = course.findLongestAssignmentName();
        Assert.assertEquals(expResult, result);
    }
}