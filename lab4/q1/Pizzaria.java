public class Pizzaria {

    public static void main(String[] args) {

        Pizza marguerita = new Tomate(new Queijo(new MassaFinaPizza()));
        Pizza portuguesa = new Tomate(new Ovo(new Queijo(new MassaEspessaPizza())));

        System.out.println("=== PIZZARIA ===");

        System.out.println("\nPizza Marguerita:");
        System.out.println("Descrição: " + marguerita.getDescricao());
        System.out.println("Custo: R$ " + marguerita.getCusto());

        System.out.println("\nPizza Portuguesa:");
        System.out.println("Descrição: " + portuguesa.getDescricao());
        System.out.println("Custo: R$ " + portuguesa.getCusto());

    }

}