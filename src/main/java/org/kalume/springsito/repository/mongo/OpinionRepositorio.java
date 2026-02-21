package org.kalume.ejercicio281.repository.mongo;

import org.kalume.ejercicio281.model.Opinion;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OpinionRepositorio extends MongoRepository<Opinion, String> {

    List<Opinion> findByLibroId(Long libroId);
}
