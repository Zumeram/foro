package com.alura.foro.service;

import com.alura.foro.domain.CrearTopicoDTO;
import com.alura.foro.domain.Topico;
import com.alura.foro.domain.Usuario;
import com.alura.foro.infra.ReglaDeNegocioException;
import com.alura.foro.repository.TopicoRepository;
import com.alura.foro.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class TopicoService {

    private final TopicoRepository repository;
    private final UsuarioRepository usuarioRepository;

    public Topico crear(CrearTopicoDTO datos,
                        String loginUsuario) {

        if(repository.existsByTituloAndMensajeAndActivoTrue(
                datos.titulo(), datos.mensaje())) {

            throw new ReglaDeNegocioException("Tópico duplicado");
        }

        Usuario autor = usuarioRepository.findByLogin(loginUsuario)
                .orElseThrow(() ->
                        new ReglaDeNegocioException("Usuario no encontrado"));

        Topico topico = new Topico(
                null,
                datos.titulo(),
                datos.mensaje(),
                LocalDateTime.now(),
                true,
                autor,
                new ArrayList<>()
        );

        return repository.save(topico);
    }

    public Page<Topico> listar(Pageable pageable) {
        return repository.findByActivoTrue(pageable);
    }

    public Topico obtenerPorId(Long id) {
        return repository.findById(id)
                .filter(Topico::getActivo)
                .orElseThrow(() ->
                        new ReglaDeNegocioException("Tópico no encontrado"));
    }

    public Topico actualizar(Long id, CrearTopicoDTO datos) {

        Topico topico = obtenerPorId(id);

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());

        return repository.save(topico);
    }

    public void eliminar(Long id) {

        Topico topico = obtenerPorId(id);

        topico.setActivo(false);

        repository.save(topico);
    }
}
