package com.br.infnet.tp2dr1.controllers;

import com.br.infnet.tp2dr1.dtos.PassagemRequestDTO;
import com.br.infnet.tp2dr1.dtos.PassagemResponseDTO;
import com.br.infnet.tp2dr1.services.PassagemService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/passagens")
public class PassagemController {

    private final PassagemService passagemService;

    public PassagemController(PassagemService passagemService) {
        this.passagemService = passagemService;
    }

    @GetMapping
    public List<PassagemResponseDTO> listarTodas() {
        return passagemService.listarTodas();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PassagemResponseDTO criar(@RequestBody PassagemRequestDTO dto) {
        return passagemService.criar(dto);
    }

    @GetMapping("/{id}")
    public PassagemResponseDTO buscarPorId(@PathVariable Long id) {
        return passagemService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public PassagemResponseDTO atualizar(@PathVariable Long id, @RequestBody PassagemRequestDTO dto) {
        return passagemService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        passagemService.deletar(id);
    }

    @GetMapping("/busca")
    public List<PassagemResponseDTO> buscarPorDestino(@RequestParam String destino) {
        return passagemService.buscarPorDestino(destino);
    }
}
