package co.edu.ufps.eventos;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    private final EventoRepository repositorio;

    public EventoController(EventoRepository repositorio) {
        this.repositorio = repositorio;
    }

    // GET /eventos
    @GetMapping
    public List<Evento> listar() {
        return repositorio.findAll();
    }

    // GET /eventos/1
    @GetMapping("/{id}")
    public Evento obtener(@PathVariable("id") Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Evento " + id + " no encontrado"));
    }

    // POST /Eventos
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Evento crear(@Valid @RequestBody Evento Evento) {
        Evento.setId(null);
        return repositorio.save(Evento);
    }

    // PUT /Eventos/1
    @PutMapping("/{id}")
    public Evento actualizar(@PathVariable("id") Long id, @Valid @RequestBody Evento datos) {
        Evento Evento = obtener(id);
        Evento.setNombre(datos.getNombre());
        Evento.setLugar(datos.getLugar());
        Evento.setCuposDisponibles(datos.getCuposDisponibles());
        return repositorio.save(Evento);
    }

    // DELETE /Eventos/1
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable("id") Long id) {
        repositorio.delete(obtener(id));
    }
}
