public class Main {
    public static void main(String[] args) {

        // Escolha da estrategia
        PagamentoStrategy strategy = new PixPagamento();
        // PagamentoStrategy strategy = new CartaoPagamento();
        // PagamentoStrategy strategy = new BoletoPagamento();

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras(strategy);

        Item bala = new Item();
        bala.setPreco(2.50);

        Item refrigerante = new Item();
        refrigerante.setPreco(8.00);

        Item chocolate = new Item();
        chocolate.setPreco(6.50);

        carrinho.adicionaItem(bala);
        carrinho.adicionaItem(refrigerante);
        carrinho.adicionaItem(chocolate);

        System.out.println("Total: R$ " + carrinho.calculaTotal());

        carrinho.realizaPagamento();

    }
}