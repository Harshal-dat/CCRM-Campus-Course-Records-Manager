package edu.ccrm.domain;

import java.util.Objects;

// Immutable value object
public final class Name {
    private final String firstName;
    private final String middleName;
    private final String lastName;

    public Name(String firstName, String middleName, String lastName) {
        this.firstName = Objects.requireNonNull(firstName, "firstName");
        this.middleName = middleName; // optional
        this.lastName = Objects.requireNonNull(lastName, "lastName");
    }

    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getLastName() { return lastName; }

    public String getFull() {
        return middleName == null || middleName.isBlank()
                ? firstName + " " + lastName
                : firstName + " " + middleName + " " + lastName;
    }

    @Override
    public String toString() {
        return getFull();
    }
}


