package com.puce.libreria.service;

import com.puce.libreria.entity.Libro;
import com.puce.libreria.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    // GUARDAR (INSERT o UPDATE si el libro ya trae id)
    public Libro guardarLibro(Libro libro) {
        libroRepository.save(libro);
        return libro;
    }

    // LEER TODOS
    public List<Libro> leerLibros() {
        return libroRepository.findAll();
    }

    // BUSCAR POR ID
    public Optional<Libro> buscarLibroById(Long id) {
        return libroRepository.findById(id);
    }

    // BUSCAR POR TITULO (si no escriben nada, devuelve todos)
    public List<Libro> buscarLibroTitulo(String inputTitulo) {
        if (inputTitulo == null || inputTitulo.isEmpty()) {
            return libroRepository.findAll();
        } else {
            return libroRepository.findByTitleContainingIgnoreCase(inputTitulo);
        }
    }

    // ACTUALIZAR
    public Libro actualizarLibro(Long id, Libro libro) {
        Libro libroExistente = buscarLibroById(id)
                .orElseThrow(() -> new RuntimeException("Libro no existe"));
        libroExistente.setTitle(libro.getTitle());
        libroExistente.setEditorial(libro.getEditorial());
        libroExistente.setGenero(libro.getGenero());
        libroExistente.setNumero_pagina(libro.getNumero_pagina());
        return libroRepository.save(libroExistente);
    }

    // ELIMINAR
    public void eliminarLibro(Long id) {
        Libro libroEliminar = buscarLibroById(id)
                .orElseThrow(() -> new RuntimeException("Libro no existe"));
        libroRepository.delete(libroEliminar);
    }
}
