package com.BelleEssence.API_BE;


import com.BelleEssence.API_BE.dto.AgendamentoRequestDTO;
import com.BelleEssence.API_BE.dto.AgendamentoResponseDTO;
import com.BelleEssence.API_BE.exceptions.AcessoNegadoException;
import com.BelleEssence.API_BE.exceptions.ConflitoDeDadosException;
import com.BelleEssence.API_BE.model.Admin;
import com.BelleEssence.API_BE.model.Agendamento;
import com.BelleEssence.API_BE.model.Cliente;
import com.BelleEssence.API_BE.repository.AdminRepository;
import com.BelleEssence.API_BE.repository.AgendamentoRepository;
import com.BelleEssence.API_BE.repository.ClienteRepository;
import com.BelleEssence.API_BE.service.AgendamentoService;
import net.bytebuddy.asm.Advice;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AgendamentoServiceTest {

    @Mock
    private AgendamentoRepository agendamentoRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private AdminRepository adminRepository;

    @InjectMocks
    private AgendamentoService agendamentoService;

    @Test
    @DisplayName("Deve criar um agendamento com sucesso quando os dados forem váldos")
    void deveCriarAgendamentoComSucesso(){
        LocalDate data = LocalDate.of(2026, 12, 15);
        LocalTime horario = LocalTime.of(10, 0);

        AgendamentoRequestDTO dto = new AgendamentoRequestDTO(1L, 2L, "Corte Feminino", 90.0, data, horario);

        Cliente clienteFalso = new Cliente();
        clienteFalso.setId(1L);
        clienteFalso.setName("Marina");

        Admin adminFalso = new Admin();
        adminFalso.setId(2L);
        adminFalso.setName("Carmilla");

        when(agendamentoRepository.existsByAdminIdAndDataAgendamentoAndHorario(adminFalso.getId(), data, horario)).thenReturn(false);

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(clienteFalso));
        when(adminRepository.findById(2L)).thenReturn(Optional.of(adminFalso));

        when(agendamentoRepository.save(any(Agendamento.class))).thenAnswer(invocation -> invocation.getArgument(0));

        AgendamentoResponseDTO result = agendamentoService.criar(dto);

        assertNotNull(result);
        assertEquals("Corte Feminino", result.servico());
        assertEquals("Marina", result.nomeCliente());
        assertEquals("Carmilla", result.nomeAdmin());

        verify(agendamentoRepository, times(1)).save(any(Agendamento.class));

    }

    @Test
    @DisplayName("Deve lançar ConflitoDeDadosException quando os horários forem iguais")
    void deveLancarExceptionQuandoHorarioEstiverOcupado(){
        LocalDate data = LocalDate.of(2026, 12,15);
        LocalTime horario = LocalTime.of(10,0);

        AgendamentoRequestDTO dto = new AgendamentoRequestDTO(1L, 2L, "Corte Feminino", 90.0, data, horario);

        when(agendamentoRepository.existsByAdminIdAndDataAgendamentoAndHorario(2L, data, horario)).thenReturn(true);

        assertThrows(ConflitoDeDadosException.class, () -> {agendamentoService.criar(dto);});

        verify(clienteRepository, never()).findById(any());
        verify(agendamentoRepository, never()).save(any());

    }

    @Test
    @DisplayName("Deve cancelar agendamento com sucesso")
    void deveCancelarAgendamentoComSucesso(){

        LocalDate data = LocalDate.of(2026, 12, 15);
        LocalTime horario = LocalTime.of(10,0);

        Cliente clienteF = new Cliente();
        clienteF.setName("Lucia");
        clienteF.setId(3L);

        Admin adminF = new Admin();
        adminF.setName("claudia");
        adminF.setId(1L);

        Agendamento agendamentoF = new Agendamento(clienteF,adminF, "corte", 90.0, horario, data);
        agendamentoF.setId(1L);

        when(agendamentoRepository.findById(1L)).thenReturn(Optional.of(agendamentoF));

        agendamentoService.cancelarPorAdmin(agendamentoF.getId(), adminF.getId());

    }


    @Test
    @DisplayName("Deve lançar AcessoNegadoException")
    void deveLancarAcessoNegadoException(){

        LocalDate data = LocalDate.of(2026, 12, 15);
        LocalTime horario = LocalTime.of(10,0);

        Cliente clienteF = new Cliente();
        clienteF.setName("Lucia");
        clienteF.setId(1L);

        Admin adminF = new Admin();
        adminF.setName("claudia");
        adminF.setId(2L);

        Agendamento agendamentoF = new Agendamento(clienteF,adminF, "corte", 90.0, horario, data);
        agendamentoF.setId(1L);

        //when sempre vai um repository e nunca um service (obj real);
        when(agendamentoRepository.findById(1L)).thenReturn(Optional.of(agendamentoF));

        assertThrows(AcessoNegadoException.class, () -> {agendamentoService.cancelarPorAdmin(agendamentoF.getId(), 9L);});

//        verify(agendamentoRepository, never()).delete(any());

    }

}
