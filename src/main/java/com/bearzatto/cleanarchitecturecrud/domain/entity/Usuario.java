package com.bearzatto.cleanarchitecturecrud.domain.entity;

import java.util.UUID;

public class Usuario {
    // Types
    private UUID id;
    private String nome;
    private String email;

    public Usuario(UUID id, String nome, String email){
        this.id = id;
        this.nome = nome;
        this.email = email;
    }
    public Usuario(String nome, String email){
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.email = email;
    }

    // GETTERS AND SETTERS
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
