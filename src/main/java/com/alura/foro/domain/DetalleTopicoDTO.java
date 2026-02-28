package com.alura.foro.domain;

import java.time.LocalDateTime;

public record DetalleTopicoDTO(
    Long id,
    String titulo,
    String mensaje,
    LocalDateTime fechaCreacion,
    Boolean activo,
    String autor
) {
    public DetalleTopicoDTO(Topico topico) {
        this(topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getActivo(),
                topico.getAutor().getLogin());
    }
}
