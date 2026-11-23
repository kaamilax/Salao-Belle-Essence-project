package com.BelleEssence.API_BE.controller;

import com.BelleEssence.API_BE.dto.AgendamentoRequestDTO;
import com.BelleEssence.API_BE.dto.AgendamentoResponseDTO;
import com.BelleEssence.API_BE.service.AgendamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/agendamentos")
@CrossOrigin(origins = "*")
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    public AgendamentoController(AgendamentoService agendamentoService) {
        this.agendamentoService = agendamentoService;
    }

    @PostMapping
    public ResponseEntity<AgendamentoResponseDTO> criar(@RequestBody AgendamentoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agendamentoService.criar(dto));
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<AgendamentoResponseDTO>> listarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(agendamentoService.listarPorCliente(clienteId));
    }

    @GetMapping("/admin/{adminId}")
    public ResponseEntity<List<AgendamentoResponseDTO>> listarPorAdmin(@PathVariable Long adminId) {
        return ResponseEntity.ok(agendamentoService.listarPorAdmin(adminId));
    }

    @DeleteMapping("/{agendamentoId}/admin/{adminId}")
    public ResponseEntity<Void> cancelarPorAdmin(
            @PathVariable Long agendamentoId,
            @PathVariable Long adminId) {
        agendamentoService.cancelarPorAdmin(agendamentoId, adminId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{agendamentoId}/cliente/{clienteId}")
    public ResponseEntity<Void> cancelarPorCliente(
            @PathVariable Long agendamentoId,
            @PathVariable Long clienteId) {
        agendamentoService.cancelarPorCliente(agendamentoId, clienteId);
        return ResponseEntity.noContent().build();
    }


}
