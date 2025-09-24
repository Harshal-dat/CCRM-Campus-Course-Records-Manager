package edu.ccrm.util;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;

import java.util.Map;
import java.util.stream.Collectors;

public class Reports {
    private final DataStore store = DataStore.getInstance();

    public Map<Grade, Long> gradeDistribution() {
        return store.enrollments().values().stream()
                .map(Enrollment::getGrade)
                .filter(g -> g != null)
                .collect(Collectors.groupingBy(g -> g, Collectors.counting()));
    }
}


