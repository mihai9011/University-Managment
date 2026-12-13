package com.example.universitymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.universitymanagement.model.TeachingAssignment;
import com.example.universitymanagement.service.TeachingAssignmentService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/teachingassignments")
public class TeachingAssignmentController {

    private final TeachingAssignmentService teachingAssignmentService;

    public TeachingAssignmentController(TeachingAssignmentService teachingAssignmentService) {
        this.teachingAssignmentService = teachingAssignmentService;
    }

    @GetMapping
    public String getAll(Model model,
                         @RequestParam(defaultValue = "") String courseIdFilter,
                         @RequestParam(defaultValue = "") String staffIdFilter,
                         @RequestParam(defaultValue = "courseId") String sortBy,
                         @RequestParam(defaultValue = "asc") String direction) {
        model.addAttribute("assignments", teachingAssignmentService.getAll(courseIdFilter, staffIdFilter, sortBy, direction));
        model.addAttribute("courseIdFilter", courseIdFilter);
        model.addAttribute("staffIdFilter", staffIdFilter);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        return "teachingassignment/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("teachingAssignment", new TeachingAssignment()); 
        return "teachingassignment/form";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable String id, Model model){
        model.addAttribute("teachingAssignment", teachingAssignmentService.getById(id));
        return "teachingassignment/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model){
        model.addAttribute("teachingAssignment", teachingAssignmentService.getById(id));
        return "teachingassignment/form";
    }


    @PostMapping
    public String save(@Valid @ModelAttribute("teachingAssignment") TeachingAssignment teachingAssignment, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "teachingassignment/form";
        }
        try {
            teachingAssignmentService.save(teachingAssignment);
        } catch (IllegalArgumentException e) {
            bindingResult.reject("error.business", e.getMessage());
            return "teachingassignment/form";
        }
        redirectAttributes.addFlashAttribute("success", "Teaching assignment saved successfully.");
        return "redirect:/teachingassignments"; 
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            teachingAssignmentService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Teaching assignment deleted successfully.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/teachingassignments"; 
    }
}