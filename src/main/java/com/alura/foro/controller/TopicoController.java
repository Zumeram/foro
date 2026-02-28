package com.alura.foro.controller;


import com.alura.foro.domain.Topico;
import com.alura.foro.domain.CrearTopicoDTO;
import com.alura.foro.domain.DetalleTopicoDTO;
import com.alura.foro.service.TopicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
@RequiredArgsConstructor
public class TopicoController {

    private final TopicoService service;

    @PostMapping
    @Transactional
    public ResponseEntity<DetalleTopicoDTO> crear(
            @RequestBody @Valid CrearTopicoDTO datos,
            Authentication authentication) {

        Topico topico = service.crear(datos, authentication.getName());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new DetalleTopicoDTO(topico));
    }

    @GetMapping
    public Page<DetalleTopicoDTO> listar(
            @PageableDefault(size = 10, sort = "fechaCreacion")
            Pageable pageable) {

        return service.listar(pageable)
                .map(DetalleTopicoDTO::new);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleTopicoDTO> obtenerPorId(@PathVariable Long id) {
        Topico topico = service.obtenerPorId(id);
        return ResponseEntity.ok(new DetalleTopicoDTO(topico));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DetalleTopicoDTO> actualizar(@PathVariable Long id, @RequestBody @Valid CrearTopicoDTO datos) {
        Topico topico = service.actualizar(id, datos);
        return ResponseEntity.ok(new DetalleTopicoDTO(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

