package com.BelleEssence.API_BE.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "Administradores")
public class Admin extends Cadastro{

    public Admin(){
        super();
    }

    public Admin(String name, String email, String passw){
        super(name, email, passw);
    }
}
