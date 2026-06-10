package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void helloWorld() {
        System.out.println("Hello, World!");
    }

    public static void main(String[] args) {
        helloWorld();

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.

        Produto produto1 = new Produto("CAD", "CADERNO", 18);
        Produto produto2 = new Produto("CAZ", "CANETA AZUL", 1.5);
        Produto produto3 = new Produto("LAP", "LÁPIS", 1.2);

        ItemPedido item1 = new ItemPedido(produto1, 2);
        ItemPedido item2 = new ItemPedido(produto2, 1);
        ItemPedido item3 = new ItemPedido(produto3, 1);

        Pedido pedido = new Pedido();
        pedido.adicionarItem(item1);
        pedido.adicionarItem(item3);
        pedido.adicionarItem(item2);

        System.out.println("RESUMO DO PEDIDO");

        for (ItemPedido item : pedido.getItens()) {
            System.out.println("Código: " + item.getProduto().getCodigo() +
                    " | Nome: " + item.getProduto().getNome() +
                    " | Quantidade: " + item.getQuantidade() +
                    " | Subtotal: " + item.getSubtotal());
        }

        System.out.println();
        System.out.println("TOTAL");
        System.out.println("Total do pedido: " + pedido.getTotalPedido());
    }
}
