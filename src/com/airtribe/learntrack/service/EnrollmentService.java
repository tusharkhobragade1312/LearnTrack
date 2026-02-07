package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.enrollmentRepository = new EnrollmentRepository();
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {

        Student student = studentService.getStudentById(studentId);
        Course course = courseService.getCourseById(courseId);

        if (!student.isActive()) {
            throw new IllegalStateException("Cannot enroll inactive student.");
        }

        if (!course.isActive()) {
            throw new IllegalStateException("Cannot enroll into inactive course.");
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) {

        // Validate student exists
        studentService.getStudentById(studentId);

        List<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollmentRepository.findAll()) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }
        return result;
    }

    public Enrollment getEnrollmentById(int enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment not found with ID: " + enrollmentId);
        }
        return enrollment;
    }

    public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus status) {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        enrollment.setStatus(status);
    }
}
