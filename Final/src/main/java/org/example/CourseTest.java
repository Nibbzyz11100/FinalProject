package org.example;

import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class CourseTest {
    /*
    isAssignmentWeightValid
    case 1: general case, weights add up to 100 (30, 30, 40)
    case 2: weights whose floating-point sum is slightly below 100 are still valid (24.4, 39.8, 35.8)
    case 3: ten weights of 10 add up to 100 and are valid (10 ten times)
    case 4: course with no assignments is not valid ([])
    case 5: weights add up to less than 100 and are not valid (30, 30, 30)
    case 6: weights add up to more than 100 and are not valid (60, 60)
     */
    @Test
    public void isAssignmentWeightValid1() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        course.addAssignment("1", 30);
        course.addAssignment("2", 30);
        course.addAssignment("3", 40);
        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isAssignmentWeightValid2() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);

        course.addAssignment("1", 24.4);
        course.addAssignment("2", 39.8);
        course.addAssignment("3", 35.8);

        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isAssignmentWeightValid3() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        course.addAssignment("1", 10);
        course.addAssignment("2", 10);
        course.addAssignment("3", 10);
        course.addAssignment("4", 10);
        course.addAssignment("5", 10);
        course.addAssignment("6", 10);
        course.addAssignment("7", 10);
        course.addAssignment("8", 10);
        course.addAssignment("9", 10);
        course.addAssignment("0", 10);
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
        course.addAssignment("1", 30);
        course.addAssignment("2", 30);
        course.addAssignment("3", 30);
        boolean expResult = false;
        boolean result = course.isAssignmentWeightValid();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isAssignmentWeightValid6() {
        Department department = new Department("Math");
        Course course = new Course("Math", department);
        course.addAssignment("1", 60);
        course.addAssignment("2", 60);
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
        course.addAssignment("test", 30);
        course.addAssignment("test2", 30);
        course.addAssignment("test3", 40);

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
    case 1: general case, every score is 85 and the average stays 85 (3 students, weights 30, 30, 40)
    case 2: every score is 91 and the average stays 91 (3 students, weights 30, 30, 40)
    case 3: two students, averages come back in student list order, which has the newest registered student first (list index 0 all 100, list index 1 all 50, weights 50, 50)
    case 4: course with no students gives an empty array ([])
    case 5: a third student registers after the scores exist, so a null is added at the end of each score list and the last student in the list (stu1) gets 0 (stu1 and stu2 all 85, stu3 registered later)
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
        course.addAssignment("test", 30);
        course.addAssignment("test2", 30);
        course.addAssignment("test3", 40);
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
        course.addAssignment("test", 30);
        course.addAssignment("test2", 30);
        course.addAssignment("test3", 40);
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
        course.addAssignment("test", 50);
        course.addAssignment("test2", 50);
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

        course.addAssignment("test1", 30);
        course.addAssignment("test2", 30);
        course.addAssignment("test3", 40);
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

        course.addAssignment("test1", 40);
        course.addAssignment("test2", 30);
        course.addAssignment("test3", 30);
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
        course.addAssignment("quiz", 30);
        course.addAssignment("midterm exam", 30);
        course.addAssignment("final project report", 40);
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
        course.addAssignment("quiz1", 30);
        course.addAssignment("quiz2", 30);
        course.addAssignment("quiz3", 40);
        int expResult = 11;
        int result = course.findLongestAssignmentName();
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void findLongestAssignmentName4() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("midterm exam", 30);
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
        course.addAssignment("quiz", 100);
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
    case 1: general case, one student and one assignment whose weight adds up to 100 ("Evil math", stu1, "quiz" 100)
    case 2: course with no students and no assignments, so both lists are empty and the weight is not valid ("Evil math")
    case 3: two students, listed newest first because each registered student is added to the front (stu1, then stu2 registered)
    case 4: assignment weights that do not add up to 100 show weight valid as false ("Evil math", "quiz" 30, "exam" 30)
    case 5: credits set after creation appear in the output ("Evil math", credits 3.0)
     */
    @Test
    public void toString1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        course.addAssignment("quiz", 100);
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
                ", students=" + "[" + student2.toSimplifiedString() + ", " + student.toSimplifiedString() + "]" +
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
        course.addAssignment("quiz", 30);
        course.addAssignment("exam", 30);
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

    /*
    addAssignment
    The returned boolean is always true, so each case also checks the assignments list.
    case 1: general case, new assignment is added and its name is title-cased ("test", 30)
    case 2: same name and weight added a second time is added again, so the list has 2 ("test", 30, added twice)
    case 3: assignment added after a student registered is added to the list (stu1 registered, then "test", 30)
    case 4: assignment added after generateScores goes before the "Final Score" assignment, which stays last (stu1 registered, "quiz", generateScores, then "test", 30)
    case 5: third assignment added after two others brings the list to 3 (stu1 registered, "test", "test2", then "test3")
    case 6: multi-word lowercase name is converted to title case ("midterm exam", 30)
    case 7: same name and weight added again after a student registered is also added, so the list has 2 ("test", 30, stu1 registered, then "test", 30)
     */
    @Test
    public void addAssignment1() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("test", 30);
        String result = course.getAssignments().getFirst().getAssignmentName();
        String expResult = "Test";
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment2() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("test", 30);
        course.addAssignment("test", 30);
        int result = course.getAssignments().size();
        int expResult = 2;
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("mia chen", Student.Gender.FEMALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        course.addAssignment("test", 30);
        int result = course.getAssignments().size();
        int expResult = 1;
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("mia chen", Student.Gender.FEMALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        course.addAssignment("quiz", 100);
        course.generateScores();
        course.addAssignment("test", 30);
        String result = course.getAssignments().getLast().getAssignmentName();
        String expResult = "Final Score";
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment5() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("mia chen", Student.Gender.FEMALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        course.addAssignment("test", 30);
        course.addAssignment("test2", 30);
        course.addAssignment("test3", 40);
        int result = course.getAssignments().size();
        int expResult = 3;
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment6() {
        Department department = new Department("Math");
        Course course = new Course("Evil math", department);
        course.addAssignment("midterm exam", 30);
        String result = course.getAssignments().getFirst().getAssignmentName();
        String expResult = "Midterm Exam";
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void addAssignment7() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("mia chen", Student.Gender.FEMALE, address, department);
        Course course = new Course("Evil math", department);
        course.addAssignment("test", 30);
        student.registerCourse(course);
        course.addAssignment("test", 30);
        int result = course.getAssignments().size();
        int expResult = 2;
        Assert.assertEquals(expResult, result);
    }
}