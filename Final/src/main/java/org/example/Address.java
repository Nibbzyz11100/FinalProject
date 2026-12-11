package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Locale;
import java.util.Objects;

@Getter

@ToString
@EqualsAndHashCode
public class Address {
    enum Province {NB, NS, PEI, NL, QC, ON, MB, SK, AB, BC};//YK, NWT, NU aren't provinces but territories
    @Setter
    private int streetNo;
    @Setter
    private String street;
    @Setter
    private String city;
    @Setter
    private Province province;
    private String postalCode;

    /**
     * Checks whether a postal code is 6 characters long and follows the letter-digit pattern (e.g. "A1B2C3").
     *
     * @param postalCode the postal code to check
     * @return true if the postal code has a valid length and format, false otherwise
     */
    public static boolean isPostalCodeValid(String postalCode) {
        boolean hasValidLength = (postalCode.length() == 6);

        String letters = "qwertyuiopasdfghjklzxcvbnm";
        String digits = "1234567890";

        boolean hasValidFormat = true;
        for (int index = 0; index < 6; index++) {
            if (index % 2 == 0) {
                if (letters.contains(postalCode.toLowerCase().substring(index,index+1))) {
                    continue;
                } else {
                    hasValidFormat = false;
                }
            }
            else {
                if (digits.contains(postalCode.substring(index,index+1))) {
                    continue;
                } else {
                    hasValidFormat = false;
                }
            }
        }


        return (hasValidLength && hasValidFormat);
    }

    public Address(int streetNo, String street, String city, Province province,String postalCode ) {

        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        }
        else {
            return;
        }

    }

    public void setPostalCode(String postalCode) {
        this.postalCode = isPostalCodeValid(postalCode)?postalCode:null;
    }



}