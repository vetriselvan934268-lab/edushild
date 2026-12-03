package com.edushield.student;

import java.time.LocalDate;

public record Student(
        long id,
        String name,
        String rollNumber,
        String year,
        String department,
        String email,
        double attendance,
        double averageMarks,
        double assignmentCompletion,
        boolean active,
        LocalDate enrolledOn) {
}
