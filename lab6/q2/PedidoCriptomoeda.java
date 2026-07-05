public class PedidoCriptomoeda extends Pedido {

    public PedidoCriptomoeda(int quantidadeItens, double valorItem) {
        super(quantidadeItens, valorItem);
    }

    @Override
    protected void processarPagamento() {
        System.out.println("Pagamento realizado via criptomoeda.");
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("Entrega sera realizada apos confirmacao de blockchain.");
    }

}