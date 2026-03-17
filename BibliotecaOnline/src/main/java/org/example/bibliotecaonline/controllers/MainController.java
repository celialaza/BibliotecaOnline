package org.example.bibliotecaonline.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

        @GetMapping("/login")
        public String login() {
            return "login"; // Debe existir src/main/resources/templates/login.html
        }
    @GetMapping("/")
    public String index() {
        return "redirect:/libros"; // Redirige a la lista por defecto
    }
    }

