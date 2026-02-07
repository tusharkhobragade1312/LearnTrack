
---

## Design Decisions and Clean Code Practices

---

## 1. Why ArrayList was used instead of Array

I used **ArrayList** instead of arrays because:

- The number of students, courses, and enrollments is not fixed
- ArrayList can grow dynamically at runtime
- It provides useful methods like `add()`, `remove()`, and `size()`
- It improves code readability and reduces manual array resizing logic

Using ArrayList keeps the code simple and closer to real-world Java applications.

---

## 2. Use of Static Members and Why

Static members were used in places where shared behavior or shared state was required.

### Examples:

- **IdGenerator class**
  - Static counters for student, course, and enrollment IDs
  - Ensures unique IDs across the application
  - No object creation needed

- **Constants classes**
  - Menu options and fixed messages were declared as `static final`
  - Prevents magic numbers and strings
  - Makes code easier to maintain

Static usage was limited only to utility-like behavior to avoid misuse.

---

## 3. Use of Inheritance and Its Benefits

Inheritance was implemented using a base class:

- **Person** (base class)
- **Student** extends Person

### Benefits gained:
- Common fields like `id`, `firstName`, `lastName`, and `email` are reused
- Reduced code duplication
- Improved readability and structure
- Demonstrated real OOP inheritance usage

Method overriding (`getDisplayName()`) was used to show polymorphism.

---
