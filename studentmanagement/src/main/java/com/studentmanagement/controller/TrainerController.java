package com.studentmanagement.controller;

import com.studentmanagement.model.Content;
import com.studentmanagement.model.User;
import com.studentmanagement.service.ContentService;
import com.studentmanagement.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/trainer")
public class TrainerController {

    @Autowired
    private UserService userService;

    @Autowired
    private ContentService contentService;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User loggedIn = (User) session.getAttribute("loggedInUser");
        model.addAttribute("students", userService.getStudents());
        model.addAttribute("contents", contentService.getContentsByTrainer(loggedIn.getId()));
        return "trainer/dashboard";
    }

    @GetMapping("/content/new")
    public String addContentForm(Model model) {
        model.addAttribute("content", new Content());
        return "trainer/add-content";
    }

    @PostMapping("/content/add")
    public String addContent(@ModelAttribute Content content, HttpSession session) {
        User loggedIn = (User) session.getAttribute("loggedInUser");
        content.setTrainer(loggedIn);
        contentService.saveContent(content);
        return "redirect:/trainer/dashboard";
    }
}
