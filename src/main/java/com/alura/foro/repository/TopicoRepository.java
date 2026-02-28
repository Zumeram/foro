package com.alura.foro.repository;

import com.alura.foro.domain.Topico;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    @org.springframework.data.jpa.repository.EntityGraph(attributePaths = {"autor"})
    Page<Topico> findByActivoTrue(Pageable pageable);

    boolean existsByTituloAndMensajeAndActivoTrue(@NotBlank String titulo, @NotBlank String mensaje);
}

