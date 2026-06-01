public class FabricanteCelularSingleton {

    private static FabricanteCelular apple;

    private static FabricanteCelular samsung;

    private FabricanteCelularSingleton(){}

    public static FabricanteCelular getAppleInstance() {

        if(apple == null) {
            apple = new AppleFactory();
        }
        return apple;
    }

    public static FabricanteCelular getSamsungInstance() {
        
        if(samsung == null) {
            samsung = new SamsungFactory();
        }
        return samsung;
    }



}