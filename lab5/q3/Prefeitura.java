public class Prefeitura implements Observer {

    @Override
    public void update(double temperatura, double umidade, double vento) {

        System.out.println("Prefeitura");
        System.out.println("Umidade do ar: " + umidade + "%");

        if (umidade < 30) {
            System.out.println("ALERTA: Umidade crítica!");
        }

        System.out.println();

    }

}