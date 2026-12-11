package org.example;

import junit.framework.TestCase;
import org.junit.Assert;
import org.junit.Test;

public class AddressTest {
    /*
    case 1: general case, valid postal code ("A1B2C3")
    case 2: lowercase letters ("a1b2c3")
    case 3: digits and letters swapped ("1A2B3C")
    case 4: too short ("A1B2C")
    case 5: too long ("A1B2C3D")
    case 6: empty string ("")
     */

    @Test
    public void isPostalCodeValid1() {
        String input = "A1B2C3";
        boolean expResult = true;
        boolean result = Address.isPostalCodeValid(input);
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void isPostalCodeValid2() {
        String input = "a1b2c3";
        boolean expResult = true;
        boolean result = Address.isPostalCodeValid(input);
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void isPostalCodeValid3() {
        String input = "1A2B3C";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void isPostalCodeValid4() {
        String input = "A1B2C";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void isPostalCodeValid5() {
        String input = "A1B2C3D";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        Assert.assertEquals(expResult, result);
    }
    @Test
    public void isPostalCodeValid6() {
        String input = "";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        Assert.assertEquals(expResult, result);
    }


}
