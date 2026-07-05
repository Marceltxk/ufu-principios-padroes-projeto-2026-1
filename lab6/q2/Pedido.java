public abstract class Pedido {

    protected int quantidadeItens;
    protected double valorItem;

    public Pedido(int quantidadeItens, double valorItem) {
        this.quantidadeItens = quantidadeItens;
        this.valorItem = valorItem;
    }

    // Template Method
    public final void processarPedido() {
        processarPagamento();
        decidirEntrega();
        System.out.println("----------------------------");
    }

    protected double calcularTotal() {
        return quantidadeItens * valorItem;
    }

    protected abstract void processarPagamento();
    
    protected abstract void decidirEntrega();

}