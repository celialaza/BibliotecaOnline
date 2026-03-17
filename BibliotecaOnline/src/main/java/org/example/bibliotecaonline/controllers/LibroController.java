package org.example.bibliotecaonline.controllers;

import org.example.bibliotecaonline.entities.Libro;
import org.example.bibliotecaonline.repositories.LibroRepository;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroRepository repo;

    @Autowired
    private OllamaChatModel chatModel;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("libros", repo.findAll());
        return "lista-libros";
    }

    @PostMapping("/nuevo")
    public String guardar(Libro libro) {
        // Usamos Ollama para generar una descripción antes de guardar
        String prompt = "Genera una sinopsis corta en español para el libro: " + libro.getTitulo();
        libro.setDescripcionIA(chatModel.call(prompt));

        repo.save(libro);
        return "redirect:/libros";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        repo.deleteById(id);
        return "redirect:/libros";
    }
}