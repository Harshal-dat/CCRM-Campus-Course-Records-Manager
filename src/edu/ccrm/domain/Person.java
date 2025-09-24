package edu.ccrm.domain;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class Person {
    private final String id; // assertion: non-null
    private Name fullName;
    private String email;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    protected Person(String id, Name fullName, String email) {
        assert id != null && !id.isBlank() : "id must be non-null"; // assertion demo
        this.id = Objects.requireNonNull(id, "id");
        this.fullName = Objects.requireNonNull(fullName, "fullName");
        this.email = Objects.requireNonNull(email, "email");
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public String getId() { return id; }
    public Name getFullName() { return fullName; }
    public void setFullName(Name fullName) { this.fullName = Objects.requireNonNull(fullName); touch(); }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = Objects.requireNonNull(email); touch(); }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    protected void touch() { this.updatedAt = LocalDateTime.now(); }

    public abstract String getRole();
    public abstract String getDisplayId();

    @Override
    public String toString() {
        return getRole() + "{" +
                "id='" + id + '\'' +
                ", name='" + fullName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}


