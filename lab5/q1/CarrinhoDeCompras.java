import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {

    private PagamentoStrategy pagamentoStrategy;
    private List<Item> itens = new ArrayList<>();

    public CarrinhoDeCompras(PagamentoStrategy pagamentoStrategy) {
        this.pagamentoStrategy = pagamentoStrategy;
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

    public void realizaPagamento() {
        pagamentoStrategy.pagar(calculaTotal());
    }

}