/*

Template Method define a estrutura de um algoritmo em uma classe
abstrata, permitindo que subclasses implementem apenas algumas etapas
do processo.

Decorator adiciona novas funcionalidades a um objeto dinamicamente,
sem alterar sua estrutura original, utilizando composicao em vez de
heranca.

 */

public class Main {

    public static void main(String[] args) {

        Pedido pedido1 = new PedidoOnline(3, 50.0);
        Pedido pedido2 = new PedidoLoja(2, 80.0);
        Pedido pedido3 = new PedidoCriptomoeda(5, 20.0);

        pedido1.processarPedido();
        pedido2.processarPedido();
        pedido3.processarPedido();

    }

}