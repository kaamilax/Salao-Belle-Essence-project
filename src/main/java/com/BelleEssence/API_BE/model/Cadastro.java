package com.BelleEssence.API_BE.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@MappedSuperclass
public abstract class Cadastro {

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

    public void setName(String name) {

        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("The name cannot by empty or null");
        }

        this.name = name;
    }

    public void setEmail(String email) {

        if(email == null || email.isBlank()) throw new IllegalArgumentException("The Email cannot by null or empty.");

        if(!email.matches("([a-zA-Z\\d\\._-])+@([a-zA-Z])+(\\.([a-zA-Z])+)+")){
            throw new IllegalArgumentException("The email must be in a standardized format.");
        }

        this.email = email;
    }

    public void setPassw(String passw) {

        if(passw == null || passw.isBlank()){
            throw new IllegalArgumentException("The password cannot by empty or null");
        }

        if(passw.length() < 6){
            throw new IllegalArgumentException("The password must be six characters long.");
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
            throw new IllegalArgumentException("The password must contain at least one digit, one uppercase letter, and one lowercase letter.");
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