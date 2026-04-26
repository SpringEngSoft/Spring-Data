package com.exemplo.usuariosimples.service;

import com.exemplo.usuariosimples.domain.Administrador;
import com.exemplo.usuariosimples.repository.AdministradorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdministradorService {

    private final AdministradorRepository repository;

    public AdministradorService(AdministradorRepository repository) {
        this.repository = repository;
    }

    public Administrador salvar(Administrador administrador) {
        return repository.save(administrador);
    }

    public List<Administrador> listar() {
        return repository.findAll();
    }

    public Administrador buscar(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}