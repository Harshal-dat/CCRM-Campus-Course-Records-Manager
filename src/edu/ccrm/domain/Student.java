package edu.ccrm.domain;

import java.time.LocalDateTime;
import java.util.Objects;

public class Student extends Person {
    public enum Status { ACTIVE, INACTIVE }

    private String registrationNumber;
    private Status status;
    private LocalDateTime deactivatedAt;

    public Student(String id, String registrationNumber, Name fullName, String email) {
        super(id, fullName, email);
        this.registrationNumber = Objects.requireNonNull(registrationNumber, "registrationNumber");
        this.status = Status.ACTIVE;
    }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = Objects.requireNonNull(registrationNumber);
        touch();
    }

    public Status getStatus() { return status; }

    public void deactivate() {
        this.status = Status.INACTIVE;
        this.deactivatedAt = LocalDateTime.now();
        touch();
    }

    public void activate() {
        this.status = Status.ACTIVE;
        this.deactivatedAt = null;
        touch();
    }

    public LocalDateTime getDeactivatedAt() { return deactivatedAt; }

    @Override
    public String getRole() { return "Student"; }

    @Override
    public String getDisplayId() { return registrationNumber; }

    @Override
    public String toString() {
        return super.toString() + ", regNo=" + registrationNumber + ", status=" + status;
    }
}


