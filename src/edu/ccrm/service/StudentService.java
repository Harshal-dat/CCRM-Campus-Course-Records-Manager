package edu.ccrm.service;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Name;
import edu.ccrm.domain.Student;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class StudentService {
    private final DataStore store = DataStore.getInstance();

    public Student add(String regNo, Name name, String email) {
        String id = UUID.randomUUID().toString();
        Student s = new Student(id, regNo, name, email);
        store.students().put(id, s);
        return s;
    }

    public List<Student> listAll() {
        return store.students().values().stream()
                .sorted(Comparator.comparing(Student::getRegistrationNumber))
                .collect(Collectors.toList());
    }

    public Optional<Student> findByRegNo(String regNo) {
        return store.students().values().stream()
                .filter(s -> s.getRegistrationNumber().equalsIgnoreCase(regNo))
                .findFirst();
    }
}


