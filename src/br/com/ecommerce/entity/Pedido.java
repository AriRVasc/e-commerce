package br.com.ecommerce.entity;

import br.com.ecommerce.enums.StatusPedido;

import java.util.ArrayList;
import java.util.List;


public class Pedido {

    private long id;
    private Cliente cliente;
    private List<ItemPedido> itens = new ArrayList<>();
    private StatusPedido status;

    public Pedido(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente obrigatório");
        }
        this.cliente = cliente;
        this.status = StatusPedido.CRIADO;
    }

    public long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public List<ItemPedido> getItens() {
        return List.copyOf(itens);
    }

    public void adicionarItem(Produto produto, int quantidade) {
        produto.baixarEstoque(quantidade);
        itens.add(new ItemPedido(produto, quantidade));
    }

    public double getValorTotal() {
        return itens.stream()
                .mapToDouble(ItemPedido::getSubtotal)
                .sum();
    }

    public void finalizarPedido() {
        if (itens.isEmpty()) {
            throw new IllegalStateException("Pedido não pode ser finalizado sem itens");
        }

        if (status != StatusPedido.CRIADO) {
            throw new IllegalStateException("Pedido não pode ser finalizado no estado " + status);
        }

        this.status = StatusPedido.PAGO;
    }
}

