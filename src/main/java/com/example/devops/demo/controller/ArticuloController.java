package com.example.devops.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.devops.demo.model.Articulo;

@Controller
public class ArticuloController {

    @GetMapping("/")
    public String listarArticulos(Model model) {
        List<Articulo> articulos = List.of(
                new Articulo(1, "Laptop Lenovo", 2500),
                new Articulo(2, "Mouse Inalámbrico", 80),
                new Articulo(3, "Teclado Mecánico", 150)
        );
        model.addAttribute("articulos", articulos);
        return "lista"; // nombre de la vista Thymeleaf
    }
}
