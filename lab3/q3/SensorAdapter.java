public class SensorAdapter implements SensorTemperatura {

    private SensorAmericano sensor;

    public SensorAdapter(SensorAmericano sensor) {
        this.sensor = sensor;
    }

    @Override
    public double getTemperatura() {

        double fahrenheit = sensor.getTemperatureFahrenheit();

        return (fahrenheit - 32) * 5 / 9;

    }

}