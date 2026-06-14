public class Main {

    public static void main(String[] args) {

        Calculadora calculadora = new CalculadoraAdapter(new CalculadoraBinariaImpl());

        System.out.println("10 + 5 = " + calculadora.somar(10, 5));
        System.out.println("10 - 5 = " + calculadora.subtrair(10, 5));
        System.out.println("1o * 5 = " + calculadora.multiplicar(10, 5));

    }

}