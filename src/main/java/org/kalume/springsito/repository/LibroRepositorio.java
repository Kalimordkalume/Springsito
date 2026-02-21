package org.kalume.ejercicio281.repository;

import org.kalume.ejercicio281.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepositorio extends JpaRepository<Libro, Long> {
}
