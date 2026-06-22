public class Cafeteria {

    public static void main(String[] args) {

        // Espresso com leite e chocolate
        Bebida bebida1 = new Chocolate(new Leite(new Espresso()));

        // Decaf com canela e chocolate
        Bebida bebida2 = new Chocolate(new Canela(new Decaf()));

        System.out.println("=== CAFETERIA ===");

        System.out.println("\nPedido 1:");
        System.out.println("Descrição: " + bebida1.getDescricao());
        System.out.println("Custo: R$ " + bebida1.calculaCusto());

        System.out.println("\nPedido 2:");
        System.out.println("Descrição: " + bebida2.getDescricao());
        System.out.println("Custo: R$ " + bebida2.calculaCusto());
    }
}