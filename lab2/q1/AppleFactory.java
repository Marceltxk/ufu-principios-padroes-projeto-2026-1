public class AppleFactory implements FabricanteCelular {
    
    @Override
    public Celular constroiCelular(String modelo) {
        if(modelo.equals("IPhoneX")) {
            return new IPhoneX();
        } else {
            return new IPhoneS();
        }
    }
}