package co.edu.ufps.inscripciones;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/inscripciones")
public class InscripcionController {

    private final InscripcionRepository repositorio;
    private final EventosClient eventos;

    public InscripcionController(InscripcionRepository repositorio, EventosClient eventos) {
        this.repositorio = repositorio;
        this.eventos = eventos;
    }

    @GetMapping
    public List<Inscripcion> listar() {
        return repositorio.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Inscripcion crear(@Valid @RequestBody NuevoEvento solicitud) {
        EventoDTO evento;
        try {
            evento = eventos.obtenerEvento(solicitud.eventoId());
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El evento " + solicitud.eventoId() + " no existe");
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "El servicio de eventos no responde");
        }

        if (evento.cuposDisponibles() == null || evento.cuposDisponibles() <= 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No hay cupos disponibles");
        }

        Inscripcion prestamo = new Inscripcion();
        prestamo.setEventoId(evento.id());
        prestamo.setNombreEvento(evento.nombre());
        prestamo.setCodigoEstudiante(solicitud.codigoEstudiante());
        return repositorio.save(prestamo);
    }
}
