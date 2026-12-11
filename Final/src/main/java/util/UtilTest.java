package util;

import org.junit.Assert;
import org.junit.Test;

public class UtilTest {
    /*
    case 1: general case ("bingus dingus")
    case 2: all uppercase ("COMPUTER SCIENCE AND MATH")
    case 3: single character ("a")
    case 4: trailing space, must not throw ("hello ")
    case 5: double space, both words capitalized ("a  b")
    case 6: empty string ("")
     */

    @Test
    public void toTitleCase1() {
        String input = "bingus dingus";
        String expResult = "Bingus Dingus";
        String result = Util.toTitleCase(input);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void toTitleCase2() {
        String input = "COMPUTER SCIENCE AND MATH";
        String expResult = "Computer Science And Math";
        String result = Util.toTitleCase(input);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void toTitleCase3() {
        String input = "a";
        String expResult = "A";
        String result = Util.toTitleCase(input);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void toTitleCase4() {
        String input = "hello   ";
        String expResult = "Hello   ";
        String result = Util.toTitleCase(input);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void toTitleCase5() {
        String input = "a  b";
        String expResult = "A  B";
        String result = Util.toTitleCase(input);
        Assert.assertEquals(expResult,result);
    }
    @Test
    public void toTitleCase6() {
        String input = "";
        String expResult = "";
        String result = Util.toTitleCase(input);
        Assert.assertEquals(expResult,result);
    }

}
