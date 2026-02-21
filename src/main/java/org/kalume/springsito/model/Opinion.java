package org.kalume.ejercicio281.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "opiniones")
@Data
public class Opinion {

    @Id
    private String id;

    private Long libroId;
    private String nombreOpina;
    private String comentario;
    private int valoracion;
}
