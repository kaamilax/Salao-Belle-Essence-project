package com.BelleEssence.API_BE.repository;

import com.BelleEssence.API_BE.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    boolean existsByAdminIdAndDataAgendamentoAndHorario(Long adminId, LocalDate DataAgendamento, LocalTime horario);
    List<Agendamento> findByClienteId(Long clienteId);
    List<Agendamento> findByAdminId(Long adminId);

}
