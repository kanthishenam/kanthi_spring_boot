package com.kanthi.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@Controller
public class KanthiSpringAppApplication {

    @GetMapping("/")
    public String index(final Model model) {
        model.addAttribute("title", "hi Kanthi Shenam you have successfully built a Spring Boot application");
        model.addAttribute("msg", "This application can be deployed on Kubernetes using Argo CD or Ansible");
        return "index";  // Make sure you have src/main/resources/templates/index.html
    }

    public static void main(String[] args) {
        SpringApplication.run(KanthiSpringAppApplication.class, args);
    }
}
