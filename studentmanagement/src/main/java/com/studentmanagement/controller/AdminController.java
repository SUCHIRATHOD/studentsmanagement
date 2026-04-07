package com.studentmanagement.controller;

import com.studentmanagement.service.ContentService;
import com.studentmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private ContentService contentService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalStudents", userService.getTotalStudents());
        model.addAttribute("totalTrainers", userService.getTotalTrainers());
        model.addAttribute("totalContent", contentService.getTotalContent());
        
        model.addAttribute("students", userService.getStudents());
        model.addAttribute("trainers", userService.getTrainers());
        
        return "admin/dashboard";
    }
}
