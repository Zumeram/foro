CREATE TABLE IF NOT EXISTS topicos
(
    id             BIGINT AUTO_INCREMENT NOT NULL,
    titulo         VARCHAR(255) NOT NULL,
    mensaje        VARCHAR(255) NOT NULL,
    fecha_creacion datetime NOT NULL,
    activo         BIT(1) NOT NULL,
    autor_id       BIGINT NOT NULL,
    CONSTRAINT pk_topicos PRIMARY KEY (id),
    CONSTRAINT fk_topicos_on_autor FOREIGN KEY (autor_id) REFERENCES usuarios (id)
);