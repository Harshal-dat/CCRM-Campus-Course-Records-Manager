## Campus Course & Records Manager (CCRM)

Console-based Java SE application to manage students, courses, enrollments, grades, transcripts, and file operations (import/export/backup). Demonstrates OOP fundamentals, interfaces/abstract classes, enums, nested/inner classes, lambdas/streams, NIO.2, Date/Time API, exceptions, recursion, and design patterns (Singleton & Builder).

### How to Run (Linux/Mac/WSL)

Prerequisites: JDK 17+ in PATH.

```bash
javac -version
java -version
```

Compile and run from repo root:

```bash
find src -name "*.java" > sources.txt && javac @sources.txt -d out && java -cp out edu.ccrm.cli.Main
```

### Project Structure

```
src/
  edu/ccrm/cli/Main.java
  edu/ccrm/config/(AppConfig.java, DataStore.java)
  edu/ccrm/domain/(Person, Student, Instructor, Course, Enrollment, Grade, Semester, Name)
  edu/ccrm/service/(StudentService, CourseService, EnrollmentService, TranscriptService)
  edu/ccrm/io/(ImportExportService, BackupService)
  edu/ccrm/util/(RecursionUtil, Reports)
test-data/
screenshots/
```

### Evolution of Java (very short)

- 1995: Java 1.0 (Write Once, Run Anywhere)
- 2004: Java 5 (Generics, Enums, Annotations)
- 2011: Java 7 (NIO.2)
- 2014: Java 8 (Lambdas, Streams, Date/Time API)
- 2017+: 9–17 (Modules, var, switch enhancements, records, text blocks)

### Java ME vs SE vs EE (overview)

- Java ME: Embedded/mobile constrained devices; smaller libraries, CLDC/MIDP.
- Java SE: Standard Edition for desktop/server apps; core APIs (Collections, I/O, Concurrency, Streams, NIO.2).
- Java EE/Jakarta EE: Enterprise features (Servlets, JPA, CDI, JMS) atop SE; scalable, distributed apps.

### JDK vs JRE vs JVM

- JDK: Developer toolkit (compiler `javac`, tools, JRE). Used to build/run apps.
- JRE: Runtime (JVM + standard libraries) to run Java apps.
- JVM: Virtual machine that executes bytecode; platform-independent execution engine.

They interact as: You write Java code → `javac` compiles to bytecode → JVM in the JRE executes it. The JDK bundles both compiler and runtime.

### Windows Install Steps (summary)

1. Download JDK 17+ from vendor (Oracle/Adoptium/Corretto).
2. Install; set JAVA_HOME and update PATH to include `%JAVA_HOME%\bin`.
3. Verify with `java -version` and `javac -version`.
4. Screenshots are in `screenshots/`.

### Eclipse IDE Setup (summary)

1. File → New → Java Project → Name: `ccrm` → Finish.
2. Create `src/edu/ccrm/...` packages and classes.
3. Run → Run Configurations → Java Application → Main class: `edu.ccrm.cli.Main`.
4. Screenshots are in `screenshots/`.

### Syllabus Mapping (will be filled as code grows)

| Topic | File/Class/Method |
|---|---|
| Encapsulation | edu.ccrm.domain.Student (private fields + getters/setters) |
| Inheritance | edu.ccrm.domain.Person → Student/Instructor |
| Abstraction | edu.ccrm.domain.Person (abstract) |
| Polymorphism | services & transcript printing via base types |
| Enums | edu.ccrm.domain.Semester, Grade |
| Builder | edu.ccrm.domain.Course.Builder |
| Singleton | edu.ccrm.config.AppConfig, edu.ccrm.config.DataStore |
| NIO.2 | `ImportExportService` (read/write), `BackupService` (walk/copy) |
| Streams | Filters/search in services; `Reports.gradeDistribution()` |
| Recursion | edu.ccrm.util.RecursionUtil.totalSize |

### Assertions

Enable assertions when running to check invariants:

```bash
java -ea -cp out edu.ccrm.cli.Main
```

### Screenshots

![Eclipse1](screenshots/Eclipse1.png)
![Eclipse2](screenshots/Eclipse2.png)
![Eclipse3](screenshots/Eclipse3.png)
![Eclipse4](screenshots/Eclipse4.png)
![Eclipse5](screenshots/Eclipse5.png)
![Eclipse6](screenshots/Eclipse6.png)
![GenerateReports](screenshots/GenerateReports%20.png)
![JDK1](screenshots/JDK1.png)
![JDK2](screenshots/JDK2.png)
![JDK3](screenshots/JDK3.png)
![JDK4](screenshots/JDK4.png)
![ManageCourses](screenshots/ManageCourses.png)
![ManageEnrollments](screenshots/ManageEnrollments.png)
![ManageStudents](screenshots/ManageStudents%20.png)
![MenuPage](screenshots/MenuPage%20.png)


