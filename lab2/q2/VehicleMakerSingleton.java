/*
Singleton Pattern:
Garante apenas UMA instância de cada fabricante.
*/

public class VehicleMakerSingleton {

    private static IVehicleMaker toyota;

    private static IVehicleMaker honda;

    private VehicleMakerSingleton() {}

    public static IVehicleMaker getToyotaInstance() {

        if(toyota == null) {
            toyota = new ToyotaFactory();
        }

        return toyota;
    }

    public static IVehicleMaker getHondaInstance() {

        if(honda == null) {
            honda = new HondaFactory();
        }

        return honda;
    }
}