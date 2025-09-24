package edu.ccrm.config;

import edu.ccrm.domain.*;

import java.util.*;

public final class DataStore {
    private static final DataStore INSTANCE = new DataStore();

    private final Map<String, Student> students = new HashMap<>(); // key: student id
    private final Map<String, Instructor> instructors = new HashMap<>();
    private final Map<String, Course> courses = new HashMap<>(); // key: course code
    private final Map<String, Enrollment> enrollments = new HashMap<>(); // key: enrollment id

    private DataStore() { }

    public static DataStore getInstance() { return INSTANCE; }

    public Map<String, Student> students() { return students; }
    public Map<String, Instructor> instructors() { return instructors; }
    public Map<String, Course> courses() { return courses; }
    public Map<String, Enrollment> enrollments() { return enrollments; }
}


