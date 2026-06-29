public class Investidor implements Observer {

    private String nome;
    private double limiteMinimo;
    private double limiteMaximo;
    private AcaoBroker broker;

    public Investidor(String nome, double limiteMinimo, double limiteMaximo, AcaoBroker broker) {
        this.nome = nome;
        this.limiteMinimo = limiteMinimo;
        this.limiteMaximo = limiteMaximo;
        this.broker = broker;
    }

    @Override
    public void update(String nomeAcao, double preco) {

        System.out.println(nome + " recebeu atualização: " + nomeAcao + " = R$ " + preco);

        if (preco <= limiteMinimo) {
            broker.comprar(nomeAcao, preco);
        }

        if(preco >= limiteMaximo) {
            broker.vender(nomeAcao, preco);
        }

    }

}