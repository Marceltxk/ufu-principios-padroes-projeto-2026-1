public class Main {
    public static void main(String[] args) {

        Acao petr4 = new Acao("PETR4", 30.0);

        AcaoBroker broker = new AcaoBroker();

        Investidor joao = new Investidor("João", 25.0, 35.0, broker);

        Investidor maria = new Investidor("Maria", 20.0, 40.0, broker);

        petr4.addObserver(joao);
        petr4.addObserver(maria);

        System.out.println("Preço = 28");
        petr4.setPreco(28);

        System.out.println();

        System.out.println("Preço = 24");
        petr4.setPreco(24);

        System.out.println();

        System.out.println("Preço = 36");
        petr4.setPreco(36);

        System.out.println();

        System.out.println("Preço = 42");
        petr4.setPreco(42);

    }
}