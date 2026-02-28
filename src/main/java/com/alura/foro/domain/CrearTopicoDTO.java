package com.alura.foro.domain;

import jakarta.validation.constraints.NotBlank;

public record CrearTopicoDTO(
    @NotBlank
    String titulo,
    @NotBlank
    String mensaje
) {
}
