package com.BelleEssence.API_BE.model;

import com.BelleEssence.API_BE.exceptions.EmailForaDoPadraoException;
import com.BelleEssence.API_BE.exceptions.NullException;
import com.BelleEssence.API_BE.exceptions.SenhaForaDoPadraoException;
import com.BelleEssence.API_BE.exceptions.SenhaMenorQuePadraoException;
import jakarta.persistence.*;
import org.apache.catalina.UserDatabase;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;

@MappedSuperclass
public abstract class Cadastro implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_cadastro", nullable = false, updatable = false)
    private LocalDateTime date_of_login;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false)
    private String passw;

    @Column(nullable = false, length = 100)
    private String name;

    public Cadastro(){

    }

    public Cadastro(String name, String email, String passw){
        setName(name);
        setEmail(email);
        setPassw(passw);
    }

    @PrePersist
    public void onCreate(){
        this.date_of_login = LocalDateTime.now();
    }

    @Override
    public String getPassword(){
        return this.passw;
    }

    @Override
    public String getUsername(){
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired(){
        return true;
    }

    @Override
    public boolean isAccountNonLocked(){
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired(){
        return true;
    }

    @Override
    public boolean isEnabled(){
        return true;
    }

    public void setSenhaCriptografada(String senhaHash){
        this.passw = senhaHash;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {

        if(name == null || name.isBlank()){
            throw new NullException("O nome não pode ser nulo ou vazio.");
        }

        this.name = name;
    }

    public void setEmail(String email) {

        if(email == null || email.isBlank()) throw new IllegalArgumentException("The Email cannot by null or empty.");

        if(!email.matches("([a-zA-Z\\d\\._-])+@([a-zA-Z])+(\\.([a-zA-Z])+)+")){
            throw new EmailForaDoPadraoException("O email deve estar no padrão correto.");
        }

        this.email = email;
    }

    public void setPassw(String passw) {

        if(passw == null || passw.isBlank()){
            throw new NullException("A senha não pode ser nula ou vazia.");
        }

        if(passw.length() < 6){
            throw new SenhaMenorQuePadraoException("Senha deve conter pelo menos 6 dígitos.");
        }

        boolean cStringUpper=false, cDig=false, cStringLower=false;
        for (int i = 0; i < passw.length(); i++) {

            if(Character.isDigit(passw.charAt(i))){
                cDig = true;
                continue;
            }

            if(Character.isUpperCase(passw.charAt(i))){
                cStringUpper = true;
                continue;
            }

            if(Character.isLowerCase(passw.charAt(i))){
                cStringLower = true;
            }
        }

        if(!cStringLower || !cStringUpper || !cDig){
            throw new SenhaForaDoPadraoException("The password must contain at least one digit, one uppercase letter, and one lowercase letter.");
        }

        this.passw = passw;
    }

    public String getEmail() {
        return email;
    }

    public String getPassw() {
        return passw;

    }

    public String getName() {
        return name;
    }

    public LocalDateTime getDate_of_login() {
        return date_of_login;
    }

    public Long getId() {
        return id;
    }
}