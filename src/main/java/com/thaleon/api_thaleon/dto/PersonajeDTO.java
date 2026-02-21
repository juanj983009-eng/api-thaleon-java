package com.thaleon.api_thaleon.dto;

import lombok.Data; // Lo dejamos por si acaso, pero ya no dependemos de él

@Data
public class PersonajeDTO {
    private String nombre;
    private String faccion;
    private int nivel;

    // 1. Constructor Vacío (Obligatorio)
    public PersonajeDTO() {
    }

    // 2. Constructor con todo
    public PersonajeDTO(String nombre, String faccion, int nivel) {
        this.nombre = nombre;
        this.faccion = faccion;
        this.nivel = nivel;
    }

    // 3. GETTERS Y SETTERS MANUALES (Para callar al compilador)
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFaccion() {
        return faccion;
    }

    public void setFaccion(String faccion) {
        this.faccion = faccion;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
}