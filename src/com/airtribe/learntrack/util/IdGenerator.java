package com.airtribe.learntrack.util;

public class IdGenerator {

    private static int studentIdCounter = 1;
    private static int courseIdCounter = 101;
    private static int enrollmentIdCounter = 5001;

    private IdGenerator() {
        // prevent instantiation
    }

    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }
}
