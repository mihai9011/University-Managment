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
    public String getAll(Model model) {
        model.addAttribute("students", studentService.getAll());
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
    public String save(@Valid @ModelAttribute("student") Student student, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "student/form";
        }
        try {
            studentService.save(student);
        } catch (IllegalArgumentException e) {
            bindingResult.reject("error.business", e.getMessage());
            return "student/form";
        }
        return "redirect:/students"; 
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            studentService.delete(id);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/students"; 
    }
}