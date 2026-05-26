package com.exemplo.usuariosimples.service;

import com.exemplo.usuariosimples.domain.Aula;
import com.exemplo.usuariosimples.domain.valueobjects.TituloAula;
import com.exemplo.usuariosimples.dto.AulaRequestDTO;
import com.exemplo.usuariosimples.dto.AulaResponseDTO;
import com.exemplo.usuariosimples.repository.AulaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AulaService {

    private final AulaRepository repository;

    public AulaService(AulaRepository repository) {
        this.repository = repository;
    }

    public AulaResponseDTO salvar(AulaRequestDTO dto) {
        Aula aula = new Aula(
                dto.getCursoId(),
                new TituloAula(dto.getTitulo()),
                dto.getDescricao(),
                dto.getOrdem()
        );

        Aula salva = repository.save(aula);
        return toDTO(salva);
    }

    public List<AulaResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public List<AulaResponseDTO> listarPorCurso(Long cursoId) {
        return repository.findByCursoId(cursoId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public AulaResponseDTO buscar(Long id) {
        Aula aula = repository.findById(id).orElseThrow();
        return toDTO(aula);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private AulaResponseDTO toDTO(Aula aula) {
        return new AulaResponseDTO(
                aula.getId(),
                aula.getCursoId(),
                aula.getTitulo().getValor(),
                aula.getDescricao(),
                aula.getOrdem()
        );
    }
}