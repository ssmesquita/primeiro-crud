package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    private static final double DELTA = 0.001;

    private Produto notebook;
    private Produto caneta;

    @BeforeEach
    void setUp() {
        notebook = new Produto("NTB", "NOTEBOOK", 3000.0);
        caneta = new Produto("CAN", "CANETA", 2.5);
    }

    @Test
    void pedidoVazioTotalZero() {
        Pedido pedido = new Pedido();
        assertEquals(0.0, pedido.getTotalPedido(), DELTA);
    }

    @Test
    void pedidoVazioListaVazia() {
        Pedido pedido = new Pedido();
        assertTrue(pedido.getItens().isEmpty());
    }

    @Test
    void adicionarItemAumentaLista() {
        Pedido pedido = new Pedido();
        pedido.adicionarItem(new ItemPedido(caneta, 1));
        assertEquals(1, pedido.getItens().size());
    }

    @Test
    void totalComUmItem() {
        Pedido pedido = new Pedido();
        pedido.adicionarItem(new ItemPedido(caneta, 4));
        assertEquals(10.0, pedido.getTotalPedido(), DELTA);
    }

    @Test
    void totalComMultiplosItens() {
        Pedido pedido = new Pedido();
        pedido.adicionarItem(new ItemPedido(notebook, 1));
        pedido.adicionarItem(new ItemPedido(caneta, 2));
        assertEquals(3005.0, pedido.getTotalPedido(), DELTA);
    }

    @Test
    void adicionarMesmoItemDuasVezes() {
        Pedido pedido = new Pedido();
        ItemPedido item = new ItemPedido(caneta, 1);
        pedido.adicionarItem(item);
        pedido.adicionarItem(item);
        assertEquals(2, pedido.getItens().size());
        assertEquals(5.0, pedido.getTotalPedido(), DELTA);
    }
}
