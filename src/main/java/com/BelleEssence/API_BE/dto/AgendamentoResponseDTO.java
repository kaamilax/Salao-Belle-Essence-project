package com.BelleEssence.API_BE.dto;

import com.BelleEssence.API_BE.model.Turno;

import com.BelleEssence.API_BE.model.Agendamento;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public record AgendamentoResponseDTO(
        Long id,
        String servico,
        Double preco,
        LocalDate dataAgendamento,
        LocalTime horario,
        Turno turno,
        LocalDateTime criadoEm,
        Long clienteId,
        String nomeCliente,
        Long adminId,
        String nomeAdmin
) {

    public static AgendamentoResponseDTO fromEntity(Agendamento a){
        return new AgendamentoResponseDTO(
                a.getId(),
                a.getServico(),
                a.getPreco(),
                a.getDataAgendamento(),
                a.getHorario(),
                a.getTurno(),
                a.getCriadoEm(),
                a.getCliente().getId(),
                a.getCliente().getName(),
                a.getAdmin().getId(),
                a.getAdmin().getName()
        );
    }
}
