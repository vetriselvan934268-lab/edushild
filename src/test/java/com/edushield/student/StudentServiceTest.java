package com.edushield.student;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentServiceTest {

    private final StudentService studentService = new StudentService();

    @Test
    void calculatesLowMediumAndHighRiskBoundaries() {
        assertEquals(RiskLevel.LOW, assessAt(66).level());
        assertEquals(34, assessAt(66).score());

        assertEquals(RiskLevel.MEDIUM, assessAt(65).level());
        assertEquals(35, assessAt(65).score());
        assertEquals(RiskLevel.MEDIUM, assessAt(41).level());
        assertEquals(59, assessAt(41).score());

        assertEquals(RiskLevel.HIGH, assessAt(40).level());
        assertEquals(60, assessAt(40).score());
    }

    @Test
    void includesOnlyIndicatorsThatNeedAttention() {
        Student student = new Student(
                1, "Test Student", "ST1", "1st Year", "CSE", "test@example.com",
                70, 55, 80, true, LocalDate.now());

        assertEquals(
                java.util.List.of("Attendance below 75%", "Marks below 60%"),
                studentService.assess(student).indicators());
    }

    private RiskAssessment assessAt(double percentage) {
        Student student = new Student(
                1, "Test Student", "ST1", "1st Year", "CSE", "test@example.com",
                percentage, percentage, percentage, true, LocalDate.now());
        return studentService.assess(student);
    }
}
