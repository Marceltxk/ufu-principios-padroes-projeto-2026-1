public class Main {
    public static void main(String[] args) {

        PagamentoStrategy pagamento = new PixPagamento();
        FreteStrategy frete = new SedexFrete();

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras(pagamento, frete);

        Item item1 = new Item();
        item1.setPreco(50);

        Item item2 = new Item();
        item2.setPreco(100);

        carrinho.adicionaItem(item1);
        carrinho.adicionaItem(item2);

        System.out.println("Total da compra: R$ " + carrinho.calculaTotal());
        System.out.println("Frete: R$ " + carrinho.calculaFrete());

        carrinho.realizaPagamento();

    }
}