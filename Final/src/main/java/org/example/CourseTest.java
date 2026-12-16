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
        course.addAssignment("1", 0.3);
        course.addAssignment("2", 0.3);
        course.addAssignment("3", 0.4);
        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isAssignmentWeightValid2() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);

        course.addAssignment("1", 0.7);
        course.addAssignment("2", 0.2);
        course.addAssignment("3", 0.1);

        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isAssignmentWeightValid3() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        course.addAssignment("1", 0.1);
        course.addAssignment("2", 0.1);
        course.addAssignment("3", 0.1);
        course.addAssignment("4", 0.1);
        course.addAssignment("5", 0.1);
        course.addAssignment("6", 0.1);
        course.addAssignment("7", 0.1);
        course.addAssignment("8", 0.1);
        course.addAssignment("9", 0.1);
        course.addAssignment("0", 0.1);
        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isAssignmentWeightValid4() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);

        boolean expResult = false;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isAssignmentWeightValid5() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        course.addAssignment("1", 0.3);
        course.addAssignment("2", 0.3);
        course.addAssignment("3", 0.3);
        boolean expResult = false;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isAssignmentWeightValid6() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        course.addAssignment("1", 0.6);
        course.addAssignment("2", 0.6);
        boolean expResult = false;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult, result);
    }

    /*
    registerStudent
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
        boolean result = course.registerStudent(student);
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void registerStudent2() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        course.registerStudent(student);
        boolean expResult = false;
        boolean result = course.registerStudent(student);
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void registerStudent3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        course.addAssignment("test", 1);
        course.addAssignment("test2", 1);
        course.addAssignment("test3", 1);

        boolean expResult = true;
        boolean result = course.registerStudent(student);
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void registerStudent4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        course.registerStudent(student);
        boolean expResult = false;
        boolean result = course.registerStudent(student);
        Assert.assertEquals(expResult, result);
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
        boolean result = course.registerStudent(student);
        Assert.assertEquals(expResult, result);
    }

    /*
    calcStudentsAverage
    case 1: general case, every score is 85 and the average stays 85 (3 students, weights 0.3, 0.3, 0.4)
    case 2: every score is 91 and the average stays 91 (3 students, weights 0.3, 0.3, 0.4)
    case 3: two students, averages come back in registration order (stu1 all 100, stu2 all 50, weights 0.5, 0.5)
    case 4: course with no students gives an empty array ([])
    case 5: student who registers after the scores exist has null scores and gets -1 (stu1 and stu2 all 85, stu3 registered later)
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
        course.addAssignment("test", 0.3);
        course.addAssignment("test2", 0.3);
        course.addAssignment("test3", 0.4);
        course.generateScores();
        course.getAssignments().removeLast();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                course.getAssignments().get(i).getScores().set(j, 85);
            }
        }

        int[] expResult = {85, 85, 85};
        int[] result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(result));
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
        course.addAssignment("test", 0.3);
        course.addAssignment("test2", 0.3);
        course.addAssignment("test3", 0.4);
        course.generateScores();
        course.getAssignments().removeLast();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                course.getAssignments().get(i).getScores().set(j, 91);
            }
        }
        int[] expResult = {91, 91, 91};
        int[] result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(result));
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
        course.addAssignment("test", 0.5);
        course.addAssignment("test2", 0.5);
        course.generateScores();
        ArrayList<Integer> scores1 = course.getAssignments().getFirst().getScores();
        ArrayList<Integer> scores2 = course.getAssignments().get(1).getScores();
        scores1.set(0, 100);
        scores2.set(0, 100);
        scores1.set(1, 50);
        scores2.set(1, 50);
        int[] expResult = {100, 50};
        int[] result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(result));
    }

    @Test
    public void calcStudentAvg4() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);

        course.addAssignment("test1", 0.3);
        course.addAssignment("test2", 0.3);
        course.addAssignment("test3", 0.4);
        course.generateScores();

        int[] expResult = new int[0];
        int[] result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(result));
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

        course.addAssignment("test1", 0.4);
        course.addAssignment("test2", 0.3);
        course.addAssignment("test3", 0.3);
        course.generateScores();
        course.getAssignments().removeLast();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                course.getAssignments().get(i).getScores().set(j, 85);
            }
        }

        student3.registerCourse(course);
        int[] expResult = {85, 85, 0};
        int[] result = course.calcStudentsAverage();
        Assert.assertEquals(Arrays.toString(expResult), Arrays.toString(result));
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
    case 3: every name is shorter than "Final Score", so the minimum is returned, 11 ("quiz1", "quiz2", "quiz3")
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

    /*
    toSimplifiedString
    case 1: general case, new course with the default credits of 0.0 ("Evil math", department "Math")
    case 2: credits set after creation appear in the output ("Evil math", credits 3.5)
    case 3: course with a student and an assignment, and neither appears in the output ("Evil math", stu1, "quiz")
    case 4: course whose department was created with an invalid name shows a null department ("Evil math", department "Cool math!!")
     */
    @Test
    public void toSimplifiedString1() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        String expResult = "Course{" +
                "courseName='" + "Evil Math" + '\'' +
                ", credits=" + "0.0" +
                ", department=" + "Math" +
                ", courseId='" + course.getCourseId() + '\'' +
                '}';
        String result = course.toSimplifiedString();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void toSimplifiedString2() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.setCredits(3.5);
        String expResult = "Course{" +
                "courseName='" + "Evil Math" + '\'' +
                ", credits=" + "3.5" +
                ", department=" + "Math" +
                ", courseId='" + course.getCourseId() + '\'' +
                '}';
        String result = course.toSimplifiedString();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void toSimplifiedString3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("mia chen", Student.Gender.FEMALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        course.addAssignment("quiz", 1.0);
        String expResult = "Course{" +
                "courseName='" + "Evil Math" + '\'' +
                ", credits=" + "0.0" +
                ", department=" + "Math" +
                ", courseId='" + course.getCourseId() + '\'' +
                '}';
        String result = course.toSimplifiedString();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void toSimplifiedString4() {
        Department department = new Department("Cool math!!");
        Course course = new Course("Evil math", department);
        String expResult = "Course{" +
                "courseName='" + "Evil Math" + '\'' +
                ", credits=" + "0.0" +
                ", department=" + "null" +
                ", courseId='" + course.getCourseId() + '\'' +
                '}';
        String result = course.toSimplifiedString();
        Assert.assertEquals(expResult, result);
    }

    /*
    toString
    case 1: general case, one student and one assignment whose weight adds up to 1 ("Evil math", stu1, "quiz" 1.0)
    case 2: course with no students and no assignments, so both lists are empty and the weight is not valid ("Evil math")
    case 3: two students, listed in registration order ("Evil math", stu1, stu2)
    case 4: assignment weights that do not add up to 1 show weight valid as false ("Evil math", "quiz" 0.3, "exam" 0.3)
    case 5: credits set after creation appear in the output ("Evil math", credits 3.0)
     */
    @Test
    public void toString1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        course.addAssignment("quiz", 1.0);
        String expResult = "Course{" +
                "courseName='" + "Evil Math" + '\'' +
                ", credits=" + "0.0" +
                ", department=" + "Math" +
                ", assignments=" + "[" + course.getAssignments().getFirst().toString() + "]" +
                ", students=" + "[" + student.toSimplifiedString() + "]" +
                ", courseId='" + course.getCourseId() + '\'' +
                ", assignment weight valid=" + "true" +
                '}';
        String result = course.toString();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void toString2() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        String expResult = "Course{" +
                "courseName='" + "Evil Math" + '\'' +
                ", credits=" + "0.0" +
                ", department=" + "Math" +
                ", assignments=" + "[]" +
                ", students=" + "[]" +
                ", courseId='" + course.getCourseId() + '\'' +
                ", assignment weight valid=" + "false" +
                '}';
        String result = course.toString();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void toString3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Student student2 = new Student("lucas bennett", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        student2.registerCourse(course);
        String expResult = "Course{" +
                "courseName='" + "Evil Math" + '\'' +
                ", credits=" + "0.0" +
                ", department=" + "Math" +
                ", assignments=" + "[]" +
                ", students=" + "[" + student.toSimplifiedString() + ", " + student2.toSimplifiedString() + "]" +
                ", courseId='" + course.getCourseId() + '\'' +
                ", assignment weight valid=" + "false" +
                '}';
        String result = course.toString();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void toString4() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("quiz", 0.3);
        course.addAssignment("exam", 0.3);
        String expResult = "Course{" +
                "courseName='" + "Evil Math" + '\'' +
                ", credits=" + "0.0" +
                ", department=" + "Math" +
                ", assignments=" + "[" + course.getAssignments().getFirst().toString() + ", " + course.getAssignments().get(1).toString() + "]" +
                ", students=" + "[]" +
                ", courseId='" + course.getCourseId() + '\'' +
                ", assignment weight valid=" + "false" +
                '}';
        String result = course.toString();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void toString5() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.setCredits(3.0);
        String expResult = "Course{" +
                "courseName='" + "Evil Math" + '\'' +
                ", credits=" + "3.0" +
                ", department=" + "Math" +
                ", assignments=" + "[]" +
                ", students=" + "[]" +
                ", courseId='" + course.getCourseId() + '\'' +
                ", assignment weight valid=" + "false" +
                '}';
        String result = course.toString();
        Assert.assertEquals(expResult, result);
    }
}