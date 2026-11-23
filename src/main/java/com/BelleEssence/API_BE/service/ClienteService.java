package com.BelleEssence.API_BE.service;

import com.BelleEssence.API_BE.dto.CadastroRequestDTO;
import com.BelleEssence.API_BE.dto.LoginRequestDTO;
import com.BelleEssence.API_BE.dto.UsuarioResponseDTO;
import com.BelleEssence.API_BE.exceptions.AcessoNegadoException;
import com.BelleEssence.API_BE.exceptions.ConflitoDeDadosException;
import com.BelleEssence.API_BE.exceptions.RecursoNaoEncontradoException;
import com.BelleEssence.API_BE.model.Cliente;
import com.BelleEssence.API_BE.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    private ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository= clienteRepository;
    }

    public UsuarioResponseDTO cadastrar(CadastroRequestDTO dto){
        if(clienteRepository.existsByEmail(dto.email())){
            throw new ConflitoDeDadosException("Já existe um cliente cadastrado com esse email.");
        }

        Cliente novoCliente = new Cliente(dto.name(), dto.email(), dto.passw());
        Cliente salvo = clienteRepository.save(novoCliente);

        return UsuarioResponseDTO.fromCliente(salvo);
    }

    public UsuarioResponseDTO login(LoginRequestDTO dto){
        Cliente cliente = clienteRepository.findByEmail(dto.email()).orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado."));

        if(!cliente.getPassw().equals(dto.passw())){
            throw new AcessoNegadoException("Senha incorreta.");
        }

        return UsuarioResponseDTO.fromCliente(cliente);
    }

    public List<UsuarioResponseDTO> listarTodosClientes(){
        return clienteRepository.findAll().stream().map(UsuarioResponseDTO::fromCliente).toList();
    }

    public UsuarioResponseDTO buscarPorId(Long id){
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado."));
        return UsuarioResponseDTO.fromCliente(cliente);
    }

}
