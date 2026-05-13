package com.exemplo.usuariosimples.controller;

import com.exemplo.usuariosimples.dto.AdministradorRequestDTO;
import com.exemplo.usuariosimples.dto.AdministradorResponseDTO;
import com.exemplo.usuariosimples.service.AdministradorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/administradores")
public class AdministradorController {

    private final AdministradorService service;

    public AdministradorController(AdministradorService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdministradorResponseDTO criar(@Valid @RequestBody AdministradorRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<AdministradorResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public AdministradorResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}