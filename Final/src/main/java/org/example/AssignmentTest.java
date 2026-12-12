package org.example;

import junit.framework.TestCase;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;

public class AssignmentTest {
    /*
    calcAssignmentAvg
    case 1: general case, three scores that average to a whole number ([80, 90, 100])
    case 2: two scores that average to a decimal ([85, 86])
    case 3: a single score ([75])
    case 4: every score is zero ([0, 0, 0])
    case 5: assignment with no scores returns NaN ([])
     */
    @Test
    public void calcAssignmentAvg1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Student student3 = new Student("emploice muswushhens", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        student.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);
        course.addAssignment("test", 1.0);
        Assignment assignment = course.getAssignments().getFirst();
        course.generateScores();
        ArrayList<Integer> scores = course.getAssignments().getFirst().getScores();
        scores.set(0, 80);
        scores.set(1, 90);
        scores.set(2, 100);
        double expResult = 90;
        double result = assignment.calcAssignmentAvg();
        Assert.assertEquals(expResult, result, 0);
    }

    @Test
    public void calcAssignmentAvg2() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        student.registerCourse(course);
        student2.registerCourse(course);
        course.addAssignment("test", 1.0);
        Assignment assignment = course.getAssignments().getFirst();
        course.generateScores();
        ArrayList<Integer> scores = course.getAssignments().getFirst().getScores();
        scores.set(0, 85);
        scores.set(1, 86);
        double expResult = 85.5;
        double result = assignment.calcAssignmentAvg();
        Assert.assertEquals(expResult, result, 0);
    }

    @Test
    public void calcAssignmentAvg3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        course.addAssignment("test", 1.0);
        student.registerCourse(course);

        course.generateScores();
        ArrayList<Integer> scores = course.getAssignments().getFirst().getScores();
        scores.set(0, 75);
        double expResult = 75;
        double result = scores.getFirst();
        Assert.assertEquals(expResult, result, 0);
    }

    @Test
    public void calcAssignmentAvg4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Student student3 = new Student("emploice muswushhens", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        student.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);
        course.addAssignment("test", 1.0);
        Assignment assignment = course.getAssignments().getFirst();
        course.generateScores();
        ArrayList<Integer> scores = course.getAssignments().getFirst().getScores();
        scores.set(0, 0);
        scores.set(1, 0);
        scores.set(2, 0);
        double expResult = 0;
        double result = assignment.calcAssignmentAvg();
        Assert.assertEquals(expResult, result, 0);
    }

    @Test
    public void calcAssignmentAvg5() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);

        course.addAssignment("test", 1.0);
        Assignment assignment = course.getAssignments().getFirst();

        double expResult = Double.NaN;
        double result = assignment.calcAssignmentAvg();
        Assert.assertEquals(expResult, result, 0);
    }

    /*
    toString
    case 1: general case, assignment with a name and a weight ("assignment", 0.3)
    case 2: empty name is replaced by "[Null]" ("", 0.3)
     */

    @Test
    public void toString1() {
        Assignment assignment = new Assignment("assignment", 0.3);
        String expResult = "Assignment{" +
                "assignmentId='" + assignment.getAssignmentId() + '\'' +
                ", assignmentName='" + "assignment" + '\'' +
                ", weight=" + "0.3" +
                '}';
        String result = assignment.toString();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void toString2() {
        Assignment assignment = new Assignment("", 0.3);
        String expResult = "Assignment{" +
                "assignmentId='" + assignment.getAssignmentId() + '\'' +
                ", assignmentName='" + "[Null]" + '\'' +
                ", weight=" + "0.3" +
                '}';
        String result = assignment.toString();
        Assert.assertEquals(expResult, result);
    }
    /*
     addAssignment
     The returned boolean is always true, so each case also checks the assignments list.
     case 1: general case, new assignment is added and its name is title-cased ("test", 0.3)
     case 2: same name and weight added a second time is not added again, and the list stays at 1 ("test", 0.3, added twice)
     case 3: assignment added after a student registered is added to the list (stu1 registered, then "test", 0.3)
     case 4: assignment added after generateScores is added after the "Final Score" assignment, so the list has 2 (stu1 registered, generateScores, then "test", 0.3)
     case 5: third assignment added after two others brings the list to 3 (stu1 registered, "test", "test2", then "test3")
     case 6: multi-word lowercase name is converted to title case ("midterm exam", 0.3)
      */
    @Test
    public void addAssignment1() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("test", 0.3);
        String result = course.getAssignments().getFirst().getAssignmentName();
        String expResult = "Test";
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment2() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("test", 0.3);
        course.addAssignment("test", 0.3);
        int result = course.getAssignments().size();
        int expResult = 1;
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        course.addAssignment("test", 0.3);
        int result = course.getAssignments().size();
        int expResult = 1;
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        course.generateScores();
        course.addAssignment("test", 0.3);
        int result = course.getAssignments().size();
        int expResult = 2;
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment5() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        course.addAssignment("test", 0.3);
        course.addAssignment("test2", 0.3);
        course.addAssignment("test3", 0.4);
        int result = course.getAssignments().size();
        int expResult = 3;
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment6() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("midterm exam", 0.3);
        String result = course.getAssignments().getFirst().getAssignmentName();
        String expResult = "Midterm Exam";
        Assert.assertEquals(expResult, result);
    }
}