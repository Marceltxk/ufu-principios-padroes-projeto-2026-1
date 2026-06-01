/*
Factory Pattern:
A Toyota é responsável por decidir qual veículo criar.
O cliente não instancia diretamente Corolla, Hilux ou Etios.
*/

public class ToyotaFactory implements IVehicleMaker {

    public IVehicle makeVehicle(String modelo) {

        if (modelo.equals("Corolla")) {
            return new Corolla();
        }

        if (modelo.equals("Hilux")) {
            return new Hilux();
        }

        return new Etios();
    }
}