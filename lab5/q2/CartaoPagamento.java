public class CartaoPagamento implements PagamentoStrategy {

    @Override
    public void pagar(double total) {
        System.out.println("Pagamento via Cartão de Crédito");
        System.out.println("Valor pago: R$ " + total);
    }

}