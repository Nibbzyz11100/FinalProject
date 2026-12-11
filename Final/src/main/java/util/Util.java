package util;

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
        if (str.isEmpty()){
            return "";
        }
        String titleCased = str.substring(0,1).toUpperCase();

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) != ' ' && str.charAt(i-1)== ' ') {
                titleCased += str.substring(i,i+1).toUpperCase();
            }
            else {
                titleCased += str.substring(i,i+1).toLowerCase();
            }
        }

        return titleCased;
    }


}