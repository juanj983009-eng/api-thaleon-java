package com.thaleon.api_thaleon.service;

import java.util.List; // <--- IMPORTANTE: Este import debe estar

import com.thaleon.api_thaleon.dto.PersonajeDTO;
import com.thaleon.api_thaleon.model.Personaje;

public interface IPersonajeService {

    // El método debe llamarse EXACTAMENTE getPersonajesDTO
    public List<PersonajeDTO> getPersonajesDTO();

    // Nueva habilidad: Filtrar por facción y devolver DTOs
    public List<PersonajeDTO> getPersonajesByFaccion(String faccion);

    public void savePersonaje(Personaje perso);
    public Personaje findPersonaje(Long id);
    // Nueva habilidad: Actualizar un personaje existente
    public PersonajeDTO updatePersonaje(Long id, Personaje personajeActualizado);
    // Operación final: Purgar a un personaje del sistema
    public String deletePersonaje(Long id);
}