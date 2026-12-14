package com.example.universitymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.universitymanagement.model.Department;
import com.example.universitymanagement.service.DepartmentService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentServ;

    DepartmentController(DepartmentService departmentServ){
        this.departmentServ = departmentServ;
    }

    @GetMapping
    public String getAll(Model model,
                         @RequestParam(defaultValue = "") String nameFilter,
                         @RequestParam(defaultValue = "") String universityIdFilter,
                         @RequestParam(defaultValue = "name") String sortBy,
                         @RequestParam(defaultValue = "asc") String direction){
        model.addAttribute("departments", departmentServ.getAll(nameFilter, universityIdFilter, sortBy, direction));
        model.addAttribute("nameFilter", nameFilter);
        model.addAttribute("universityIdFilter", universityIdFilter);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        return "department/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model){
        model.addAttribute("department", new Department());
        return "department/form";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable String id, Model model){
        model.addAttribute("department", departmentServ.getById(id));
        return "department/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model){
        model.addAttribute("department", departmentServ.getById(id));
        return "department/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("department") Department department, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            return "department/form";
        }
        try{
            departmentServ.save(department);
        } catch(IllegalArgumentException e){
            bindingResult.reject("error.business", e.getMessage());
            return "department/form";
        }
        redirectAttributes.addFlashAttribute("success", "Department saved successfully.");
        return "redirect:/departments";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes){
        try{
            departmentServ.delete(id);
            redirectAttributes.addFlashAttribute("success", "Department deleted successfully.");
        } catch(IllegalArgumentException e){
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/departments";
    }
}
