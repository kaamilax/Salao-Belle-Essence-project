package com.BelleEssence.API_BE.dto;

import com.BelleEssence.API_BE.model.Admin;
import com.BelleEssence.API_BE.model.Cliente;

import java.time.LocalDateTime;

public record UsuarioResponseDTO(
        Long id,
        String name,
        String email,
        String perfil,
        LocalDateTime dataCadastro

) {
    public static UsuarioResponseDTO fromCliente(Cliente c){
        return new UsuarioResponseDTO(c.getId(), c.getName(), c.getEmail(), "CLIENTE", c.getDate_of_login());
    }

    public static UsuarioResponseDTO fromAdmin(Admin a){
        return new UsuarioResponseDTO(a.getId(), a.getName(), a.getEmail(), "ADMIN", a.getDate_of_login());
    }

}
