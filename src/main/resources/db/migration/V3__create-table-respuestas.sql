CREATE TABLE IF NOT EXISTS respuestas
(
    id             BIGINT AUTO_INCREMENT NOT NULL,
    mensaje        VARCHAR(255) NOT NULL,
    fecha_creacion datetime NOT NULL,
    topico_id      BIGINT NOT NULL,
    autor_id       BIGINT NOT NULL,
    CONSTRAINT pk_respuestas PRIMARY KEY (id),
    CONSTRAINT fk_respuestas_on_autor FOREIGN KEY (autor_id) REFERENCES usuarios (id),
    CONSTRAINT fk_respuestas_on_topico FOREIGN KEY (topico_id) REFERENCES topicos (id)
);
