
package com.studentinfo.controller;

import com.studentinfo.model.Student;
import com.studentinfo.repository.StudentRepo;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudentController {

    private final StudentRepo studentRepo;

    public StudentController(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/students";
    }

    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("studentCount", studentRepo.count());
        return "list";
    }

    @GetMapping("/students/new")
    public String newStudent(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("pageTitle", "Register Student");
        return "form";
    }

    @PostMapping("/students")
    public String saveStudent(
            @Valid @ModelAttribute("student") Student student,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (student.getEmail() != null
                && !student.getEmail().isBlank()
                && studentRepo.existsByEmail(student.getEmail())) {
            result.rejectValue(
                "email",
                "duplicate",
                "This email is already registered"
            );
        }

        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Register Student");
            return "form";
        }

        studentRepo.save(student);

        redirectAttributes.addFlashAttribute(
            "successMessage",
            "Student registered successfully."
        );

        return "redirect:/students";
    }

    @GetMapping("/students/{id}/edit")
    public String editStudent(
            @PathVariable Long id,
            Model model) {

        Student student = studentRepo.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Invalid student ID: " + id)
            );

        model.addAttribute("student", student);
        model.addAttribute("pageTitle", "Edit Student");

        return "form";
    }

    @PostMapping("/students/{id}/edit")
    public String updateStudent(
            @PathVariable Long id,
            @Valid @ModelAttribute("student") Student student,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        Student existing = studentRepo.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Invalid student ID: " + id)
            );

        if (student.getEmail() != null
                && !student.getEmail().isBlank()
                && studentRepo.existsByEmail(student.getEmail())
                && !student.getEmail().equals(existing.getEmail())) {
            result.rejectValue(
                "email",
                "duplicate",
                "This email is already registered"
            );
        }

        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Student");
            return "form";
        }

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setPhone(student.getPhone());
        existing.setDepartment(student.getDepartment());

        studentRepo.save(existing);

        redirectAttributes.addFlashAttribute(
            "successMessage",
            "Student details updated."
        );

        return "redirect:/students";
    }

    @PostMapping("/students/{id}/delete")
    public String deleteStudent(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        if (studentRepo.existsById(id)) {
            studentRepo.deleteById(id);
            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Student deleted successfully."
            );
        }

        return "redirect:/students";
    }
}

