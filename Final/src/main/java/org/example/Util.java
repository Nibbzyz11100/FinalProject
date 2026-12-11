package org.example;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;

public class Util {
    /**
     * Converts a space-separated string to title case, with each word starting upper case and the rest lower case.
     *
     * @param str the string to convert
     * @return the title-cased string
     */
    public static String toTitleCase(String str) {
        String titleCased = str.substring(0,1).toUpperCase();

        for (int index = 1; index < str.length(); index++) {
            if (str.substring(index,index+1).equals(" ")) {
                titleCased += " ";
                titleCased += str.substring(index+1,index+2).toUpperCase();
                ++index;
            }else {
                titleCased += str.substring(index,index+1).toLowerCase();
            }
        }
        return titleCased;
    }


}