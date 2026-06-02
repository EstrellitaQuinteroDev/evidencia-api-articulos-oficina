package com.sena.oficina.controller;

import com.sena.oficina.model.Articulo;
import com.sena.oficina.repository.ArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar las peticiones de articulos de oficina.
 */
@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {

    @Autowired
    private ArticuloRepository repository;

    // Metodo para obtener todos los articulos
    @GetMapping
    public List<Articulo> listar() {
        return repository.findAll();
    }

    // Metodo para crear un nuevo articulo con validacion
    @PostMapping
    public ResponseEntity<String> crear(@RequestBody Articulo articulo) {
        Articulo guardado = repository.save(articulo);
        if (guardado != null) {
            return ResponseEntity.ok("Articulo creado satisfactoriamente: " + guardado.getNombre());
        } else {
            return ResponseEntity.status(500).body("Error: No se pudo crear el articulo.");
        }
    }

    // Metodo para eliminar un articulo validando si existe
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.ok("Articulo eliminado satisfactoriamente.");
        } else {
            return ResponseEntity.status(404).body("Error: No existe el articulo con ID " + id);
        }
    }
}