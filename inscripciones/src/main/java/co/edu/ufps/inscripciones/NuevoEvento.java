package co.edu.ufps.inscripciones;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NuevoEvento(@NotNull Long eventoId, @NotBlank String codigoEstudiante) {
}
