package br.com.lojalivros;

import java.util.List;

class Pedido {
    private final List<ItemPedido> itens;

    Pedido(List<ItemPedido> itens) {
        this.itens = List.copyOf(itens);
    }

    public int calcularTotal() {
        int total = 0;
        for (ItemPedido item : itens) {
            total += item.precoFinal();
        }
        return total;
    }
}
