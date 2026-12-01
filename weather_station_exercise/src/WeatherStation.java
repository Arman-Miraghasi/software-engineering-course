import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class WeatherStation {
    private final Set<WeatherObserver> observers = new LinkedHashSet<>();
    private double temperature;
    private double humidity;
    private double pressure;

    public void subscribe(WeatherObserver observer) {
        observers.add(Objects.requireNonNull(observer));
    }

    public void unsubscribe(WeatherObserver observer) {
        observers.remove(observer);
    }

    public void setMeasurements(double temperature, double humidity, double pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        notifyObservers(this.temperature, this.humidity, this.pressure);
    }

    private void notifyObservers(double temperature, double humidity, double pressure) {
        // An observer may change subscriptions during its callback.
        for (WeatherObserver observer : new ArrayList<>(observers)) {
            if (observers.contains(observer)) {
                observer.update(temperature, humidity, pressure);
            }
        }
    }
}
