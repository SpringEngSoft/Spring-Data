package com.exemplo.usuariosimples.repository;

import com.exemplo.usuariosimples.domain.Premiacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PremiacaoRepository extends JpaRepository<Premiacao, Long> {

    List<Premiacao> findByAlunoId(Long alunoId);
}