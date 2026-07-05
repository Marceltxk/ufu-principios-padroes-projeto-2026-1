public class Capuccino extends Bebida {

    @Override
    public void preparaBebida() {
        System.out.println("Preparando cafe e adicionando leite.");
    }

    @Override
    public void adicionaCondimentos() {
        System.out.println("Adicionando canela.");
    }

}