package br.com.ecommerce.entity;

public class ItemPedido {

    private long id;
    private Produto produto;
    private double valorUnitario;
    private int quantidade;


    public ItemPedido(Produto produto, int quantidade) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto obrigatório");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade inválida");
        }

        this.produto = produto;
        this.valorUnitario = produto.getPreco(); // preço congelado
        this.quantidade = quantidade;
    }

    public long getId() {
        return id;
    }

    public Produto getProduto() {
        return produto;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getSubtotal() {
        return valorUnitario * quantidade;
    }

    public void alterarQuantidade(int novaQuantidade) {
        if (novaQuantidade <= 0) {
            throw new IllegalArgumentException("Quantidade inválida");
        }
        this.quantidade = novaQuantidade;
    }
}
