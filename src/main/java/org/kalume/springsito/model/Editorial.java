package org.kalume.ejercicio281.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "editoriales")
@Data
public class Editorial {
    @Id @GeneratedValue
    private Long id;
    private String nombre;
    private String direccion;
}
