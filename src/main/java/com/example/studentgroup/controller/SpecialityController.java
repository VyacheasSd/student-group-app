package com.example.studentgroup.controller;

import com.example.studentgroup.model.Speciality;
import com.example.studentgroup.service.SpecialityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/specialities")
public class SpecialityController {
    
    @Autowired
    private SpecialityService specialityService;
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("specialities", specialityService.findAll());
        return "specialities/list";
    }
    
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("speciality", new Speciality());
        return "specialities/form";
    }
    
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("speciality") Speciality speciality, 
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "specialities/form";
        }
        try {
            specialityService.save(speciality);
            redirectAttributes.addFlashAttribute("success", "Направление подготовки успешно добавлено");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "specialities/form";
        }
        return "redirect:/specialities";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("speciality", specialityService.findById(id));
        return "specialities/form";
    }
    
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                        @Valid @ModelAttribute("speciality") Speciality speciality,
                        BindingResult result,
                        RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "specialities/form";
        }
        try {
            specialityService.update(id, speciality);
            redirectAttributes.addFlashAttribute("success", "Направление подготовки успешно обновлено");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "specialities/form";
        }
        return "redirect:/specialities";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            specialityService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Направление подготовки успешно удалено");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка удаления: " + e.getMessage());
        }
        return "redirect:/specialities";
    }
}