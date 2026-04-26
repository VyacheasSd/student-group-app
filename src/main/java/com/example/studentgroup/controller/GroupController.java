package com.example.studentgroup.controller;

import com.example.studentgroup.model.Group;
import com.example.studentgroup.service.GroupService;
import com.example.studentgroup.service.SpecialityService;
import com.example.studentgroup.service.QualificationService;
import com.example.studentgroup.service.FormEducationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/groups")
public class GroupController {
    
    @Autowired
    private GroupService groupService;
    
    @Autowired
    private SpecialityService specialityService;
    
    @Autowired
    private QualificationService qualificationService;
    
    @Autowired
    private FormEducationService formEducationService;
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("groups", groupService.findAll());
        return "groups/list";
    }
    
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("group", new Group());
        model.addAttribute("specialities", specialityService.findAll());
        model.addAttribute("qualifications", qualificationService.findAll());
        model.addAttribute("formeducations", formEducationService.findAll());
        return "groups/form";
    }
    
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("group") Group group,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("specialities", specialityService.findAll());
            model.addAttribute("qualifications", qualificationService.findAll());
            model.addAttribute("formeducations", formEducationService.findAll());
            return "groups/form";
        }
        try {
            groupService.save(group);
            redirectAttributes.addFlashAttribute("success", "Группа успешно добавлена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "groups/form";
        }
        return "redirect:/groups";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("group", groupService.findById(id));
        model.addAttribute("specialities", specialityService.findAll());
        model.addAttribute("qualifications", qualificationService.findAll());
        model.addAttribute("formeducations", formEducationService.findAll());
        return "groups/form";
    }
    
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                        @Valid @ModelAttribute("group") Group group,
                        BindingResult result,
                        Model model,
                        RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("specialities", specialityService.findAll());
            model.addAttribute("qualifications", qualificationService.findAll());
            model.addAttribute("formeducations", formEducationService.findAll());
            return "groups/form";
        }
        try {
            groupService.update(id, group);
            redirectAttributes.addFlashAttribute("success", "Группа успешно обновлена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "groups/form";
        }
        return "redirect:/groups";
    }
    
    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        model.addAttribute("group", groupService.findById(id));
        return "groups/view";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            groupService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Группа успешно удалена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка удаления: " + e.getMessage());
        }
        return "redirect:/groups";
    }
}