public class Cafe extends Bebida {

    @Override
    public void preparaBebida() {
        System.out.println("Passando o cafe.");
    }

    @Override
    public void adicionaCondimentos() {
        System.out.println("Adicionando acucar.");
    }

}