package com.thaleon.api_thaleon.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.thaleon.api_thaleon.dto.PersonajeDTO;
import com.thaleon.api_thaleon.model.Personaje;
import com.thaleon.api_thaleon.repository.PersonajeRepository;

@Service
public class PersonajeService implements IPersonajeService {

    @Autowired
    private PersonajeRepository persoRepo;

    @Override
    public List<PersonajeDTO> getPersonajesDTO() {
        // 1. Obtenemos las entidades de SQL Server
        List<Personaje> personajes = persoRepo.findAll();

        // 2. Creamos la lista de mensajeros (DTO)
        List<PersonajeDTO> listaDto = new ArrayList<>();

        // 3. Mapeo: Convertimos cada entidad en un DTO
        for (Personaje p : personajes) {
            PersonajeDTO dto = new PersonajeDTO();
            dto.setNombre(p.getNombre());
            dto.setFaccion(p.getFaccion());
            dto.setNivel(p.getNivel());
            listaDto.add(dto);
        }

        return listaDto;
    }

    @Override
    public void savePersonaje(Personaje perso) {
        persoRepo.save(perso);
    }

    @Override
    public Personaje findPersonaje(Long id) {
        return persoRepo.findById(id).orElse(null);
    }
    @Override
    public List<PersonajeDTO> getPersonajesByFaccion(String faccion) {
        // 1. Buscamos en la BD usando el método mágico del Repositorio
        List<Personaje> listaFaccion = persoRepo.findByFaccion(faccion);

        // 2. Creamos la lista vacía para los DTOs
        List<PersonajeDTO> listaFaccionDTO = new ArrayList<>();

        // 3. Convertimos cada Personaje a DTO para proteger la BD
        for (Personaje p : listaFaccion) {
            PersonajeDTO dto = new PersonajeDTO(p.getNombre(), p.getFaccion(), p.getNivel());
            listaFaccionDTO.add(dto);
        }

        return listaFaccionDTO;
    }
    @Override
    public PersonajeDTO updatePersonaje(Long id, Personaje personajeActualizado) {
        // 1. Mandamos al montacargas a buscar si el ID existe en el almacén
        // usamos "orElse(null)" por si no lo encuentra.
        Personaje persoExistente = persoRepo.findById(id).orElse(null);

        if (persoExistente != null) {
            // 2. Si existe, le actualizamos los datos con las reglas de Thaleon
            persoExistente.setNombre(personajeActualizado.getNombre());
            persoExistente.setFaccion(personajeActualizado.getFaccion());
            persoExistente.setNivel(personajeActualizado.getNivel());

            // 3. Lo volvemos a guardar. Como ya tiene ID, Spring Boot hace un UPDATE en SQL
            Personaje guardado = persoRepo.save(persoExistente);

            // 4. Empacamos el resultado en una caja segura (DTO) y lo devolvemos
            return new PersonajeDTO(guardado.getNombre(), guardado.getFaccion(), guardado.getNivel());
        }

        // Si alguien intenta actualizar un ID que no existe, devolvemos nulo
        return null;
    }
    @Override
    public String deletePersonaje(Long id) {
        // El montacargas va directamente a destruir el registro con ese ID
        persoRepo.deleteById(id);
        return "El registro del personaje con ID " + id + " ha sido purgado de Thaleon.";
    }
}