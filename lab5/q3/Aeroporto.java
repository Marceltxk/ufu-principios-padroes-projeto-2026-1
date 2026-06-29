public class Aeroporto implements Observer {

    @Override
    public void update(double temperatura, double umidade, double vento) {

        System.out.println("Aeroporto");
        System.out.println("Velocidade do vento: " + vento + "km/h");

        if (vento > 60) {
            System.out.println("ALERTA: Rajadas fortes!");
        }

        System.out.println();

    }

}