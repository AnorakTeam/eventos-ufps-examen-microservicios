package co.edu.ufps.inscripciones;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class EventosClient {

    private final RestClient restClient;

    public EventosClient(@Value("${eventos.url}") String eventosUrl) {
        this.restClient = RestClient.create(eventosUrl);
    }

    // GET http://localhost:8091/eventos/{id}
    public EventoDTO obtenerEvento(Long id) {
        return restClient.get()
                .uri("/libros/{id}", id)
                .retrieve()
                .body(EventoDTO.class);
    }
}
