package com.thaleon.api_thaleon.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thaleon.api_thaleon.model.Personaje;

@Repository
public interface PersonajeRepository extends JpaRepository<Personaje, Long> {
    
    // Spring Boot crea el SQL automáticamente al leer "findByFaccion"
    List<Personaje> findByFaccion(String faccion);
}