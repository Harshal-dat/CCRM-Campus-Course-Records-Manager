package edu.ccrm.service;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Instructor;
import edu.ccrm.domain.Semester;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CourseService {
    private final DataStore store = DataStore.getInstance();

    public Course add(String code, String title, int credits, Instructor instructor, Semester semester, String department) {
        Course c = new Course.Builder()
                .code(code)
                .title(title)
                .credits(credits)
                .instructor(instructor)
                .semester(semester)
                .department(department)
                .build();
        store.courses().put(code, c);
        return c;
    }

    public List<Course> listAll() {
        return store.courses().values().stream()
                .sorted(Comparator.comparing(Course::getCode))
                .collect(Collectors.toList());
    }

    public Optional<Course> findByCode(String code) { return Optional.ofNullable(store.courses().get(code)); }

    public List<Course> searchByDepartment(String dept) {
        return store.courses().values().stream()
                .filter(c -> dept == null || dept.isBlank() || c.getDepartment().equalsIgnoreCase(dept))
                .collect(Collectors.toList());
    }
}


