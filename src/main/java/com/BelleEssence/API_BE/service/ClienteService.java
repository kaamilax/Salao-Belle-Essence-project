package com.BelleEssence.API_BE.service;

import com.BelleEssence.API_BE.dto.CadastroRequestDTO;
import com.BelleEssence.API_BE.dto.LoginRequestDTO;
import com.BelleEssence.API_BE.dto.LoginResponseDTO;
import com.BelleEssence.API_BE.dto.UsuarioResponseDTO;
import com.BelleEssence.API_BE.exceptions.AcessoNegadoException;
import com.BelleEssence.API_BE.exceptions.ConflitoDeDadosException;
import com.BelleEssence.API_BE.exceptions.RecursoNaoEncontradoException;
import com.BelleEssence.API_BE.model.Cliente;
import com.BelleEssence.API_BE.repository.ClienteRepository;
import com.BelleEssence.API_BE.security.TokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    private ClienteService(ClienteRepository clienteRepository, PasswordEncoder passwordEncoder, TokenService tokenService){
        this.clienteRepository= clienteRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public LoginResponseDTO cadastrar(CadastroRequestDTO dto) {
        if (clienteRepository.existsByEmail(dto.email())) {
            throw new ConflitoDeDadosException("Já existe um cliente cadastrado com esse email.");
        }

        Cliente novoCliente = new Cliente(dto.name(), dto.email(), dto.passw());
        novoCliente.setSenhaCriptografada(passwordEncoder.encode(dto.passw()));

        Cliente salvo = clienteRepository.save(novoCliente);
        String token = tokenService.gerarToken(salvo);

        return new LoginResponseDTO(token, UsuarioResponseDTO.fromCliente(salvo));
    }

    public LoginResponseDTO login(LoginRequestDTO dto){
        Cliente cliente = clienteRepository.findByEmail(dto.email()).orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado."));

        if(!passwordEncoder.matches(dto.passw(), cliente.getPassw())){
            throw new AcessoNegadoException("Senha incorreta.");
        }

        String token = tokenService.gerarToken(cliente);
        return new LoginResponseDTO(token, UsuarioResponseDTO.fromCliente(cliente));
    }

    public List<UsuarioResponseDTO> listarTodosClientes(){
        return clienteRepository.findAll().stream().map(UsuarioResponseDTO::fromCliente).toList();
    }

    public UsuarioResponseDTO buscarPorId(Long id){
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado."));
        return UsuarioResponseDTO.fromCliente(cliente);
    }

}
