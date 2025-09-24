package edu.ccrm.domain;

import java.time.LocalDateTime;
import java.util.Objects;

public class Enrollment {
    private final String id;
    private final Student student;
    private final Course course;
    private final Semester semester;
    private final LocalDateTime enrolledAt;
    private Grade grade;
    private Double marks;

    public Enrollment(String id, Student student, Course course, Semester semester) {
        this.id = Objects.requireNonNull(id);
        this.student = Objects.requireNonNull(student);
        this.course = Objects.requireNonNull(course);
        this.semester = Objects.requireNonNull(semester);
        this.enrolledAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public Semester getSemester() { return semester; }
    public LocalDateTime getEnrolledAt() { return enrolledAt; }
    public Grade getGrade() { return grade; }
    public Double getMarks() { return marks; }

    public void recordMarks(double marks, Grade grade) {
        this.marks = marks;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "id='" + id + '\'' +
                ", student=" + student.getDisplayId() +
                ", course=" + course.getCode() +
                ", semester=" + semester +
                ", marks=" + marks +
                ", grade=" + grade +
                '}';
    }
}


