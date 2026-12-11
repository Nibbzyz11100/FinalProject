package org.example;
import junit.framework.TestCase;
import org.junit.Assert;
import org.junit.Test;
public class DepartmentTest {
    /*
    case 1: general case, letters and a space ("Computer Science")
    case 2: contains digits ("Math101")
    case 3: contains a special character ("Art-History")
    case 4: empty string ("")
    case 5: only spaces ("   ")
     */

    @Test
    public void isDepartmentNameValid1() {
        String input = "Computer Science";
        boolean expResult = true;
        boolean result = Department.isDepartmentNameValid(input);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isDepartmentNameValid2() {
        String input = "Math101";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isDepartmentNameValid3() {
        String input = "Art-History";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isDepartmentNameValid4() {
        String input = "";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void isDepartmentNameValid5() {
        String input = "     ";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assert.assertEquals(expResult,result);
    }

}
