package com.exemplo.usuariosimples.repository;

import com.exemplo.usuariosimples.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
