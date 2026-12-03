package com.edushield.student;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {

    private static final double ATTENDANCE_WEIGHT = 0.40;
    private static final double MARKS_WEIGHT = 0.40;
    private static final double ASSIGNMENT_WEIGHT = 0.20;

    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public StudentService() {
        addSample("Ananya Kumar", "ST1001", "1st Year", "CSE", "ananya@example.com", 92, 86, 95);
        addSample("Priya S.", "ST1002", "1st Year", "ECE", "priya@example.com", 88, 79, 90);
        addSample("Karthik R.", "ST1003", "2nd Year", "CSE", "karthik@example.com", 68, 61, 70);
        addSample("Divya M.", "ST1004", "3rd Year", "EEE", "divya@example.com", 83, 75, 88);
        addSample("Suresh P.", "ST1005", "2nd Year", "MECH", "suresh@example.com", 54, 48, 42);
        addSample("Meena K.", "ST1006", "1st Year", "CSE", "meena@example.com", 72, 67, 63);
        addSample("Vikram T.", "ST1007", "3rd Year", "IT", "vikram@example.com", 96, 91, 94);
        addSample("Sneha R.", "ST1008", "2nd Year", "ECE", "sneha@example.com", 77, 72, 81);
        addSample("Jeeva M.", "ST1009", "1st Year", "MECH", "jeeva@example.com", 62, 56, 58);
        addSample("Lakshmi V.", "ST1010", "3rd Year", "IT", "lakshmi@example.com", 89, 84, 92);
    }

    public List<Student> findAll() {
        return students.values().stream()
                .sorted(Comparator.comparingLong(Student::id))
                .toList();
    }

    public Student add(StudentForm form) {
        boolean duplicateRollNumber = students.values().stream()
                .anyMatch(student -> student.rollNumber().equalsIgnoreCase(form.getRollNumber().trim()));
        if (duplicateRollNumber) {
            throw new DuplicateRollNumberException(form.getRollNumber());
        }

        long id = nextId.getAndIncrement();
        Student student = new Student(
                id,
                form.getName().trim(),
                form.getRollNumber().trim(),
                form.getYear().trim(),
                form.getDepartment().trim(),
                form.getEmail().trim(),
                form.getAttendance(),
                form.getAverageMarks(),
                form.getAssignmentCompletion(),
                true,
                LocalDate.now());
        students.put(id, student);
        return student;
    }

    public RiskAssessment assess(Student student) {
        int score = (int) Math.round(
                (100 - student.attendance()) * ATTENDANCE_WEIGHT
                        + (100 - student.averageMarks()) * MARKS_WEIGHT
                        + (100 - student.assignmentCompletion()) * ASSIGNMENT_WEIGHT);

        RiskLevel level = score >= 60 ? RiskLevel.HIGH : score >= 35 ? RiskLevel.MEDIUM : RiskLevel.LOW;
        List<String> indicators = new java.util.ArrayList<>();
        if (student.attendance() < 75) {
            indicators.add("Attendance below 75%");
        }
        if (student.averageMarks() < 60) {
            indicators.add("Marks below 60%");
        }
        if (student.assignmentCompletion() < 70) {
            indicators.add("Assignment completion below 70%");
        }
        if (indicators.isEmpty()) {
            indicators.add("No key indicators flagged");
        }

        String recommendation = switch (level) {
            case HIGH -> "Schedule a one-to-one support meeting";
            case MEDIUM -> "Check in and agree on a study plan";
            case LOW -> "Continue regular progress check-ins";
        };
        return new RiskAssessment(score, level, List.copyOf(indicators), recommendation);
    }

    private void addSample(
            String name,
            String rollNumber,
            String year,
            String department,
            String email,
            double attendance,
            double marks,
            double assignments) {
        long id = nextId.getAndIncrement();
        students.put(id, new Student(id, name, rollNumber, year, department, email,
                attendance, marks, assignments, true, LocalDate.now().minusDays(id * 3)));
    }
}
