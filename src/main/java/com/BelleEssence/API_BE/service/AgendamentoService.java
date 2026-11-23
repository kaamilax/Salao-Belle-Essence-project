package com.BelleEssence.API_BE.service;

import com.BelleEssence.API_BE.dto.AgendamentoRequestDTO;
import com.BelleEssence.API_BE.dto.AgendamentoResponseDTO;
import com.BelleEssence.API_BE.exceptions.AcessoNegadoException;
import com.BelleEssence.API_BE.exceptions.ConflitoDeDadosException;
import com.BelleEssence.API_BE.exceptions.RecursoNaoEncontradoException;
import com.BelleEssence.API_BE.model.Admin;
import com.BelleEssence.API_BE.model.Agendamento;
import com.BelleEssence.API_BE.model.Cliente;
import com.BelleEssence.API_BE.repository.AdminRepository;
import com.BelleEssence.API_BE.repository.AgendamentoRepository;
import com.BelleEssence.API_BE.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendamentoService {

    public final AgendamentoRepository agendamentoRepository;
    public final ClienteRepository clienteRepository;
    public final AdminRepository adminRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository, ClienteRepository clienteRepository, AdminRepository adminRepository){
        this.agendamentoRepository = agendamentoRepository;
        this.clienteRepository = clienteRepository;
        this.adminRepository = adminRepository;
    }

    public AgendamentoResponseDTO criar(AgendamentoRequestDTO dto){
        boolean horarioOcupado = agendamentoRepository.existsByAdminIdAndDataAgendamentoAndHorario(dto.adminId(), dto.dataAgendamento(), dto.horario());

        if(horarioOcupado){
            throw new ConflitoDeDadosException("Este horário já está reservado para esse especialista.");
        }

        Cliente cliente = clienteRepository.findById(dto.clientId()).orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado."));

        Admin admin = adminRepository.findById(dto.adminId()).orElseThrow(() -> new RecursoNaoEncontradoException("Especialista não encontrado."));

        Agendamento agendamento = new Agendamento(cliente, admin, dto.servico(), dto.preco(), dto.horario(), dto.dataAgendamento());

        Agendamento salvo = agendamentoRepository.save(agendamento);

        return AgendamentoResponseDTO.fromEntity(salvo);

    }

    public List<AgendamentoResponseDTO> listarPorCliente(Long clientId){
        return agendamentoRepository.findByClienteId(clientId).stream().map(AgendamentoResponseDTO::fromEntity).toList();
    }

    public List<AgendamentoResponseDTO> listarPorAdmin(Long adminId){
        return agendamentoRepository.findByAdminId(adminId).stream().map(AgendamentoResponseDTO::fromEntity).toList();
    }

    public void cancelarPorAdmin(Long agendamentoId, Long adminId){
        Agendamento agendamento = agendamentoRepository.findById(agendamentoId).orElseThrow(() -> new RecursoNaoEncontradoException("Agendamento não encontrado."));

        if(!agendamento.getAdmin().getId().equals(adminId)){
            throw new AcessoNegadoException("Você não tem permissão para cancelar agendamentos.");
        }

        agendamentoRepository.delete(agendamento);

    }

    public void cancelarPorCliente(Long agendamentoId, Long clienteId){
        Agendamento agendamento = agendamentoRepository.findById(agendamentoId).orElseThrow(() -> new RecursoNaoEncontradoException("Agendamento não encontrado."));

        if(!agendamento.getCliente().getId().equals(clienteId)){
            throw new AcessoNegadoException("Você não tem permissão para cancelar agendamentos.");
        }

        agendamentoRepository.delete(agendamento);
    }
}