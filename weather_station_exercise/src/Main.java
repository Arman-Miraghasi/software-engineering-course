public class Main {
    public static void main(String[] args) throws InterruptedException {
        WeatherStation weatherStation = new WeatherStation();
        CurrentConditionsDisplay display = new CurrentConditionsDisplay();
        TemperatureAlert alert = new TemperatureAlert();

        weatherStation.subscribe(display);
        weatherStation.subscribe(alert);

        System.out.println("--- First measurement ---");
        weatherStation.setMeasurements(24.5, 65, 1013.2);

        System.out.println("--- Second measurement ---");
        weatherStation.setMeasurements(32.4, 52, 1008.7);

        weatherStation.unsubscribe(display);
        System.out.println("--- Third measurement ---");
        weatherStation.setMeasurements(35.2, 48, 1005.3);

        weatherStation.subscribe(display);
        weatherStation.subscribe(new TemperatureStatistics());

        System.out.println("--- Automatic measurements ---");
        WeatherDataGenerator generator = new WeatherDataGenerator();
        while (true) {
            double[] values = generator.getValues();
            weatherStation.setMeasurements(values[0], values[1], values[2]);
            Thread.sleep(1000);
        }
    }
}
