package com.exemplo.usuariosimples.service;

import com.exemplo.usuariosimples.domain.Administrador;
import com.exemplo.usuariosimples.dto.AdministradorRequestDTO;
import com.exemplo.usuariosimples.dto.AdministradorResponseDTO;
import com.exemplo.usuariosimples.repository.AdministradorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdministradorService {

    private final AdministradorRepository repository;

    public AdministradorService(AdministradorRepository repository) {
        this.repository = repository;
    }

    public AdministradorResponseDTO salvar(AdministradorRequestDTO dto) {
        Administrador administrador = new Administrador(
                dto.getNome(),
                dto.getEmail(),
                dto.getNivelAcesso()
        );

        Administrador salvo = repository.save(administrador);
        return toDTO(salvo);
    }

    public List<AdministradorResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public AdministradorResponseDTO buscar(Long id) {
        Administrador administrador = repository.findById(id).orElseThrow();
        return toDTO(administrador);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private AdministradorResponseDTO toDTO(Administrador administrador) {
        return new AdministradorResponseDTO(
                administrador.getId(),
                administrador.getNome(),
                administrador.getEmail(),
                administrador.getNivelAcesso()
        );
    }
}