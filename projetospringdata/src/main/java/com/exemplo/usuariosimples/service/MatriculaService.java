package com.exemplo.usuariosimples.service;

import com.exemplo.usuariosimples.domain.Matricula;
import com.exemplo.usuariosimples.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository repository;

    public MatriculaService(MatriculaRepository repository) {
        this.repository = repository;
    }

    public Matricula salvar(Matricula matricula) {
        if (matricula.getDataMatricula() == null) {
            matricula.setDataMatricula(LocalDate.now());
        }

        return repository.save(matricula);
    }

    public List<Matricula> listar() {
        return repository.findAll();
    }

    public Matricula buscar(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}