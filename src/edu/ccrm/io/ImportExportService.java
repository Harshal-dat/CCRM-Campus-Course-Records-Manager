package edu.ccrm.io;

import edu.ccrm.config.AppConfig;
import edu.ccrm.config.DataStore;
import edu.ccrm.domain.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

public class ImportExportService {
    private final AppConfig config = AppConfig.getInstance();
    private final DataStore store = DataStore.getInstance();

    public void importStudents(Path file) throws IOException {
        // CSV: regNo,firstName,lastName,email
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        var svc = new edu.ccrm.service.StudentService();
        for (String line : lines) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] parts = line.split(",");
            if (parts.length < 4) continue;
            svc.add(parts[0].trim(), new Name(parts[1].trim(), null, parts[2].trim()), parts[3].trim());
        }
    }

    public void importCourses(Path file) throws IOException {
        // CSV: code,title,credits,semester,department
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        var svc = new edu.ccrm.service.CourseService();
        for (String line : lines) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] p = line.split(",");
            if (p.length < 5) continue;
            String code = p[0].trim();
            String title = p[1].trim();
            int credits = Integer.parseInt(p[2].trim());
            Semester sem = Semester.valueOf(p[3].trim().toUpperCase());
            String dept = p[4].trim();
            svc.add(code, title, credits, null, sem, dept);
        }
    }

    public Path exportStudents() throws IOException {
        Path out = config.getExportDirectory().resolve("students.csv");
        List<String> lines = store.students().values().stream()
                .map(s -> String.join(",",
                        s.getRegistrationNumber(),
                        s.getFullName().getFirstName(),
                        s.getFullName().getLastName(),
                        s.getEmail()))
                .collect(Collectors.toList());
        Files.write(out, lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        return out;
    }

    public Path exportCourses() throws IOException {
        Path out = config.getExportDirectory().resolve("courses.csv");
        List<String> lines = store.courses().values().stream()
                .map(c -> String.join(",",
                        c.getCode(), c.getTitle(), String.valueOf(c.getCredits()), c.getSemester().name(), c.getDepartment()))
                .collect(Collectors.toList());
        Files.write(out, lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        return out;
    }
}


