package com.exemplo.usuariosimples.service;

import com.exemplo.usuariosimples.domain.Curso;
import com.exemplo.usuariosimples.dto.CursoRequestDTO;
import com.exemplo.usuariosimples.dto.CursoResponseDTO;
import com.exemplo.usuariosimples.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    public CursoResponseDTO salvar(CursoRequestDTO dto) {
        Curso curso = new Curso(
                dto.getNome(),
                dto.getTotalHoras()
        );

        Curso salvo = repository.save(curso);
        return toDTO(salvo);
    }

    public List<CursoResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public CursoResponseDTO buscar(Long id) {
        Curso curso = repository.findById(id).orElseThrow();
        return toDTO(curso);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private CursoResponseDTO toDTO(Curso curso) {
        return new CursoResponseDTO(
                curso.getId(),
                curso.getNome(),
                curso.getTotalHoras()
        );
    }
}