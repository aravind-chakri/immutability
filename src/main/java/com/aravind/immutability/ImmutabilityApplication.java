package com.aravind.immutability;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


public class ImmutabilityApplication {

	public static void main(String[] args) {
		Address address = new Address("Hyderabad", "Telangana", "500084");

        PhoneNumber phoneNumber = new PhoneNumber("91", "8712442056");

        Person person = new Person("Aravind", "Dangeti", 27, phoneNumber, address);
        System.out.println(person);
        System.out.println("First Name: " + person.getFirstName());
        System.out.println("LastName: " + person.getLastName());
        System.out.println("age: " + person.getAge());
        System.out.println("Phone Number: " + person.getPhoneNumber());
        System.out.println(person.getPhoneNumber().equals(phoneNumber));
        System.out.println("Before Address Change: " + person.getAddress());
        address.setCity("Bangalore");
        System.out.println("After Address Change: " + person.getAddress());
	}
}
