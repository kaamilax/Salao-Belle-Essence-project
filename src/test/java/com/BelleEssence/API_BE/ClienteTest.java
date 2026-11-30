package com.BelleEssence.API_BE;

import com.BelleEssence.API_BE.dto.CadastroRequestDTO;
import com.BelleEssence.API_BE.dto.LoginResponseDTO;
import com.BelleEssence.API_BE.exceptions.ConflitoDeDadosException;
import com.BelleEssence.API_BE.exceptions.EmailForaDoPadraoException;
import com.BelleEssence.API_BE.exceptions.SenhaForaDoPadraoException;
import com.BelleEssence.API_BE.exceptions.SenhaMenorQuePadraoException;
import com.BelleEssence.API_BE.model.Cliente;
import com.BelleEssence.API_BE.repository.ClienteRepository;
import com.BelleEssence.API_BE.security.TokenService;
import com.BelleEssence.API_BE.service.ClienteService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ClienteTest {

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private TokenService tokenService;

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    @DisplayName("Deve lançar ConflitoDeDadosException quando cliente já estiver cadastrado.")
    void deveLancarConflitoDeDadosExceptionQuandoClienteEstiverCadastrado(){

        CadastroRequestDTO dto = new CadastroRequestDTO("tamara","tamara@gmail.com", "123Ar3");


        when(clienteRepository.existsByEmail(dto.email())).thenReturn(true);

        assertThrows(ConflitoDeDadosException.class, () -> {clienteService.cadastrar(dto);});

        verify(clienteRepository, never()).save(any(Cliente.class));
    }

    @Test
    @DisplayName("Deve lançar SenhaForaDoPadraoException quando senha estiver fora do padrão esperado.")
    void deveLancarSenhaForaDoPadraoExceptionQuandoSenhaEstiverForaDoPadrao(){

        assertThrows(SenhaForaDoPadraoException.class, () -> {new Cliente("tamara", "tamara@gmail.com", "123AAS");});

    }

    @Test
    @DisplayName("Deve lancar SenhaMenorQuePadraoException quando senha for menor que o padrao esperado.")
    void deveLancarSenhaMenorQuePadraoExceptionQuandoSenhaForMenorQuePadrao(){
        assertThrows(SenhaMenorQuePadraoException.class, () -> {new Cliente("tamara", "tamara@gmail.com", "123AS");});
    }

    @Test
    @DisplayName("Deve lancar EmailForaDoPadraoException quando email estiver fora do padrao esperado.")
    void deveLancarEmailForaDoPadraoExceptionQuandoEmailEstiverForaDoPadrao(){
        assertThrows(EmailForaDoPadraoException.class, () -> {new Cliente("tamara", "@gmail.com", "123A4S");});
    }

    @Test
    @DisplayName("Caminho feliz: deve permitir cadastro normalmente quando dados forem válidos")
    void deveCadastrarCorretamenteQuandoDadosForemValidos() {

        CadastroRequestDTO dto = new CadastroRequestDTO("tamara", "tamara@gmail.com", "123Aw$34");

        when(clienteRepository.existsByEmail(dto.email())).thenReturn(false);
        when(passwordEncoder.encode(dto.passw())).thenReturn("$2a$10$hashSimulado");
        when(clienteRepository.save(any(Cliente.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(tokenService.gerarToken(any(Cliente.class))).thenReturn("token.jwt.simulado");

        LoginResponseDTO resultado = clienteService.cadastrar(dto);

        assertNotNull(resultado);
        assertEquals("token.jwt.simulado", resultado.token());
        assertEquals("tamara", resultado.usuario().name());
        assertEquals("tamara@gmail.com", resultado.usuario().email());
        verify(clienteRepository, times(1)).save(any(Cliente.class));
    }

}
