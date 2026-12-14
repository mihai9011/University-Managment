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

import com.example.universitymanagement.model.University;
import com.example.universitymanagement.service.UniversityService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/universities")
public class UniversityController {

    private final UniversityService universityServ;

    UniversityController(UniversityService universityServ){
        this.universityServ = universityServ;
    }

    @GetMapping
    public String getAll(Model model,
                         @RequestParam(defaultValue = "") String nameFilter,
                         @RequestParam(defaultValue = "") String cityFilter,
                         @RequestParam(defaultValue = "name") String sortBy,
                         @RequestParam(defaultValue = "asc") String direction){
        model.addAttribute("universities", universityServ.getAll(nameFilter, cityFilter, sortBy, direction));
        model.addAttribute("nameFilter", nameFilter);
        model.addAttribute("cityFilter", cityFilter);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        return "university/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model){
        model.addAttribute("university", new University());
        return "university/form";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable String id, Model model){
        model.addAttribute("university", universityServ.getById(id));
        return "university/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model){
        model.addAttribute("university", universityServ.getById(id));
        return "university/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("university") University university, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            return "university/form";
        }
        try{
            universityServ.save(university);
        } catch(IllegalArgumentException e){
            bindingResult.reject("error.business", e.getMessage());
            return "university/form";
        }
        redirectAttributes.addFlashAttribute("success", "University saved successfully.");
        return "redirect:/universities";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes){
        try{
            universityServ.delete(id);
            redirectAttributes.addFlashAttribute("success", "University deleted successfully.");
        } catch(IllegalArgumentException e){
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/universities";
    }
}
