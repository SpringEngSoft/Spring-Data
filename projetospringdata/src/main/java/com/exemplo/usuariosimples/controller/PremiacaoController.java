package com.exemplo.usuariosimples.controller;

import com.exemplo.usuariosimples.dto.PremiacaoRequestDTO;
import com.exemplo.usuariosimples.dto.PremiacaoResponseDTO;
import com.exemplo.usuariosimples.service.PremiacaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/premiacoes")
public class PremiacaoController {

    private final PremiacaoService service;

    public PremiacaoController(PremiacaoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PremiacaoResponseDTO criar(@Valid @RequestBody PremiacaoRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<PremiacaoResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/aluno/{alunoId}")
    public List<PremiacaoResponseDTO> listarPorAluno(@PathVariable Long alunoId) {
        return service.listarPorAluno(alunoId);
    }

    @GetMapping("/{id}")
    public PremiacaoResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}