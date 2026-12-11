package org.example;
import junit.framework.TestCase;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;

public class AssignmentTest {
    /*
    calcAssignmentAvg
    Scores are first generated through the course, then overwritten with the listed values.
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

        Assignment assignment = new Assignment("test",1.0);
        student.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);
        course.addAssignment(assignment);
        course.generateScores();
        ArrayList<Integer> scores = course.getAssignments().getFirst().getScores();
        scores.set(0,80);
        scores.set(1,90);
        scores.set(2,100);
        double expResult = 90;
        double Result = assignment.calcAssignmentAvg();
        Assert.assertEquals(expResult, Result, 0);
    }
    @Test
    public void calcAssignmentAvg2() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",1.0);
        student.registerCourse(course);
        student2.registerCourse(course);
        course.addAssignment(assignment);
        course.generateScores();
        ArrayList<Integer> scores = course.getAssignments().getFirst().getScores();
        scores.set(0,85);
        scores.set(1,86);
        double expResult = 85.5;
        double Result = assignment.calcAssignmentAvg();
        Assert.assertEquals(expResult, Result, 0);
    }
    @Test
    public void calcAssignmentAvg3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",1.0);
        student.registerCourse(course);
        course.addAssignment(assignment);
        course.generateScores();
        ArrayList<Integer> scores = course.getAssignments().getFirst().getScores();
        scores.set(0,75);
        double expResult = 75;
        double Result = assignment.calcAssignmentAvg();
        Assert.assertEquals(expResult, Result, 0);
    }

    @Test
    public void calcAssignmentAvg4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Student student3 = new Student("emploice muswushhens", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",1.0);
        student.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);
        course.addAssignment(assignment);
        course.generateScores();
        ArrayList<Integer> scores = course.getAssignments().getFirst().getScores();
        scores.set(0,0);
        scores.set(1,0);
        scores.set(2,0);
        double expResult = 0;
        double Result = assignment.calcAssignmentAvg();
        Assert.assertEquals(expResult, Result, 0);
    }

    @Test
    public void calcAssignmentAvg5() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);

        Assignment assignment = new Assignment("test",1.0);

        course.addAssignment(assignment);

        double expResult = Double.NaN;
        double Result = assignment.calcAssignmentAvg();
        Assert.assertEquals(expResult, Result, 0);
    }

    /*
    toString
    case 1: general case, assignment with a name and a weight ("assignment", 0.3)
    case 2: empty name is replaced by "[Null]" ("", 0.3)
     */

    @Test
    public void toString1() {
        Assignment assignment = new Assignment("assignment",0.3);
        String expResult = "Assignment{" +
                "assignmentId='" + "001" + '\'' +
                ", assignmentName='" + "assignment" + '\'' +
                ", weight=" + "0.3" +
                '}';
        String result = assignment.toString();
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void toString2() {
        Assignment assignment = new Assignment("",0.3);
        String expResult = "Assignment{" +
                "assignmentId='" + "001" + '\'' +
                ", assignmentName='" + "[Null]" + '\'' +
                ", weight=" + "0.3" +
                '}';
        String result = assignment.toString();
        Assert.assertEquals(expResult,result);
    }





}