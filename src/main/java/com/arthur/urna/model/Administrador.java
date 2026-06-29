package com.arthur.urna.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "administrador")
public class Administrador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   private String nome;
    @Column(unique = true)
    private String login;
   @Column(name = "senha_hash")
    private String senhaHash;
   private Boolean ativo = true;
    @Column(name = "created_at")
   private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Administrador(){

    };

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    public String getLogin(){
        return login;
    }
    public void setLogin(String login){
        this.login = login;
    }

    public String getSenhaHash(){
        return senhaHash;
    }
    public void setSenhaHash(String senhaHash) {this.senhaHash = senhaHash; }

    public Boolean getAtivo(){
        return ativo;
    }
    public void setAtivo(Boolean ativo) {this.ativo = ativo; }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt(){
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt){
        this.updatedAt = updatedAt;
    }

}
