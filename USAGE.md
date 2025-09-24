## Usage

### Build & Run

```bash
find src -name "*.java" > sources.txt && javac @sources.txt -d out && java -ea -cp out edu.ccrm.cli.Main
```

### Sample Data

- Students CSV: `test-data/students.csv`
- Courses CSV: `test-data/courses.csv`

### CLI Walkthrough

1. Import → 1) Import Students → path: `test-data/students.csv`
2. Import → 2) Import Courses → path: `test-data/courses.csv`
3. Enrollment → 1) Enroll a student into a course
4. Enrollment → 2) Record Grade
5. Enrollment → 3) Print Transcript
6. Export → 3) Export Students, 4) Export Courses
7. Backup → Copies `exports/` into timestamped `backups/` and prints recursive size


