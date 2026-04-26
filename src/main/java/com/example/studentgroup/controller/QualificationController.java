package com.example.studentgroup.controller;

import com.example.studentgroup.model.Qualification;
import com.example.studentgroup.service.QualificationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/qualifications")
public class QualificationController {
    
    @Autowired
    private QualificationService qualificationService;
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("qualifications", qualificationService.findAll());
        return "qualifications/list";
    }
    
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("qualification", new Qualification());
        return "qualifications/form";
    }
    
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("qualification") Qualification qualification,
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "qualifications/form";
        }
        try {
            qualificationService.save(qualification);
            redirectAttributes.addFlashAttribute("success", "Квалификация успешно добавлена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "qualifications/form";
        }
        return "redirect:/qualifications";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("qualification", qualificationService.findById(id));
        return "qualifications/form";
    }
    
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                        @Valid @ModelAttribute("qualification") Qualification qualification,
                        BindingResult result,
                        RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "qualifications/form";
        }
        try {
            qualificationService.update(id, qualification);
            redirectAttributes.addFlashAttribute("success", "Квалификация успешно обновлена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "qualifications/form";
        }
        return "redirect:/qualifications";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            qualificationService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Квалификация успешно удалена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка удаления: " + e.getMessage());
        }
        return "redirect:/qualifications";
    }
}