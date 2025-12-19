# Immutable and Mutable Object Design in Java

## Overview

This project demonstrates how to design **immutable** and **mutable** classes in Java and how to safely compose them using **defensive copying**.

The example models three core domain concepts:

- **Person** → Immutable (identity)
- **PhoneNumber** → Immutable (value object)
- **Address** → Mutable (state that can change)

The design ensures that immutability is preserved even when an immutable class holds a mutable object.

---

## Problem Statement

In Java, immutability can be accidentally broken when an immutable object exposes references to mutable objects.

This project answers:
- How to design a truly immutable class
- How to safely include mutable objects inside immutable ones
- How defensive copying prevents immutability leaks

---

## Class Design

### Person (Immutable)

- Represents a person’s identity
- Cannot be modified after creation
- Protects internal mutable state using defensive copying

**Characteristics:**
- Declared `final`
- All fields are `final`
- No setters
- Defensive copy in constructor and getter

---

### PhoneNumber (Immutable)

- Represents a phone number as a value object
- Equality is based on values, not object identity

**Characteristics:**
- Declared `final`
- All fields are `final`
- No setters
- Overrides `equals()` and `hashCode()`

---

### Address (Mutable)

- Represents physical address details
- Expected to change over time

**Characteristics:**
- Mutable fields
- Public setters
- Copy constructor for defensive copying

---

## Defensive Copying

When an immutable class contains a mutable object, defensive copying is mandatory.

### Constructor Defensive Copy

```java
this.address = new Address(address);

```
Prevents the caller from modifying the internal state after object creation.

### Getter Defensive Copy

```java 
public Address getAddress() {
    return new Address(address);
}
```
Prevents external code from mutating the internal state via the getter.

---

### Immutability in Action

Even though Address is mutable, the Person object remains unchanged:
```java
Address address = new Address("Chennai", "TN", "600001");
Person person = new Person("Aravind", 27, phoneNumber, address);

address.setCity("Bangalore");      // Does NOT affect person
person.getAddress().setCity("Mumbai"); // Does NOT affect person
```

To change the address, a new Person instance must be created.

---

### Key Design Principles Demonstrated

* Immutability by design
* Defensive copying
* Clear separation of identity vs state
* Safe object composition
* Encapsulation of mutable objects

---

### When to Use This Pattern

Recommended when:
* Building thread-safe applications
* Working with concurrent systems
* Implementing event-driven or distributed systems

Use cautiously when:
* Objects require frequent updates
* Working heavily with ORMs without proper configuration

---

## Summary

* Immutable objects are never modified; they are replaced
* Mutable objects represent changeable state
* Defensive copying prevents immutability leaks
* Proper design leads to safer, more maintainable code

---

## Author

**Aravind**
Software Engineer (Java)
