package com.example.universitymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.universitymanagement.model.Student;
import com.example.universitymanagement.service.StudentService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String getAll(Model model,
                         @RequestParam(defaultValue = "") String nameFilter,
                         @RequestParam(defaultValue = "") String emailFilter,
                         @RequestParam(defaultValue = "name") String sortBy,
                         @RequestParam(defaultValue = "asc") String direction) {
        model.addAttribute("students", studentService.getAll(nameFilter, emailFilter, sortBy, direction));
        model.addAttribute("nameFilter", nameFilter);
        model.addAttribute("emailFilter", emailFilter);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        return "student/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student()); 
        return "student/form";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable String id, Model model){
        model.addAttribute("student",  studentService.getById(id));
        return "student/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model){
        model.addAttribute("student",  studentService.getById(id));
        return "student/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("student") Student student, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "student/form";
        }
        try {
            studentService.save(student);
        } catch (IllegalArgumentException e) {
            bindingResult.reject("error.business", e.getMessage());
            return "student/form";
        }
        redirectAttributes.addFlashAttribute("success", "Student saved successfully.");
        return "redirect:/students"; 
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            studentService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Student deleted successfully.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/students"; 
    }
}