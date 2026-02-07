# LearnTrack – Student & Course Management System

## Project Description

LearnTrack is a console-based Student & Course Management System developed using Core Java.
The project is designed to practice and demonstrate fundamental Java concepts such as:

- Object-Oriented Programming (OOP)
- Encapsulation, Inheritance, and Polymorphism
- Packages and layered architecture
- Collections using ArrayList
- Static members and utility classes
- Custom exception handling
- Clean and readable code structure

The system allows an administrator to:
- Manage students
- Manage courses
- Enroll students into courses
- Track enrollment status

All data is stored in memory (no database or file storage) to keep the focus on Java fundamentals.

---

## Project Structure

```
LearnTrack/
├── src/
│   └── com/
│       └── airtribe/
│           └── learntrack/
│               ├── Main.java
│               ├── entity/
│               ├── repository/
│               ├── service/
│               ├── util/
│               ├── exception/
│               ├── constants/
│               └── enums/
│
└── docs/
    ├── Setup_Instructions.md
    ├── JVM_Basics.md
    └── Design_Notes.md
```

---

## Class Diagram

```
                +-------------------+
                |      Person       |
                +-------------------+
                | - id              |
                | - firstName       |
                | - lastName        |
                | - email           |
                +-------------------+
                | + getDisplayName()|
                +-------------------+
                          ▲
                          |
                +-------------------+
                |      Student      |
                +-------------------+
                | - batch           |
                | - active          |
                +-------------------+

+-------------------+        +-------------------+
|      Course       |        |    Enrollment     |
+-------------------+        +-------------------+
| - id              |        | - id              |
| - courseName      |        | - studentId       |
| - description     |        | - courseId        |
| - durationInWeeks |        | - enrollmentDate  |
| - active          |        | - status          |
+-------------------+        +-------------------+

+-------------------+
|  StudentService   |
+-------------------+
| uses StudentRepo  |
+-------------------+

+-------------------+
|  CourseService    |
+-------------------+
| uses CourseRepo   |
+-------------------+

+----------------------+
| EnrollmentService    |
+----------------------+
| uses StudentService  |
| uses CourseService   |
| uses EnrollmentRepo  |
+----------------------+
```

---

## How to Compile and Run

### Step 1: Navigate to src directory
```
cd src
```

### Step 2: Compile the application
```
javac com/airtribe/learntrack/Main.java
```

### Step 3: Run the application
```
java com.airtribe.learntrack.Main
```

---

## Output

The application runs as a menu-driven console program and allows interaction through numbered menu options.

---

## Technologies Used

- Java SE 20
- Core Java (no frameworks)
- Console-based UI

---
<!-- PR submission marker -->

## Author

Tushar Khobragade
