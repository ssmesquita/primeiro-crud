package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    // Lista que guarda todos os itens do pedido
    private List<ItemPedido> itens = new ArrayList<>();

    // Método para adicionar um item ao pedido
    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    // Método para calcular o valor total de todo o pedido
    public double getTotalPedido() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    // Método para ver a lista de itens
    public List<ItemPedido> getItens() {
        return itens;
    }
}
