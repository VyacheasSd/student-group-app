package com.example.studentgroup.controller;

import com.example.studentgroup.model.FormEducation;
import com.example.studentgroup.service.FormEducationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/formeducations")
public class FormEducationController {
    
    @Autowired
    private FormEducationService formEducationService;
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("formeducations", formEducationService.findAll());
        return "formeducations/list";
    }
    
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("formeducation", new FormEducation());
        return "formeducations/form";
    }
    
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("formeducation") FormEducation formEducation,
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "formeducations/form";
        }
        try {
            formEducationService.save(formEducation);
            redirectAttributes.addFlashAttribute("success", "Форма обучения успешно добавлена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "formeducations/form";
        }
        return "redirect:/formeducations";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("formeducation", formEducationService.findById(id));
        return "formeducations/form";
    }
    
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                        @Valid @ModelAttribute("formeducation") FormEducation formEducation,
                        BindingResult result,
                        RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "formeducations/form";
        }
        try {
            formEducationService.update(id, formEducation);
            redirectAttributes.addFlashAttribute("success", "Форма обучения успешно обновлена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "formeducations/form";
        }
        return "redirect:/formeducations";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            formEducationService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Форма обучения успешно удалена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка удаления: " + e.getMessage());
        }
        return "redirect:/formeducations";
    }
}