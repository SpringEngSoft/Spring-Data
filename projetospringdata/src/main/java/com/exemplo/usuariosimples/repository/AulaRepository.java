package com.exemplo.usuariosimples.repository;

import com.exemplo.usuariosimples.domain.Aula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AulaRepository extends JpaRepository<Aula, Long> {

    List<Aula> findByCursoId(Long cursoId);
}