package br.com.ecommerce.entity;

public class Produto {

    private Long id;
    private String nome;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        if (preco <= 0) {
            throw new IllegalArgumentException("Preço inválido");
        }
        if (estoque < 0) {
            throw new IllegalArgumentException("Estoque inválido");
        }
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void alterarPreco(double novoPreco) {
        if (novoPreco <= 0) {
            throw new IllegalArgumentException("Preço inválido");
        }
        this.preco = novoPreco;
    }

    public void baixarEstoque(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade inválida");
        }
        if (quantidade > estoque) {
            throw new IllegalArgumentException("Estoque insuficiente");
        }
        estoque -= quantidade;
    }

    public void reporEstoque(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade inválida");
        }
        estoque += quantidade;
    }


}
