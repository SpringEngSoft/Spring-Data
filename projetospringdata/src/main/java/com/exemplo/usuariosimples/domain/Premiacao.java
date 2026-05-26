package com.exemplo.usuariosimples.domain;

import com.exemplo.usuariosimples.domain.valueobjects.MotivoPremiacao;
import com.exemplo.usuariosimples.domain.valueobjects.Pontuacao;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "premiacoes")
public class Premiacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "aluno_id", nullable = false)
    private Long alunoId;

    @Column(name = "curso_id", nullable = false)
    private Long cursoId;

    @Embedded
    @AttributeOverride(name = "valor", column = @Column(name = "pontos", nullable = false))
    private Pontuacao pontuacao;

    @Embedded
    @AttributeOverride(name = "valor", column = @Column(name = "motivo", nullable = false, length = 100))
    private MotivoPremiacao motivo;

    @Column(name = "data_premiacao", nullable = false)
    private LocalDate dataPremiacao;

    public Premiacao() {
    }

    public Premiacao(Long alunoId, Long cursoId, Pontuacao pontuacao, MotivoPremiacao motivo, LocalDate dataPremiacao) {
        this.alunoId = alunoId;
        this.cursoId = cursoId;
        this.pontuacao = pontuacao;
        this.motivo = motivo;
        this.dataPremiacao = dataPremiacao;
    }

    public Long getId() {
        return id;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public Pontuacao getPontuacao() {
        return pontuacao;
    }

    public MotivoPremiacao getMotivo() {
        return motivo;
    }

    public LocalDate getDataPremiacao() {
        return dataPremiacao;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public void setPontuacao(Pontuacao pontuacao) {
        this.pontuacao = pontuacao;
    }

    public void setMotivo(MotivoPremiacao motivo) {
        this.motivo = motivo;
    }

    public void setDataPremiacao(LocalDate dataPremiacao) {
        this.dataPremiacao = dataPremiacao;
    }
}