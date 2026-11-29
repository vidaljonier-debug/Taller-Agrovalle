package com.agrovalle.connect.repository;

import com.agrovalle.connect.model.Agricultor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/** Repositorio JPA para la entidad Agricultor. */
@Repository
    public interface AgricultorRepository extends JpaRepository<Agricultor, Long> {
}