package com.mygym.demo.models;

public class Plano {
    private Long id;
    private String nome;
    private String preco;
    private String beneficios;
    private boolean destaque;

    public Plano(Long id, String nome, String preco, String beneficios, boolean destaque) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.beneficios = beneficios;
        this.destaque = destaque;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getPreco() { return preco; }
    public void setPreco(String preco) { this.preco = preco; }
    public String getBeneficios() { return beneficios; }
    public void setBeneficios(String beneficios) { this.beneficios = beneficios; }
    public boolean isDestaque() { return destaque; }
    public void setDestaque(boolean destaque) { this.destaque = destaque; }
}