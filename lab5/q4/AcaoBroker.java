public class AcaoBroker {

    public void comprar(String acao, double preco) {
        System.out.println("Broker: Comprando " + acao + " por R$ " + preco);
    }

    public void vender(String acao, double preco) {
        System.out.println("Broker: Vendendo " + acao + " por R$ " + preco);
    }

}