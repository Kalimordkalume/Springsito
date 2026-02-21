package org.kalume.ejercicio281.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "libros")
@Data
public class Libro {
    @Id
    @GeneratedValue
    private Long id;

    private String titulo;
    private String isbn;
    @ManyToMany
    private List<Autor> autores;

}
