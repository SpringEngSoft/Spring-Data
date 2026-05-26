package com.exemplo.usuariosimples.service;

import com.exemplo.usuariosimples.domain.Premiacao;
import com.exemplo.usuariosimples.domain.valueobjects.MotivoPremiacao;
import com.exemplo.usuariosimples.domain.valueobjects.Pontuacao;
import com.exemplo.usuariosimples.dto.PremiacaoRequestDTO;
import com.exemplo.usuariosimples.dto.PremiacaoResponseDTO;
import com.exemplo.usuariosimples.repository.PremiacaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PremiacaoService {

    private final PremiacaoRepository repository;

    public PremiacaoService(PremiacaoRepository repository) {
        this.repository = repository;
    }

    public PremiacaoResponseDTO salvar(PremiacaoRequestDTO dto) {
        Premiacao premiacao = new Premiacao(
                dto.getAlunoId(),
                dto.getCursoId(),
                new Pontuacao(dto.getPontos()),
                new MotivoPremiacao(dto.getMotivo()),
                LocalDate.now()
        );

        Premiacao salva = repository.save(premiacao);
        return toDTO(salva);
    }

    public List<PremiacaoResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public List<PremiacaoResponseDTO> listarPorAluno(Long alunoId) {
        return repository.findByAlunoId(alunoId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public PremiacaoResponseDTO buscar(Long id) {
        Premiacao premiacao = repository.findById(id).orElseThrow();
        return toDTO(premiacao);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private PremiacaoResponseDTO toDTO(Premiacao premiacao) {
        return new PremiacaoResponseDTO(
                premiacao.getId(),
                premiacao.getAlunoId(),
                premiacao.getCursoId(),
                premiacao.getPontuacao().getValor(),
                premiacao.getMotivo().getValor(),
                premiacao.getDataPremiacao()
        );
    }
}