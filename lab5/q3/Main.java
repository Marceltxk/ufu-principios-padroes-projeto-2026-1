public class Main {

    public static void main(String[] args) {

        CET cet = new CET();

        Prefeitura prefeitura = new Prefeitura();
        Aeroporto aeroporto = new Aeroporto();

        cet.addObserver(prefeitura);
        cet.addObserver(aeroporto);

        cet.setMedidas(28, 45, 30);

        System.out.println("----------------");

        cet.setMedidas(35, 22, 75);

    }

}