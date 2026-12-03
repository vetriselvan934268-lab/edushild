package com.edushield.web;

import com.edushield.student.DuplicateRollNumberException;
import com.edushield.student.RiskLevel;
import com.edushield.student.Student;
import com.edushield.student.StudentForm;
import com.edushield.student.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
public class DashboardController {

    private final StudentService studentService;

    public DashboardController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String home(Model model) {
        return showDashboard("dashboard", model, new StudentForm());
    }

    @GetMapping("/students")
    public String students(Model model) {
        return showDashboard("students", model, new StudentForm());
    }

    @GetMapping("/prediction")
    public String predictions(Model model) {
        return showDashboard("prediction", model, new StudentForm());
    }

    @PostMapping("/students")
    public String addStudent(
            @Valid @ModelAttribute("studentForm") StudentForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        if (!bindingResult.hasErrors()) {
            try {
                studentService.add(form);
                redirectAttributes.addFlashAttribute("successMessage", "Student added successfully.");
                return "redirect:/students";
            } catch (DuplicateRollNumberException exception) {
                bindingResult.rejectValue("rollNumber", "duplicate", exception.getMessage());
            }
        }

        showDashboard("students", model, form);
        model.addAttribute("openStudentDialog", true);
        return "dashboard";
    }

    private String showDashboard(String section, Model model, StudentForm form) {
        List<Student> students = studentService.findAll();
        model.addAttribute("students", students);
        model.addAttribute("riskAssessments", students.stream().map(studentService::assess).toList());
        model.addAttribute("totalStudents", students.size());
        model.addAttribute("activeStudents", students.stream().filter(Student::active).count());
        model.addAttribute("atRiskStudents", students.stream()
                .filter(student -> studentService.assess(student).level() != RiskLevel.LOW).count());
        model.addAttribute("highRiskStudents", students.stream()
                .filter(student -> studentService.assess(student).level() == RiskLevel.HIGH).count());
        model.addAttribute("newThisMonth", students.stream()
                .filter(student -> student.enrolledOn().getMonth() == LocalDate.now().getMonth()
                        && student.enrolledOn().getYear() == LocalDate.now().getYear())
                .count());
        model.addAttribute("studentForm", form);
        model.addAttribute("section", section);
        return "dashboard";
    }
}
