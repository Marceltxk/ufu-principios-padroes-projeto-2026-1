public class Cha extends Bebida {

    @Override
    public void preparaBebida() {
        System.out.println("Colocando o sache de cha na agua quente.");
    }

    @Override
    public void adicionaCondimentos() {
        System.out.println("Adicionando limao.");
    }
}