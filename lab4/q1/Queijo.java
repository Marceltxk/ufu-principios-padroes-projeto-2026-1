public class Queijo extends PizzaDecorator {

    public Queijo(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        String descricaoSemQueijo = super.getDescricao();
        return descricaoSemQueijo = " queijo";
    }

    @Override
    public double getCusto() {
        double custoSemQueijo = super.getCusto();
        return custoSemQueijo + 4.00;
    }

}