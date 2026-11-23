package com.BelleEssence.API_BE.service;

import com.BelleEssence.API_BE.dto.CadastroRequestDTO;
import com.BelleEssence.API_BE.dto.LoginRequestDTO;
import com.BelleEssence.API_BE.dto.UsuarioResponseDTO;
import com.BelleEssence.API_BE.exceptions.AcessoNegadoException;
import com.BelleEssence.API_BE.exceptions.ConflitoDeDadosException;
import com.BelleEssence.API_BE.exceptions.RecursoNaoEncontradoException;
import com.BelleEssence.API_BE.model.Admin;
import com.BelleEssence.API_BE.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    public final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository){
        this.adminRepository = adminRepository;
    }

    public UsuarioResponseDTO cadastrar(CadastroRequestDTO dto){
        if(adminRepository.existsByEmail(dto.email())){
            throw new ConflitoDeDadosException("Já existe um especialista cadastrado com esse email.");
        }

        Admin admin = new Admin(dto.name(), dto.email(), dto.passw());
        Admin salvo = adminRepository.save(admin);

        return UsuarioResponseDTO.fromAdmin(salvo);
    }

    public UsuarioResponseDTO login(LoginRequestDTO dto){
        Admin admin = adminRepository.findByEmail(dto.email()).orElseThrow(() -> new RecursoNaoEncontradoException("Especialista não encontrado."));

        if(!admin.getPassw().equals(dto.passw())){
            throw new AcessoNegadoException("Senha incorreta.");
        }

        return UsuarioResponseDTO.fromAdmin(admin);
    }

    public List<UsuarioResponseDTO> listarTodosEspecialistas(){
        return adminRepository.findAll().stream().map(UsuarioResponseDTO::fromAdmin).toList();
    }

}
