public class TemperatureStatistics implements WeatherObserver {
    private double minimum = Double.POSITIVE_INFINITY;
    private double maximum = Double.NEGATIVE_INFINITY;
    private double total;
    private long count;

    @Override
    public void update(double temperature, double humidity, double pressure) {
        minimum = Math.min(minimum, temperature);
        maximum = Math.max(maximum, temperature);
        total += temperature;
        count++;

        System.out.println("Temperature statistics:");
        System.out.println("Minimum temperature: " + minimum + " °C");
        System.out.println("Maximum temperature: " + maximum + " °C");
        System.out.println("Average temperature: " + total / count + " °C");
        System.out.println("Number of measurements: " + count);
    }
}
