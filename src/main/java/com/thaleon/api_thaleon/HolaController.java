package com.thaleon.api_thaleon;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thaleon.api_thaleon.dto.PersonajeDTO;
import com.thaleon.api_thaleon.model.Personaje;
import com.thaleon.api_thaleon.service.IPersonajeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/thaleon") // La entrada principal del dominio
public class HolaController {

    @Autowired
    private IPersonajeService persoServ;

    // 1. Crear personaje (con escudo de validación)
    @PostMapping("/personajes")
    public String createPersonaje(@Valid @RequestBody Personaje perso) {
        persoServ.savePersonaje(perso);
        return "El personaje " + perso.getNombre() + " ha sido forjado con éxito.";
    }

    // 2. Traer a TODOS los personajes
    @GetMapping("/personajes")
    public List<PersonajeDTO> getPersonajes() {
        return persoServ.getPersonajesDTO();
    }

    // 3. NUEVA RUTA: Traer personajes filtrados por su facción
    @GetMapping("/personajes/faccion/{faccion}")
    public List<PersonajeDTO> getPersonajesByFaccion(@PathVariable String faccion) {
        return persoServ.getPersonajesByFaccion(faccion);
    }
    // 4. NUEVA RUTA: Actualizar un personaje existente (PUT)
    @PutMapping("/personajes/{id}")
    public PersonajeDTO updatePersonaje(@PathVariable Long id, @Valid @RequestBody Personaje personajeActualizado) {
        // El recepcionista toma el ID de la URL y los datos nuevos del Body, y se los pasa al Servicio
        return persoServ.updatePersonaje(id, personajeActualizado);
    }
    // 5. NUEVA RUTA: Eliminar a un personaje (DELETE)
    @DeleteMapping("/personajes/{id}")
    public String deletePersonaje(@PathVariable Long id) {
        return persoServ.deletePersonaje(id);
    }
}