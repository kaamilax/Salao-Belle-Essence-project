package com.BelleEssence.API_BE.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "Administradores")
public class Admin extends Cadastro{

    public Admin(){
        super();
    }

    public Admin(String name, String email, String passw){
        super(name, email, passw);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(){
        return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"));
    }
}
