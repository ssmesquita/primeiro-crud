package org.example;

public class Produto {

    private String codigo;
    private String nome;
    private double preco;

    // Construtor para criar o produto
    public Produto(String codigo, String nome,  double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    // Métodos para ler os dados (Getters)
    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
