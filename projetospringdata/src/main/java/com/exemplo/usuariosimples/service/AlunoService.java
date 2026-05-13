package com.exemplo.usuariosimples.service;

import com.exemplo.usuariosimples.domain.Aluno;
import com.exemplo.usuariosimples.dto.AlunoRequestDTO;
import com.exemplo.usuariosimples.dto.AlunoResponseDTO;
import com.exemplo.usuariosimples.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public AlunoResponseDTO salvar(AlunoRequestDTO dto) {
        Aluno aluno = new Aluno(
                dto.getNome(),
                dto.getEmail(),
                dto.getMatricula()
        );

        Aluno salvo = repository.save(aluno);
        return toDTO(salvo);
    }

    public List<AlunoResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public AlunoResponseDTO buscar(Long id) {
        Aluno aluno = repository.findById(id).orElseThrow();
        return toDTO(aluno);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private AlunoResponseDTO toDTO(Aluno aluno) {
        return new AlunoResponseDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getEmail(),
                aluno.getMatricula()
        );
    }
}