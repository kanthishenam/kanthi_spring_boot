package com.kanthi;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class KanthiController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("msg", "Welcome to Kanthi App");
        return "index";
    }
}
