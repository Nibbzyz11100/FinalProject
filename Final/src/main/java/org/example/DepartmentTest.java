package org.example;

import junit.framework.TestCase;
import org.junit.Assert;
import org.junit.Test;

public class DepartmentTest {
    /*
    isDepartmentNameValid
    case 1: general case, letters and a space are accepted ("Computer Science")
    case 2: name containing digits is rejected ("Math101")
    case 3: name containing a special character is rejected ("Art-History")
    case 4: empty string is rejected ("")
    case 5: name made only of spaces is rejected ("     ")
     */

    @Test
    public void isDepartmentNameValid1() {
        String input = "Computer Science";
        boolean expResult = true;
        boolean result = Department.isDepartmentNameValid(input);
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isDepartmentNameValid2() {
        String input = "Math101";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isDepartmentNameValid3() {
        String input = "Art-History";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isDepartmentNameValid4() {
        String input = "";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assert.assertEquals(expResult, result);
    }

    @Test
    public void isDepartmentNameValid5() {
        String input = "     ";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assert.assertEquals(expResult, result);
    }
}