package org.kalume.ejercicio281.controller;

import java.util.List;
import java.util.Optional;
import org.kalume.ejercicio281.model.Editorial;
import org.kalume.ejercicio281.repository.EditorialRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/editoriales")
@RequiredArgsConstructor
public class EditorialControlador {

    private final EditorialRepositorio editorialRepositorio;

    @PostMapping
    public ResponseEntity<Editorial> meterEditorial(@RequestBody Editorial editorial) {
        Editorial editorialGuardada = editorialRepositorio.save(editorial);
        return ResponseEntity.ok(editorialGuardada);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Editorial> obtenerEditorial(@PathVariable Long id) {
        Optional<Editorial> editorial = editorialRepositorio.findById(id);
        return editorial.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Editorial> obtenerEditoriales() {
        return editorialRepositorio.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Editorial> actualizaEditorial(@PathVariable Long id, @RequestBody Editorial editorial) {
        return editorialRepositorio.findById(id)
                .map(existeEditorial -> {
                    existeEditorial.setNombre(editorial.getNombre());
                    existeEditorial.setDireccion(editorial.getDireccion());
                    Editorial actualizadaEditorial = editorialRepositorio.save(existeEditorial);
                    return ResponseEntity.ok(actualizadaEditorial);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarEditorial(@PathVariable Long id) {
        if (editorialRepositorio.existsById(id)) {
            editorialRepositorio.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
