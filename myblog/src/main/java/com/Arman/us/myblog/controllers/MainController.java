package com.Arman.us.myblog.controllers;

import com.Arman.us.myblog.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class MainController {
    @GetMapping("/")
    public String greeting(Model model) {
        model.addAttribute("title", "Главная страница");
        return "home";
    }
    @GetMapping("/about")
    public String about(Model model) {
         Student student = new Student("Паландузян Арман", "БИ-б-о-241");
        model.addAttribute("student", student);
        return "about";
    }
}