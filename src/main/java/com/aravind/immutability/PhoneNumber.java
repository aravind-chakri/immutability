package com.aravind.immutability;

import java.util.Objects;

public final class PhoneNumber {

    private final String countryCode;
    private final String number;

    public PhoneNumber(String countryCode, String number) {
        if(countryCode == null || number == null) {
            throw new IllegalArgumentException("Phone number details are null");
        }
        this.countryCode = countryCode;
        this.number = number;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getNumber() {
        return this.number;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof PhoneNumber)) return false;
        PhoneNumber that = (PhoneNumber) o;
        return countryCode.equals(that.countryCode)
                && number.equals(that.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(countryCode, number);
    }

    @Override
    public String toString() {
        return countryCode + "-" + number;
    }
}
