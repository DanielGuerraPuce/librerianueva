package com.example.demo.service;
import com.example.demo.entity.Libro;
import com.example.demo.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public Libro guardarLibro(Libro libro) {
        libroRepository.save(libro);
        return libro;
    }

    public List<Libro> leerLibros() {
        return libroRepository.findAll();
    }


    public Optional<Libro> buscarLibroById(Long id) {
        return libroRepository.findById(id);
    }


    public List<Libro> buscarLibroTitutlo(String inputTitulo) {
        if (inputTitulo == null || inputTitulo.isEmpty()) {
            return libroRepository.findAll();
        } else {
            return libroRepository.findByTitleContainingIgnoreCase(inputTitulo);
        }
    }


    public Libro actualizarLibro(Long id, Libro libro) {
        Libro libroExistente = buscarLibroById(id)
                .orElseThrow(() -> new RuntimeException("Libro no existe"));
        libroExistente.setTitle(libro.getTitle());
        libroExistente.setEditorial(libro.getEditorial());
        libroExistente.setGenero(libro.getGenero());
        libroExistente.setNumero_pagina(libro.getNumero_pagina());
        return libroRepository.save(libroExistente);
    }


    public  void eliminarLibro(Long id){
        Libro libroEliminar = buscarLibroById(id)
                .orElseThrow(()-> new RuntimeException("Libro no existe"));
        libroRepository.delete(libroEliminar);
    }
}


