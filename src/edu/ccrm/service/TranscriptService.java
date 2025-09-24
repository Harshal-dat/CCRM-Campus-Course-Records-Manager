package edu.ccrm.service;

import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;

import java.util.List;

public class TranscriptService {
    public double computeGPA(List<Enrollment> enrollments) {
        int totalCredits = enrollments.stream().mapToInt(e -> e.getCourse().getCredits()).sum();
        if (totalCredits == 0) return 0.0;
        double weighted = enrollments.stream()
                .filter(e -> e.getGrade() != null)
                .mapToDouble(e -> e.getCourse().getCredits() * e.getGrade().getPoints())
                .sum();
        return weighted / totalCredits;
    }

    public String renderTranscript(String studentDisplayId, List<Enrollment> enrollments) {
        StringBuilder sb = new StringBuilder();
        sb.append("Transcript for ").append(studentDisplayId).append('\n');
        for (Enrollment e : enrollments) {
            Grade g = e.getGrade();
            sb.append(e.getCourse().getCode()).append(" - ").append(e.getCourse().getTitle())
                    .append(" | ").append(e.getSemester())
                    .append(" | grade=").append(g == null ? "N/A" : g)
                    .append('\n');
        }
        double gpa = computeGPA(enrollments);
        sb.append("GPA: ").append(String.format("%.2f", gpa));
        return sb.toString();
    }
}


