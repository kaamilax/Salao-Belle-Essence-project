package com.BelleEssence.API_BE.security;

import com.BelleEssence.API_BE.repository.AdminRepository;
import com.BelleEssence.API_BE.repository.ClienteRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService implements UserDetailsService {

    private final ClienteRepository clienteRepository;
    private final AdminRepository adminRepository;

    public AutenticacaoService(ClienteRepository clienteRepository, AdminRepository adminRepository){
        this.clienteRepository = clienteRepository;
        this.adminRepository = adminRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        return clienteRepository.findByEmail(email).<UserDetails>map(cliente -> cliente).or(() -> adminRepository.findByEmail(email)).orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com o email: " + email));
    }

}
