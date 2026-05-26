package com.exemplo.usuariosimples.service;

import com.exemplo.usuariosimples.domain.Matricula;
import com.exemplo.usuariosimples.dto.MatriculaRequestDTO;
import com.exemplo.usuariosimples.dto.MatriculaResponseDTO;
import com.exemplo.usuariosimples.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository repository;

    public MatriculaService(MatriculaRepository repository) {
        this.repository = repository;
    }

    public MatriculaResponseDTO salvar(MatriculaRequestDTO dto) {
        Matricula matricula = new Matricula(
                dto.getAlunoId(),
                dto.getCursoId(),
                dto.getDataMatricula()
        );

        Matricula salva = repository.save(matricula);
        return toDTO(salva);
    }

    public List<MatriculaResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public MatriculaResponseDTO buscar(Long id) {
        Matricula matricula = repository.findById(id).orElseThrow();
        return toDTO(matricula);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private MatriculaResponseDTO toDTO(Matricula matricula) {
        return new MatriculaResponseDTO(
                matricula.getId(),
                matricula.getAlunoId(),
                matricula.getCursoId(),
                matricula.getDataMatricula()
        );
    }
}