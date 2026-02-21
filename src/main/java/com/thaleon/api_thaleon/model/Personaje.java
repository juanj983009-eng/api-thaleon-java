package com.thaleon.api_thaleon.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
public class Personaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío en los registros de Thaleon")
    private String nombre;

    @NotBlank(message = "Debes especificar una facción")
    private String faccion;

    @Min(value = 1, message = "Ningún ser puede tener un poder inferior al nivel 1")
    private int nivel;

    // Métodos manuales de seguridad por los fallos previos de Lombok
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getFaccion() { return faccion; }
    public void setFaccion(String faccion) { this.faccion = faccion; }

    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }
}