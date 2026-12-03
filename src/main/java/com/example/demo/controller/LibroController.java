package com.example.demo.controller;

import com.example.demo.entity.Libro;
import com.example.demo.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping({"", "/"})
    public String mostrarLibros(@RequestParam(name = "inputLibro", required = false, defaultValue = "") String inputLibro, Model model) {
        List<Libro> libros = libroService.buscarLibroTitutlo(inputLibro);
        model.addAttribute("inputLibro", inputLibro);
        model.addAttribute("libros", libros);
        return "pages/libroLista";
    }

    @GetMapping("/libroNuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("libro", new Libro());
        return "pages/LibroForm";
    }

    @PostMapping("/registrarLibro")
    public String guardarLibro(Libro libro, Model model) {
        try {
            libroService.guardarLibro(libro);
            return "redirect:/libros";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("libro", libro);
            model.addAttribute("error", "Ya existe un libro registrado con ese título.");
            return "pages/LibroForm";
        }
    }

    @GetMapping("/actualizarLibro/{id}")
    public String actualizarLibro(@PathVariable Long id, Model model) {
        Libro libro = libroService.buscarLibroById(id).orElse(new Libro());
        model.addAttribute("libro", libro);
        return "pages/LibroForm";
    }

    @PostMapping("/eliminarLibro/{id}")
    public String eliminarLibro(@PathVariable Long id) {
        libroService.eliminarLibro(id);
        return "redirect:/libros";
    }
}