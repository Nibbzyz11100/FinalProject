package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Objects;

@ToString
@Getter
public class Department {
    private String deparmentId;
    @Setter
    private String departmentName;
    private static int nextId = 0;

    public static boolean isDepartmentNameValid(String departmentName) {
        String alphabet = "qwertyuiopasdfghjklzxcvbnm ";

        for (int i = 0; i < departmentName.length(); i++) {
            if (!alphabet.contains(departmentName.toLowerCase().substring(i, i+1))) {
                return false;
            }
        }
        return true;
    }

    public Department(String departmentName) {
        this.departmentName = isDepartmentNameValid(departmentName) ? departmentName : null;
        this.deparmentId = isDepartmentNameValid(departmentName) ? String.format("%02d",++nextId) : null;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return Objects.equals(deparmentId, that.deparmentId) && Objects.equals(departmentName, that.departmentName);
    }
}
