package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Locale;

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

    public static boolean isPostalCodeValid(String postalCode) {
        boolean lengthCheck = (postalCode.length() == 6);

        String alphabet = "qwertyuiopasdfghjklzxcvbnm";
        String numbers = "1234567890";

        boolean formatCheck = true;
        for (int i = 0; i < 6; i++) {
            if (i % 2 == 0) {
                if (alphabet.contains(postalCode.toLowerCase().substring(i,i+1))) {
                    continue;
                } else {
                    formatCheck = false;
                }
            }
            else {
                if (numbers.contains(postalCode.substring(i,i+1))) {
                    continue;
                } else {
                    formatCheck = false;
                }
            }
        }


        return (lengthCheck && formatCheck);
    }

    public Address(int streetNo, String street, String city, Province province,String postalCode ) {

        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode;
        }
        else {
            return;
        }

    }

    public void setPostalCode(String postalCode) {
        this.postalCode = isPostalCodeValid(postalCode)?postalCode:null;
    }
}
