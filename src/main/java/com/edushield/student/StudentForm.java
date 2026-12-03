package com.edushield.student;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentForm {

    @NotBlank(message = "Enter the student's name.")
    private String name;

    @NotBlank(message = "Enter a roll number.")
    private String rollNumber;

    @NotBlank(message = "Choose a year.")
    private String year;

    @NotBlank(message = "Enter a department.")
    private String department;

    @NotBlank(message = "Enter an email address.")
    @Email(message = "Enter a valid email address.")
    private String email;

    @NotNull(message = "Enter an attendance percentage.")
    @DecimalMin(value = "0.0", message = "Attendance must be at least 0%.")
    @DecimalMax(value = "100.0", message = "Attendance cannot exceed 100%.")
    private Double attendance;

    @NotNull(message = "Enter an average mark percentage.")
    @DecimalMin(value = "0.0", message = "Marks must be at least 0%.")
    @DecimalMax(value = "100.0", message = "Marks cannot exceed 100%.")
    private Double averageMarks;

    @NotNull(message = "Enter an assignment completion percentage.")
    @DecimalMin(value = "0.0", message = "Assignment completion must be at least 0%.")
    @DecimalMax(value = "100.0", message = "Assignment completion cannot exceed 100%.")
    private Double assignmentCompletion;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getAttendance() {
        return attendance;
    }

    public void setAttendance(Double attendance) {
        this.attendance = attendance;
    }

    public Double getAverageMarks() {
        return averageMarks;
    }

    public void setAverageMarks(Double averageMarks) {
        this.averageMarks = averageMarks;
    }

    public Double getAssignmentCompletion() {
        return assignmentCompletion;
    }

    public void setAssignmentCompletion(Double assignmentCompletion) {
        this.assignmentCompletion = assignmentCompletion;
    }
}
