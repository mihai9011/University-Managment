package com.example.universitymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.universitymanagement.model.Enrollment;
import com.example.universitymanagement.service.EnrollmentService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public String getAll(Model model,
                         @RequestParam(defaultValue = "") String studentIdFilter,
                         @RequestParam(defaultValue = "") String courseIdFilter,
                         @RequestParam(defaultValue = "studentId") String sortBy,
                         @RequestParam(defaultValue = "asc") String direction) {
        model.addAttribute("enrollments", enrollmentService.getAll(studentIdFilter, courseIdFilter, sortBy, direction));
        model.addAttribute("studentIdFilter", studentIdFilter);
        model.addAttribute("courseIdFilter", courseIdFilter);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        return "enrollment/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("enrollment", new Enrollment()); 
        return "enrollment/form";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable String id, Model model){
        model.addAttribute("enrollment",  enrollmentService.getById(id));
        return "enrollment/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model){
        model.addAttribute("enrollment",  enrollmentService.getById(id));
        return "enrollment/form";
    }


    @PostMapping
    public String save(@Valid @ModelAttribute("enrollment") Enrollment enrollment, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "enrollment/form";
        }
        try {
            enrollmentService.save(enrollment);
        } catch (IllegalArgumentException e) {
            bindingResult.reject("error.business", e.getMessage());
            return "enrollment/form";
        }
        redirectAttributes.addFlashAttribute("success", "Enrollment saved successfully.");
        return "redirect:/enrollments"; 
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            enrollmentService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Enrollment deleted successfully.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/enrollments"; 
    }
}