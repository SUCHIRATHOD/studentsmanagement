package com.studentmanagement.controller;

import com.studentmanagement.service.ContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private ContentService contentService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("contents", contentService.getAllContents());
        return "student/dashboard";
    }
}
