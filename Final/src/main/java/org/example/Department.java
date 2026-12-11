package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import util.Util;

@ToString
@Getter
@EqualsAndHashCode
public class Department {
    private String departmentId;
    private String departmentName;
    private static int nextId = 0;

    /**
     * Checks whether a department name only contains letters (any case) and spaces.
     *
     * @param departmentName the department name to check
     * @return true if every character is a letter or a space, false otherwise
     */
    public static boolean isDepartmentNameValid(String departmentName) {

        String allowedCharacters = "qwertyuiopasdfghjklzxcvbnm ";

        for (int index = 0; index < departmentName.length(); index++) {
            if (!allowedCharacters.contains(departmentName.toLowerCase().substring(index, index+1)) ) {
                return false;
             }
        }
        return !(departmentName.isBlank());
    }

    public Department(String departmentName) {
        this.departmentName = isDepartmentNameValid(departmentName) ? Util.toTitleCase(departmentName) : "[null]";
        this.departmentId = isDepartmentNameValid(departmentName) ? String.format("D%02d",++nextId) : "[null]";
    }

    public void setDepartmentName(String departmentName) {
        if(isDepartmentNameValid(departmentName)) {
        this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}