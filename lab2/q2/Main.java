public class Main {

    public static void main(String[] args) {

        IVehicleMaker toyota = VehicleMakerSingleton.getToyotaInstance();

        IVehicleMaker honda = VehicleMakerSingleton.getHondaInstance();

        IVehicle corolla = toyota.makeVehicle("Corolla");

        corolla.start();
        corolla.drive();
        corolla.stop();

        System.out.println();

        IVehicle civic = honda.makeVehicle("Civic");

        civic.start();
        civic.drive();
        civic.stop();
    }
}