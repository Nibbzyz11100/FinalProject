package org.example;

import junit.framework.TestCase;
import org.junit.Assert;
import org.junit.Test;

public class AddressTest {
    /*
    isPostalCodeValid
    case 1: general case, valid uppercase postal code is accepted ("A1B2C3")
    case 2: valid postal code in lowercase is accepted ("a1b2c3")
    case 3: digits and letters in swapped positions are rejected ("1A2B3C")
    case 4: too short, 5 characters, is rejected ("A1B2C")
    case 5: too long, 7 characters, is rejected ("A1B2C3D")
    case 6: empty string is rejected ("")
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