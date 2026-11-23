package com.BelleEssence.API_BE.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record AgendamentoRequestDTO(
        Long clientId,
        Long adminId,
        String servico,
        Double preco,
        LocalDate dataAgendamento,
        LocalTime horario

) {
}
