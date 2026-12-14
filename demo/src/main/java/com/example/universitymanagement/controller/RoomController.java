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

import com.example.universitymanagement.model.Room;
import com.example.universitymanagement.service.RoomService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService roomServ;

    RoomController(RoomService roomServ){
        this.roomServ = roomServ;
    }

    @GetMapping
    public String getAll(Model model,
                         @RequestParam(defaultValue = "") String numberFilter,
                         @RequestParam(defaultValue = "") String universityIdFilter,
                         @RequestParam(defaultValue = "number") String sortBy,
                         @RequestParam(defaultValue = "asc") String direction){
        model.addAttribute("rooms", roomServ.getAll(numberFilter, universityIdFilter, sortBy, direction));
        model.addAttribute("numberFilter", numberFilter);
        model.addAttribute("universityIdFilter", universityIdFilter);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        return "room/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model){
        model.addAttribute("room", new Room());
        return "room/form";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable String id, Model model){
        model.addAttribute("room", roomServ.getById(id));
        return "room/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model){
        model.addAttribute("room", roomServ.getById(id));
        return "room/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("room") Room room, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            return "room/form";
        }
        try{
            roomServ.save(room);
        } catch(IllegalArgumentException e){
            bindingResult.reject("error.business", e.getMessage());
            return "room/form";
        }
        redirectAttributes.addFlashAttribute("success", "Room saved successfully.");
        return "redirect:/rooms";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes){
        try{
            roomServ.delete(id);
            redirectAttributes.addFlashAttribute("success", "Room deleted successfully.");
        } catch(IllegalArgumentException e){
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/rooms";
    }
}
