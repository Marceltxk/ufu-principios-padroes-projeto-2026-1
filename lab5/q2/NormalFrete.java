public class NormalFrete implements FreteStrategy {

    @Override
    public double calcularFrete(double valorCompra) {
        return valorCompra * 0.05;
    }

}