/*
Factory Pattern:
Centraliza a criação dos veículos Honda.
*/


public class HondaFactory implements IVehicleMaker {

    public IVehicle makeVehicle(String modelo) {

        if (modelo.equals("Civic")) {
            return new Civic();
        }

        if (modelo.equals("City")) {
            return new City();
        }

        return new Fit();
    }
}