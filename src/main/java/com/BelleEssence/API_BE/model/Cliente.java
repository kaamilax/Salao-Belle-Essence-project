package com.BelleEssence.API_BE.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "clientes")
public class Cliente extends Cadastro{

    public Cliente(){
        super();
    }

    public Cliente(String name, String email, String passw){
        super(name, email, passw);
    }

}
