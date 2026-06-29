import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {

    private PagamentoStrategy pagamentoStrategy;
    private FreteStrategy freteStrategy;

    private List<Item> itens = new ArrayList<>();

    public CarrinhoDeCompras(PagamentoStrategy pagamentoStrategy, FreteStrategy freteStrategy) {
        this.pagamentoStrategy = pagamentoStrategy;
        this.freteStrategy = freteStrategy;
    }

    public void adicionaItem(Item item) {
        itens.add(item);
    }

    public void removeItem(Item item) {
        itens.remove(item);
    }

    public float calculaTotal() {

        float total = 0;

        for (Item item : itens) {
            total += item.getPreco();
        }

        return total;
    }

    public double calculaFrete() {
        return freteStrategy.calcularFrete(calculaTotal());
    }

    public void realizaPagamento() {
        
        double totalFinal = calculaTotal() + calculaFrete();

        pagamentoStrategy.pagar(totalFinal);
    }

}