package com.example.universitymanagement.controller;

import java.util.Comparator;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.universitymanagement.model.StaffDTO;
import com.example.universitymanagement.model.Assistant;
import com.example.universitymanagement.model.AssistantRole;
import com.example.universitymanagement.model.Staff;
import com.example.universitymanagement.model.Teacher;
import com.example.universitymanagement.service.StaffService;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Valid;
import jakarta.validation.Validator;

@Controller
@RequestMapping("/staff")
public class StaffController {

    private final StaffService staffService;
    private final Validator validator;

    public StaffController(StaffService staffService, Validator validator) {
        this.staffService = staffService;
        this.validator = validator;
    }

    @GetMapping
    public String getAll(Model model,
                         @RequestParam(defaultValue = "") String nameFilter,
                         @RequestParam(defaultValue = "") String typeFilter,
                         @RequestParam(defaultValue = "name") String sortBy,
                         @RequestParam(defaultValue = "asc") String direction) {
        model.addAttribute("staffList", staffService.getAll(nameFilter, typeFilter, sortBy, direction));
        model.addAttribute("nameFilter", nameFilter);
        model.addAttribute("typeFilter", typeFilter);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        return "staff/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("staffDto", new StaffDTO()); 
        return "staff/form";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable String id, Model model) {
        model.addAttribute("staff", staffService.getById(id));
        return "staff/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model) {
        Staff staff = staffService.getById(id);
        StaffDTO dto = new StaffDTO();
        dto.setId(staff.getId());
        dto.setName(staff.getName());
        
        if (staff instanceof Teacher teacher) {
            dto.setType("teacher");
            dto.setTitle(teacher.getTitle());
            dto.setDepartmentId(teacher.getDepartmentId());
            dto.setEmail(teacher.getEmail());
            dto.setHireDate(teacher.getHireDate());
        } else if (staff instanceof Assistant assistant) {
            dto.setType("assistant");
            dto.setRole(assistant.getRole() != null ? assistant.getRole().name() : null);
        }
        
        model.addAttribute("staffDto", dto);
        return "staff/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("staffDto") StaffDTO staffDto, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        Staff staff = buildStaff(staffDto, bindingResult);
        if (staff != null) {
            Set<String> dtoErrorFields = bindingResult.getFieldErrors().stream()
                    .map(FieldError::getField)
                    .collect(Collectors.toSet());
            validator.validate(staff).stream()
                    .sorted(Comparator.comparing((ConstraintViolation<Staff> v) -> v.getPropertyPath().toString())
                            .thenComparing(ConstraintViolation::getMessage))
                    .forEach(violation -> {
                        String field = violation.getPropertyPath().toString();
                        if (!dtoErrorFields.contains(field)) {
                            bindingResult.rejectValue(field, "error." + field, violation.getMessage());
                        }
                    });
        }

        if (bindingResult.hasErrors()) {
            return "staff/form";
        }

        try {
            staffService.save(staff);
        } catch (IllegalArgumentException e) {
            bindingResult.reject("error.business", e.getMessage());
            return "staff/form";
        }

        redirectAttributes.addFlashAttribute("success", "Staff member saved successfully.");
        return "redirect:/staff";
    }

    private Staff buildStaff(StaffDTO staffDto, BindingResult bindingResult) {
        if ("assistant".equalsIgnoreCase(staffDto.getType())) {
            Assistant assistant = new Assistant();
            copyId(staffDto, assistant);
            assistant.setName(staffDto.getName());
            if (staffDto.getRole() != null && !staffDto.getRole().isBlank()) {
                try {
                    assistant.setRole(AssistantRole.valueOf(staffDto.getRole()));
                } catch (IllegalArgumentException e) {
                    bindingResult.rejectValue("role", "error.role", "Invalid assistant role");
                }
            }
            return assistant;
        }
        if ("teacher".equalsIgnoreCase(staffDto.getType())) {
            Teacher teacher = new Teacher();
            copyId(staffDto, teacher);
            teacher.setName(staffDto.getName());
            teacher.setTitle(staffDto.getTitle());
            teacher.setDepartmentId(staffDto.getDepartmentId());
            teacher.setEmail(staffDto.getEmail());
            teacher.setHireDate(staffDto.getHireDate());
            return teacher;
        }
        return null;
    }

    private void copyId(StaffDTO staffDto, Staff staff) {
        if (staffDto.getId() != null && !staffDto.getId().isBlank()) {
            staff.setId(staffDto.getId());
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            staffService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Staff member deleted successfully.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/staff";
    }
}