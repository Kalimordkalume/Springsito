package org.kalume.ejercicio281.controller;

import org.kalume.ejercicio281.model.Opinion;
import org.kalume.ejercicio281.repository.mongo.OpinionRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/opiniones")
@RequiredArgsConstructor
public class OpinionControlador {

    private final OpinionRepositorio opinionRepositorio;

    @PostMapping
    public ResponseEntity<Opinion> meterOpinion(@RequestBody Opinion opinion) {
        Opinion salvadaOpinion = opinionRepositorio.save(opinion);
        return ResponseEntity.ok(salvadaOpinion);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Opinion> obtenerOpinion(@PathVariable String id) {
        Optional<Opinion> opinion = opinionRepositorio.findById(id);
        return opinion.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Opinion> obtenerOpiniones() {
        return opinionRepositorio.findAll();
    }

    @GetMapping("/libro/{libroId}")
    public List<Opinion> obtenerOpinionesPorLibro(@PathVariable Long libroId) {
        return opinionRepositorio.findByLibroId(libroId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Opinion> actualizaOpinion(@PathVariable String id, @RequestBody Opinion detallesOpinion) {
        return opinionRepositorio.findById(id)
                .map(existeOpinion -> {
                    existeOpinion.setLibroId(detallesOpinion.getLibroId());
                    existeOpinion.setNombreOpina(detallesOpinion.getNombreOpina());
                    existeOpinion.setComentario(detallesOpinion.getComentario());
                    existeOpinion.setValoracion(detallesOpinion.getValoracion());
                    Opinion actualizadaOpinion = opinionRepositorio.save(existeOpinion);
                    return ResponseEntity.ok(actualizadaOpinion);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> borrarOpinion(@PathVariable String id) {
        return opinionRepositorio.findById(id)
                .map(opinion -> {
                    opinionRepositorio.delete(opinion);
                    return ResponseEntity.ok().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
