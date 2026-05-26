package com.exemplo.usuariosimples.controller;

import com.exemplo.usuariosimples.dto.MatriculaRequestDTO;
import com.exemplo.usuariosimples.dto.MatriculaResponseDTO;
import com.exemplo.usuariosimples.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaService service;

    public MatriculaController(MatriculaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatriculaResponseDTO criar(@Valid @RequestBody MatriculaRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<MatriculaResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public MatriculaResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}