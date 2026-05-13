package com.exemplo.usuariosimples.service;

import com.exemplo.usuariosimples.domain.Usuario;
import com.exemplo.usuariosimples.dto.UsuarioRequestDTO;
import com.exemplo.usuariosimples.dto.UsuarioResponseDTO;
import com.exemplo.usuariosimples.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public UsuarioResponseDTO salvar(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario(dto.getNome(), dto.getEmail());
        Usuario salvo = repository.save(usuario);
        return toDTO(salvo);
    }

    public List<UsuarioResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public UsuarioResponseDTO buscar(Long id) {
        Usuario usuario = repository.findById(id).orElseThrow();
        return toDTO(usuario);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private UsuarioResponseDTO toDTO(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail()
        );
    }
}