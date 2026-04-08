package com.vinicius.cadastro.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "pessoas") // Substitui o @Entity
public class Pessoa {

    @Id // Importante: Esse @Id agora vem do pacote org.springframework.data.annotation.Id
    private String id; // Alterado de Long para String
    private String nome;
    private String telefone;

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}