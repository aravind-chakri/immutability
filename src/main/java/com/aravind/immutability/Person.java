package com.aravind.immutability;

import java.util.Objects;

public final class Person {

    private final String firstName;
    private final String lastName;
    private final int age;
    private final PhoneNumber phoneNumber;
    private final Address address;  // mutable object inside immutable class

    public Person(String firstName, String lastName, int age, PhoneNumber phoneNumber, Address address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.phoneNumber = Objects.requireNonNull(phoneNumber);
        this.address = new Address(Objects.requireNonNull(address)); //defensive copy
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber; // immutable object
    }

    public Address getAddress() {
        return new Address(address); // defensive copy again
    }

    public String toString() {
        return firstName +"(" + age + ") " + phoneNumber;
    }
}
