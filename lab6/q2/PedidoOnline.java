public class PedidoOnline extends Pedido {

    public PedidoOnline(int quantidadeItens, double valorItem) {
        super(quantidadeItens, valorItem);
    }

    @Override
    protected void processarPagamento() {
        System.out.println("Pagamento online realizado.");
        System.out.println("Total: R$ " + calcularTotal());
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("Entrega será realizada no endereco do cliente.");
    }

}