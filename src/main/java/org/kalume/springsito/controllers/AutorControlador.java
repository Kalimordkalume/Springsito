package org.kalume.ejercicio281.controller;

import java.util.List;
import java.util.Optional;
import org.kalume.ejercicio281.model.Autor;
import org.kalume.ejercicio281.repository.AutorRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutorControlador {

    private final AutorRepositorio autorRepositorio;

    @PostMapping
    public ResponseEntity<Autor> meterAutor(@RequestBody Autor autor) {
        Autor autorGuardado = autorRepositorio.save(autor);
        return ResponseEntity.ok(autorGuardado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Autor> obtenerAutor(@PathVariable Long id) {
        Optional<Autor> autor = autorRepositorio.findById(id);
        return autor.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Autor> obtenerAutores() {
        return autorRepositorio.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Autor> actualizaAutor(@PathVariable Long id, @RequestBody Autor autor) {
        return autorRepositorio.findById(id)
                .map(existeAutor -> {
                    existeAutor.setNombre(autor.getNombre());
                    existeAutor.setBiografia(autor.getBiografia());
                    existeAutor.setEditoriales(autor.getEditoriales());
                    Autor actualizadoAutor = autorRepositorio.save(existeAutor);
                    return ResponseEntity.ok(actualizadoAutor);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarAutor(@PathVariable Long id) {
        if (autorRepositorio.existsById(id)) {
            autorRepositorio.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
