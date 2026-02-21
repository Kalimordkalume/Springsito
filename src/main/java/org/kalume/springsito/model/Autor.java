package org.kalume.ejercicio281.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="autores")
@Data
public class Autor {
    @Id
    @GeneratedValue
    private Long id;
    private String nombre;
    private String biografia;
    @ManyToOne
    private Editorial editoriales;
}
