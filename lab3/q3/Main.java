public class Main {

    public static void main(String[] args) {

        SensorAmericano sensor = new SensorAmericano();

        SensorTemperatura sensorAdaptado = new SensorAdapter(sensor);

        System.out.println("Temperatura: " + sensorAdaptado.getTemperatura() + " °C");

    }

}