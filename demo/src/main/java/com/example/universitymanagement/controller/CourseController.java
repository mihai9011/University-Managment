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

import com.example.universitymanagement.model.Course;
import com.example.universitymanagement.service.CourseService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseServ;

    CourseController(CourseService courseServ){
        this.courseServ = courseServ;
    }

    @GetMapping
    public String getAll(Model model,
                         @RequestParam(defaultValue = "") String titleFilter,
                         @RequestParam(defaultValue = "") String semesterFilter,
                         @RequestParam(defaultValue = "title") String sortBy,
                         @RequestParam(defaultValue = "asc") String direction){
        model.addAttribute("courses", courseServ.getAll(titleFilter, semesterFilter, sortBy, direction));
        model.addAttribute("titleFilter", titleFilter);
        model.addAttribute("semesterFilter", semesterFilter);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        return "course/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model){
        model.addAttribute("course", new Course());
        return "course/form";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable String id, Model model){
        model.addAttribute("course", courseServ.getById(id));
        return "course/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model){
        model.addAttribute("course", courseServ.getById(id));
        return "course/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("course") Course course, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            return "course/form";
        }
        try{
            courseServ.save(course);
        } catch(IllegalArgumentException e){
            bindingResult.reject("error.business", e.getMessage());
            return "course/form";
        }
        redirectAttributes.addFlashAttribute("success", "Course saved successfully.");
        return "redirect:/courses";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes){
        try{
            courseServ.delete(id);
            redirectAttributes.addFlashAttribute("success", "Course deleted successfully.");
        } catch(IllegalArgumentException e){
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/courses";
    }
}
