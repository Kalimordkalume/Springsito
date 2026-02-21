package org.kalume.ejercicio281.repository;

import org.kalume.ejercicio281.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepositorio extends JpaRepository<Autor, Long> {
}
