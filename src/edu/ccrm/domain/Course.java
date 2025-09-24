package edu.ccrm.domain;

import java.util.Objects;

public class Course {
    private final String code;
    private String title;
    private int credits;
    private Instructor instructor;
    private Semester semester;
    private String department;

    // Inner class example: simple info view tied to outer instance
    public class InfoView {
        public String describe() {
            return code + " - " + title + " (" + credits + " cr) [" + semester + "]";
        }
    }

    public static class Builder { // static nested Builder
        private String code;
        private String title;
        private int credits;
        private Instructor instructor;
        private Semester semester;
        private String department;

        public Builder code(String code) { this.code = code; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder credits(int credits) { this.credits = credits; return this; }
        public Builder instructor(Instructor instructor) { this.instructor = instructor; return this; }
        public Builder semester(Semester semester) { this.semester = semester; return this; }
        public Builder department(String department) { this.department = department; return this; }

        public Course build() {
            Objects.requireNonNull(code, "code");
            Objects.requireNonNull(title, "title");
            if (credits < 0 || credits > 6) throw new IllegalArgumentException("credits must be 0..6");
            Objects.requireNonNull(semester, "semester");
            return new Course(code, title, credits, instructor, semester, department);
        }
    }

    private Course(String code, String title, int credits, Instructor instructor, Semester semester, String department) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.instructor = instructor;
        this.semester = semester;
        this.department = department;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }
    public Semester getSemester() { return semester; }
    public void setSemester(Semester semester) { this.semester = semester; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public InfoView view() { return new InfoView(); }

    @Override
    public String toString() {
        return code + ": " + title + ", credits=" + credits + ", dept=" + department + ", semester=" + semester;
    }
}


