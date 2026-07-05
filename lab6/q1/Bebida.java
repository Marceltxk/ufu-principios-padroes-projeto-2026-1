public abstract class Bebida {

    // Template Method
    public final void fazBebida() {
        aqueceAgua();
        preparaBebida();
    }

    public void aqueceAgua() {
        System.out.println("Aquecendo agua...");
    }

    public void colocaNaXicara() {
        System.out.println("Colocando na xicara...");
    }

    public abstract void preparaBebida();

    public abstract void adicionaCondimentos();

}