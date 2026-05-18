package com.br.infnet.tp2dr1.services;

import com.br.infnet.tp2dr1.dtos.PassagemRequestDTO;
import com.br.infnet.tp2dr1.dtos.PassagemResponseDTO;
import com.br.infnet.tp2dr1.models.Passagem;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class PassagemService {

    private List<Passagem> passagens = new ArrayList<>();
    private Long idCounter = 1L;

    public PassagemService() {
        passagens.add(new Passagem(idCounter++, "Ana Silva", 1, "Sao Paulo", "Rio de Janeiro", LocalDate.of(2026, 6, 10), "Reservada"));
        passagens.add(new Passagem(idCounter++, "Bruno Lima", 2, "Rio de Janeiro", "Belo Horizonte", LocalDate.of(2026, 6, 11), "Confirmada"));
        passagens.add(new Passagem(idCounter++, "Carla Mendes", 3, "Curitiba", "Sao Paulo", LocalDate.of(2026, 6, 12), "Reservada"));
    }

    public List<PassagemResponseDTO> listarTodas() {
        return passagens.stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public PassagemResponseDTO criar(PassagemRequestDTO dto) {
        validarAssentoDisponivel(dto.getAssento(), null);

        Passagem passagem = toModel(dto);
        passagem.setId(idCounter++);
        passagens.add(passagem);

        return toResponseDTO(passagem);
    }

    public PassagemResponseDTO buscarPorId(Long id) {
        return toResponseDTO(encontrarPorId(id));
    }

    public PassagemResponseDTO atualizar(Long id, PassagemRequestDTO dto) {
        Passagem passagem = encontrarPorId(id);
        validarAssentoDisponivel(dto.getAssento(), id);
        atualizarDados(passagem, dto);
        return toResponseDTO(passagem);
    }

    public void deletar(Long id) {
        encontrarPorId(id);
        passagens.removeIf(p -> p.getId().equals(id));
    }

    public List<PassagemResponseDTO> buscarPorDestino(String destino) {
        return passagens.stream()
                .filter(p -> p.getDestino() != null && p.getDestino().equalsIgnoreCase(destino))
                .map(this::toResponseDTO)
                .toList();
    }

    private Passagem toModel(PassagemRequestDTO dto) {
        Passagem passagem = new Passagem();
        atualizarDados(passagem, dto);
        return passagem;
    }

    private PassagemResponseDTO toResponseDTO(Passagem passagem) {
        return new PassagemResponseDTO(
                passagem.getId(),
                passagem.getPassageiro(),
                passagem.getAssento(),
                passagem.getOrigem(),
                passagem.getDestino(),
                passagem.getData(),
                passagem.getStatus()
        );
    }

    private void atualizarDados(Passagem passagem, PassagemRequestDTO dto) {
        passagem.setPassageiro(dto.getPassageiro());
        passagem.setAssento(dto.getAssento());
        passagem.setOrigem(dto.getOrigem());
        passagem.setDestino(dto.getDestino());
        passagem.setData(dto.getData());
        passagem.setStatus(dto.getStatus());
    }

    private Passagem encontrarPorId(Long id) {
        return passagens.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Passagem não encontrada"));
    }

    private void validarAssentoDisponivel(Integer assento, Long idAtual) {
        if (assento == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Assento é obrigatório");
        }

        boolean assentoReservado = passagens.stream()
                .anyMatch(p -> Objects.equals(p.getAssento(), assento) && !p.getId().equals(idAtual));

        if (assentoReservado) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Assento já reservado");
        }
    }
}
