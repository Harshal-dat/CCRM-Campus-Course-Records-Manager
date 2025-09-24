package edu.ccrm.service;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class EnrollmentService {
    private static final int MAX_CREDITS_PER_SEMESTER = 24;
    private final DataStore store = DataStore.getInstance();

    public Enrollment enroll(Student student, Course course, Semester semester) {
        // business rule: max credits per semester
        int currentCredits = store.enrollments().values().stream()
                .filter(e -> e.getStudent().getId().equals(student.getId()) && e.getSemester() == semester)
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();
        if (currentCredits + course.getCredits() > MAX_CREDITS_PER_SEMESTER) {
            throw new IllegalArgumentException("Max credit limit exceeded");
        }
        boolean duplicate = store.enrollments().values().stream()
                .anyMatch(e -> e.getStudent().getId().equals(student.getId()) && e.getCourse().getCode().equals(course.getCode()) && e.getSemester() == semester);
        if (duplicate) {
            throw new IllegalStateException("Duplicate enrollment");
        }
        Enrollment en = new Enrollment(UUID.randomUUID().toString(), student, course, semester);
        store.enrollments().put(en.getId(), en);
        return en;
    }

    public void recordGrade(Enrollment enrollment, double marks, Grade grade) {
        enrollment.recordMarks(marks, grade);
    }

    public List<Enrollment> ofStudent(Student s) {
        return store.enrollments().values().stream()
                .filter(e -> e.getStudent().getId().equals(s.getId()))
                .collect(Collectors.toList());
    }
}


