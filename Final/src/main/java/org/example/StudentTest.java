package org.example;

import junit.framework.TestCase;
import org.junit.Assert;
import org.junit.Test;

public class StudentTest {
    /*
    registerCourse
    The courses have no assignments, and only the returned boolean is checked.
    case 1: general case, student registers in a new course and returns true (stu1, course1)
    case 2: same course registered a second time returns false (stu1, course1, course1)
    case 3: two different courses both register and return true (stu1, course1, course2)
    case 4: student registers in a course that already has two other students and returns true (stu2 and stu3 registered first, then stu1)
     */
    @Test
    public void registercourse1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        boolean expResult = true;
        boolean Result = student.registerCourse(course);
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void registercourse2() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        boolean expResult = false;
        student.registerCourse(course);
        boolean Result = student.registerCourse(course);
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void registercourse3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        Course course2 = new Course("SUPER Evil math", department);
        boolean expResult = true;
        boolean Result = student.registerCourse(course);
        boolean Result2 = student.registerCourse(course2);
        Assert.assertEquals(expResult, (Result && Result2));
    }

    @Test
    public void registercourse4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Student student3 = new Student("emploice muswushhens", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        boolean expResult = true;
        student2.registerCourse(course);
        student3.registerCourse(course);
        boolean Result = student.registerCourse(course);
        Assert.assertEquals(expResult, Result);
    }

    /*
    dropCourse
    The courses have no assignments, and only the returned boolean is checked.
    case 1: general case, registered course is dropped and returns true (stu1 registered in course1)
    case 2: course the student never registered in returns false (stu1, course1)
    case 3: middle student of three drops the course and returns true (stu1, stu2, stu3 registered, stu2 drops)
    case 4: student drops a course, then registers in it again and returns true (stu1, course1, course1)
     */
    @Test
    public void dropcourse1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        boolean expResult = true;
        boolean Result = student.dropCourse(course);
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void dropcourse2() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        boolean expResult = false;
        boolean Result = student.dropCourse(course);
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void dropcourse3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Student student2 = new Student("ladis washeroum", Student.Gender.MALE, address, department);
        Student student3 = new Student("emploice muswushhens", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);
        boolean expResult = true;
        boolean Result = student2.dropCourse(course);
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void dropcourse4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("Evil math", department);
        student.registerCourse(course);
        student.dropCourse(course);
        boolean expResult = true;
        boolean Result = student.registerCourse(course);
        Assert.assertEquals(expResult, Result);
    }

    /*
    toSimplifiedString
    case 1: general case, name already in title case ("Bingus Dingus", department "Programming")
    case 2: lowercase name is converted to title case ("bingus dingus", department "Math")
    case 3: student registered in a course, and the course does not appear in the output ("bingus dingus", department "Programming", course1)
    case 4: student whose department was created with an invalid name ("bingus dingus", department "Cool math!!")
     */
    @Test
    public void toSimplifiedString1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Programming");
        Student student = new Student("Bingus Dingus", Student.Gender.MALE, address, department);

        String expResult = "Student{" +
                "studentId='" + student.getStudentId() + '\'' +
                ", studentName='" + "Bingus Dingus" + '\'' +
                ", department=" + department.getDepartmentName() +
                '}';;
        String Result = student.toSimplifiedString();
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void toSimplifiedString2() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Math");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);

        String expResult = "Student{" +
                "studentId='" + student.getStudentId() + '\'' +
                ", studentName='" + "Bingus Dingus" + '\'' +
                ", department=" + department.getDepartmentName() +
                '}';;
        String Result = student.toSimplifiedString();
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void toSimplifiedString3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Programming");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);
        Course course = new Course("evil programming", department);
        student.registerCourse(course);
        String expResult = "Student{" +
                "studentId='" + student.getStudentId() + '\'' +
                ", studentName='" + "Bingus Dingus" + '\'' +
                ", department=" + department.getDepartmentName() +
                '}';;
        String Result = student.toSimplifiedString();
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void toSimplifiedString4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Cool math!!");
        Student student = new Student("bingus dingus", Student.Gender.MALE, address, department);

        String expResult = "Student{" +
                "studentId='" + student.getStudentId() + '\'' +
                ", studentName='" + "Bingus Dingus" + '\'' +
                ", department=" + department.getDepartmentName() +
                '}';;
        String Result = student.toSimplifiedString();
        Assert.assertEquals(expResult, Result);
    }

    /*
    toString
    case 1: general case, student registered in one course (stu1, course1)
    case 2: student with no registered courses, so the course list is empty (stu1)
    case 3: student registered in two courses, both listed in order (stu1, course1, course2)
    case 4: address created with an invalid postal code, so every address field is null (postal code "STINKY", stu1, course1)
     */
    @Test
    public void toString1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Programming");
        Student student = new Student("Bingus Dingus", Student.Gender.MALE, address, department);
        Course course = new Course("evil programming", department);
        student.registerCourse(course);
        String expResult = "Student{" +
                "studentId='" + student.getStudentId() + '\'' +
                ", studentName='" + student.getStudentName() + '\'' +
                ", gender=" + student.getGender() +
                ", address=" + student.getAddress() +
                ", department=" + student.getDepartment().getDepartmentName() +
                ", registeredCourses=" + "[" + course.getCourseId() + ", " + course.getCourseName() + ", " + course.getDepartment().toString() + "]" +
                '}';
        String Result = student.toString();
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void toString2() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Programming");
        Student student = new Student("Bingus Dingus", Student.Gender.MALE, address, department);

        String expResult = "Student{" +
                "studentId='" + student.getStudentId() + '\'' +
                ", studentName='" + student.getStudentName() + '\'' +
                ", gender=" + student.getGender() +
                ", address=" + student.getAddress() +
                ", department=" + student.getDepartment().getDepartmentName() +
                ", registeredCourses=" + "[]" +
                '}';
        String Result = student.toString();
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void toString3() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Programming");
        Student student = new Student("Bingus Dingus", Student.Gender.MALE, address, department);
        Course course = new Course("evil programming", department);
        Course course2 = new Course("evil programming two", department);
        student.registerCourse(course);
        student.registerCourse(course2);
        String expResult = "Student{" +
                "studentId='" + student.getStudentId() + '\'' +
                ", studentName='" + student.getStudentName() + '\'' +
                ", gender=" + student.getGender() +
                ", address=" + student.getAddress() +
                ", department=" + student.getDepartment().getDepartmentName() +
                ", registeredCourses=" + "[" + course.getCourseId() + ", " + course.getCourseName() + ", " + course.getDepartment().toString() + ", " + course2.getCourseId() + ", " + course2.getCourseName() + ", " + course2.getDepartment().toString() + "]" +
                '}';
        String Result = student.toString();
        Assert.assertEquals(expResult, Result);
    }

    @Test
    public void toString4() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "STINKY");
        Department department = new Department("Programming");
        Student student = new Student("Bingus Dingus", Student.Gender.MALE, address, department);
        Course course = new Course("evil programming", department);
        student.registerCourse(course);
        String expResult = "Student{" +
                "studentId='" + student.getStudentId() + '\'' +
                ", studentName='" + student.getStudentName() + '\'' +
                ", gender=" + student.getGender() +
                ", address=" + "Address(streetNo=0, street=null, city=null, province=null, postalCode=null)" +
                ", department=" + student.getDepartment().getDepartmentName() +
                ", registeredCourses=" + "[" + course.getCourseId() + ", " + course.getCourseName() + ", " + course.getDepartment().toString() + "]" +
                '}';
        String Result = student.toString();
        Assert.assertEquals(expResult, Result);
    }
}