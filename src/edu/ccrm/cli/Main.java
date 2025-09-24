package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.io.BackupService;
import edu.ccrm.io.ImportExportService;
import edu.ccrm.util.RecursionUtil;
import edu.ccrm.util.Reports;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.EnrollmentService;
import edu.ccrm.service.StudentService;
import edu.ccrm.service.TranscriptService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        config.initialize();

        printPlatformNote();
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();
        TranscriptService transcriptService = new TranscriptService();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) { // while loop demo
                printMenu();
                String choice = scanner.nextLine().trim();
                switch (choice) { // switch demo
                    case "1":
                        manageStudents(scanner, studentService);
                        break; // break demo
                    case "2":
                        manageCourses(scanner, courseService);
                        break;
                    case "3":
                        handleEnrollmentAndGrades(scanner, studentService, courseService, enrollmentService, transcriptService);
                        break;
                    case "4":
                        handleImportExport(scanner);
                        break;
                    case "5":
                        handleBackupAndSize();
                        break;
                    case "6":
                        handleReports();
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                        continue; // continue demo
                }
            }
        }

        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== Campus Course & Records Manager (CCRM) ===");
        System.out.println("1) Manage Students");
        System.out.println("2) Manage Courses");
        System.out.println("3) Enrollment & Grades");
        System.out.println("4) Import/Export Data");
        System.out.println("5) Backup & Show Backup Size");
        System.out.println("6) Reports");
        System.out.println("0) Exit");
        System.out.print("Enter choice: ");
    }

    private static void printPlatformNote() {
        System.out.println("Note: Java SE vs ME vs EE -> SE is core platform; ME is for embedded/mobile; EE (Jakarta EE) adds enterprise APIs on top of SE.");
    }

    private static void manageStudents(Scanner scanner, StudentService studentService) {
        System.out.println("1) Add student  2) List students");
        String ch = scanner.nextLine().trim();
        if ("1".equals(ch)) {
            System.out.print("RegNo: ");
            String reg = scanner.nextLine().trim();
            System.out.print("First name: ");
            String fn = scanner.nextLine().trim();
            System.out.print("Last name: ");
            String ln = scanner.nextLine().trim();
            System.out.print("Email: ");
            String email = scanner.nextLine().trim();
            Student s = studentService.add(reg, new Name(fn, null, ln), email);
            System.out.println("Added: " + s);
        } else {
            List<Student> list = studentService.listAll();
            list.forEach(System.out::println);
        }
    }

    private static void manageCourses(Scanner scanner, CourseService courseService) {
        System.out.println("1) Add course  2) List courses");
        String ch = scanner.nextLine().trim();
        if ("1".equals(ch)) {
            System.out.print("Code: ");
            String code = scanner.nextLine().trim();
            System.out.print("Title: ");
            String title = scanner.nextLine().trim();
            System.out.print("Credits (0-6): ");
            int credits = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Semester (SPRING/SUMMER/FALL): ");
            Semester sem = Semester.valueOf(scanner.nextLine().trim().toUpperCase());
            System.out.print("Department: ");
            String dept = scanner.nextLine().trim();
            Course c = courseService.add(code, title, credits, null, sem, dept);
            System.out.println("Added: " + c);
        } else {
            List<Course> list = courseService.listAll();
            list.forEach(c -> System.out.println(c.view().describe()));
        }
    }

    private static void handleEnrollmentAndGrades(
            Scanner scanner,
            StudentService studentService,
            CourseService courseService,
            EnrollmentService enrollmentService,
            TranscriptService transcriptService) {
        System.out.println("1) Enroll  2) Record Grade  3) Print Transcript");
        String ch = scanner.nextLine().trim();
        switch (ch) {
            case "1": {
                System.out.print("Student RegNo: ");
                String reg = scanner.nextLine().trim();
                System.out.print("Course Code: ");
                String code = scanner.nextLine().trim();
                System.out.print("Semester (SPRING/SUMMER/FALL): ");
                Semester sem = Semester.valueOf(scanner.nextLine().trim().toUpperCase());
                Student s = studentService.findByRegNo(reg).orElseThrow(() -> new IllegalArgumentException("Student not found"));
                Course c = courseService.findByCode(code).orElseThrow(() -> new IllegalArgumentException("Course not found"));
                var en = enrollmentService.enroll(s, c, sem);
                System.out.println("Enrolled: " + en);
                break;
            }
            case "2": {
                System.out.print("Student RegNo: ");
                String reg = scanner.nextLine().trim();
                var s = studentService.findByRegNo(reg).orElseThrow(() -> new IllegalArgumentException("Student not found"));
                var list = enrollmentService.ofStudent(s);
                for (int i = 0; i < list.size(); i++) {
                    System.out.println((i+1) + ") " + list.get(i));
                }
                if (list.isEmpty()) { System.out.println("No enrollments."); return; }
                System.out.print("Pick #: ");
                int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
                var en = list.get(idx);
                System.out.print("Marks: ");
                double marks = Double.parseDouble(scanner.nextLine().trim());
                System.out.print("Grade (S/A/B/C/D/E/F/I): ");
                Grade g = Grade.valueOf(scanner.nextLine().trim().toUpperCase());
                enrollmentService.recordGrade(en, marks, g);
                System.out.println("Recorded.");
                break;
            }
            case "3": {
                System.out.print("Student RegNo: ");
                String reg = scanner.nextLine().trim();
                var s = studentService.findByRegNo(reg).orElseThrow(() -> new IllegalArgumentException("Student not found"));
                var list = enrollmentService.ofStudent(s);
                String txt = transcriptService.renderTranscript(s.getDisplayId(), list);
                System.out.println(txt);
                break;
            }
            default: System.out.println("Invalid option");
        }
    }

    private static void handleImportExport(Scanner scanner) {
        ImportExportService svc = new ImportExportService();
        System.out.println("1) Import Students  2) Import Courses  3) Export Students  4) Export Courses");
        String ch = scanner.nextLine().trim();
        try {
            switch (ch) {
                case "1":
                    System.out.print("Path to students CSV: ");
                    java.nio.file.Path sf = java.nio.file.Path.of(scanner.nextLine().trim());
                    svc.importStudents(sf);
                    System.out.println("Imported students.");
                    break;
                case "2":
                    System.out.print("Path to courses CSV: ");
                    java.nio.file.Path cf = java.nio.file.Path.of(scanner.nextLine().trim());
                    svc.importCourses(cf);
                    System.out.println("Imported courses.");
                    break;
                case "3":
                    var sOut = svc.exportStudents();
                    System.out.println("Exported: " + sOut);
                    break;
                case "4":
                    var cOut = svc.exportCourses();
                    System.out.println("Exported: " + cOut);
                    break;
                default:
                    System.out.println("Invalid option");
            }
        } catch (Exception e) {
            System.out.println("I/O error: " + e.getMessage());
        }
    }

    private static void handleBackupAndSize() {
        BackupService bs = new BackupService();
        try {
            var dest = bs.backupExports();
            long size = RecursionUtil.totalSize(dest);
            System.out.println("Backed up to: " + dest);
            System.out.println("Total size (bytes): " + size);
        } catch (Exception e) {
            System.out.println("Backup error: " + e.getMessage());
        }
    }

    private static void handleReports() {
        Reports reports = new Reports();
        var map = reports.gradeDistribution();
        System.out.println("GPA/Grade distribution (count by grade):");
        map.forEach((g,c) -> System.out.println(g + " -> " + c));
    }
}


