package com.BelleEssence.API_BE.service;

import com.BelleEssence.API_BE.dto.CadastroRequestDTO;
import com.BelleEssence.API_BE.dto.LoginRequestDTO;
import com.BelleEssence.API_BE.dto.LoginResponseDTO;
import com.BelleEssence.API_BE.dto.UsuarioResponseDTO;
import com.BelleEssence.API_BE.exceptions.AcessoNegadoException;
import com.BelleEssence.API_BE.exceptions.ConflitoDeDadosException;
import com.BelleEssence.API_BE.exceptions.RecursoNaoEncontradoException;
import com.BelleEssence.API_BE.model.Admin;
import com.BelleEssence.API_BE.repository.AdminRepository;
import com.BelleEssence.API_BE.security.TokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AdminService(AdminRepository adminRepository, PasswordEncoder passwordEncoder, TokenService tokenService){
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public LoginResponseDTO cadastrar(CadastroRequestDTO dto) {
        if (adminRepository.existsByEmail(dto.email())) {
            throw new ConflitoDeDadosException("Já existe um especialista cadastrado com esse email.");
        }

        Admin admin = new Admin(dto.name(), dto.email(), dto.passw());
        admin.setSenhaCriptografada(passwordEncoder.encode(dto.passw()));

        Admin salvo = adminRepository.save(admin);
        String token = tokenService.gerarToken(salvo);

        return new LoginResponseDTO(token, UsuarioResponseDTO.fromAdmin(salvo));
    }

    public LoginResponseDTO login(LoginRequestDTO dto){
        Admin admin = adminRepository.findByEmail(dto.email()).orElseThrow(() -> new RecursoNaoEncontradoException("Especialista não encontrado."));

        if(!passwordEncoder.matches(dto.passw(), admin.getPassw())){
            throw new AcessoNegadoException("Senha incorreta.");
        }

        String token = tokenService.gerarToken(admin);
        return new LoginResponseDTO(token, UsuarioResponseDTO.fromAdmin(admin));
    }

    public List<UsuarioResponseDTO> listarTodosEspecialistas(){
        return adminRepository.findAll().stream().map(UsuarioResponseDTO::fromAdmin).toList();
    }

}
