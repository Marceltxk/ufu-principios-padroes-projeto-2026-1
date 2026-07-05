public class PedidoLoja extends Pedido {

    public PedidoLoja(int quantidadeItens, double valorItem) {
        super(quantidadeItens, valorItem);
    }

    @Override
    protected void processarPagamento() {
        System.out.println("Pagamento realizado na loja.");
        System.out.println("Total: R$ " + calcularTotal());
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("Nao ha entrega. Cliente retira o pedido na loja.");
    }

}