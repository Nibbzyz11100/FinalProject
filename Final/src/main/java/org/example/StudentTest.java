package org.example;
import junit.framework.TestCase;
import org.junit.Assert;
import org.junit.Test;
public class StudentTest {
    /*
    case 1: general case, new course with 3 assignments (course1)
    case 2: same course registered twice (course1, course1)
    case 3: two different courses (course1, course2)
    case 4: course that already has other students (course1 with stu1 and stu2 registered)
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
    case 1: general case, registered course (course1)
    case 2: course the student never registered in (course1)
    case 3: middle student of three drops the course (stu2 out of stu1, stu2, stu3)
    case 4: drop, then register again (course1, course1)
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
    case 1: general case (stu1 in "Programming")
    case 2: name that needed title case ("bingus dingus")
    case 3: student registered in courses (student with course)
    case 4: invalid department (student with null department)
     */

    @Test
    public void toSimplifiedString1() {
        Address address = new Address(10, "street", "Montreal", Address.Province.QC, "1a1a1a");
        Department department = new Department("Programming");
        Student student = new Student("Bingus Dingus", Student.Gender.MALE, address, department);

        String expResult = "Student{" +
                "studentId='" + "S000001" + '\'' +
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
                "studentId='" + "S000001" + '\'' +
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
                "studentId='" + "S000001" + '\'' +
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
                "studentId='" + "S000001" + '\'' +
                ", studentName='" + "Bingus Dingus" + '\'' +
                ", department=" + department.getDepartmentName() +
                '}';;
        String Result = student.toSimplifiedString();
        Assert.assertEquals(expResult, Result);

    }

    /*
    case 1: general case, student with one course (stu1 with course1)
    case 2: no registered courses (stu1)
    case 3: two registered courses (stu1 with course1, course2)
    case 4: null address (student with null address)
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
                ", department=" + student.getDepartment()+
                ", registeredCourses=" + "[" + course.getCourseId() +", " + course.getCourseName()+", "+course.getDepartment().toString() + "]" +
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
                ", department=" + student.getDepartment()+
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
                ", department=" + student.getDepartment()+
                ", registeredCourses=" + "[" + course.getCourseId() + ", " + course.getCourseName() + ", " +course.getDepartment().toString() + ", " + course2.getCourseId() +", " + course2.getCourseName()+", "+course2.getDepartment().toString() + "]" +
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
                ", department=" + student.getDepartment()+
                ", registeredCourses=" + "[" + course.getCourseId() +", " + course.getCourseName()+", "+course.getDepartment().toString() + "]" +
                '}';
        String Result = student.toString();
        Assert.assertEquals(expResult, Result);

    }


}