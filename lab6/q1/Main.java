public class Main {

    public static void main(String[] args) {
        
        System.out.println("===== CAFE =====");
        Bebida cafe = new Cafe();
        cafe.fazBebida();

        System.out.println();

        System.out.println("===== CAPUCCINO =====");
        Bebida capuccino = new Capuccino();
        capuccino.fazBebida();

        System.out.println();

        System.out.println("===== CHA =====");
        Bebida cha = new Cha();
        cha.fazBebida();

    }

}