package com.exemplo.usuariosimples.service;

import com.exemplo.usuariosimples.domain.Professor;
import com.exemplo.usuariosimples.dto.ProfessorRequestDTO;
import com.exemplo.usuariosimples.dto.ProfessorResponseDTO;
import com.exemplo.usuariosimples.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository repository;

    public ProfessorService(ProfessorRepository repository) {
        this.repository = repository;
    }

    public ProfessorResponseDTO salvar(ProfessorRequestDTO dto) {
        Professor professor = new Professor(
                dto.getNome(),
                dto.getEmail(),
                dto.getArea()
        );

        Professor salvo = repository.save(professor);
        return toDTO(salvo);
    }

    public List<ProfessorResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public ProfessorResponseDTO buscar(Long id) {
        Professor professor = repository.findById(id).orElseThrow();
        return toDTO(professor);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private ProfessorResponseDTO toDTO(Professor professor) {
        return new ProfessorResponseDTO(
                professor.getId(),
                professor.getNome(),
                professor.getEmail(),
                professor.getArea()
        );
    }
}