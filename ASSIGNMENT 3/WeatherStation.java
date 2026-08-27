import java.util.Observable;
import java.util.Observer;

// WeatherData is the Observable (Subject)
class WeatherData extends Observable {

    private float temperature;
    private float humidity;
    private float pressure;

    // Called when weather measurements change
    public void measurementsChanged() {
        setChanged();
        notifyObservers();
    }

    // Set new weather measurements
    public void setMeasurements(float temperature, float humidity, float pressure) {

        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;

        measurementsChanged();
    }

    // Getter methods
    public float getTemperature() {
        return temperature;
    }

    public float getHumidity() {
        return humidity;
    }

    public float getPressure() {
        return pressure;
    }
}

// Observer class
class WeatherDisplay implements Observer {

    public void update(Observable observable, Object arg) {

        WeatherData weather = (WeatherData) observable;

        System.out.println("\nWeather Information:");
        System.out.println("Temperature: " + weather.getTemperature() + " °C");
        System.out.println("Humidity: " + weather.getHumidity() + " %");
        System.out.println("Pressure: " + weather.getPressure() + " hPa");
    }
}

// Main class
public class WeatherStation {

    public static void main(String[] args) {

        // Create WeatherData object
        WeatherData weatherData = new WeatherData();

        // Create Observer
        WeatherDisplay display = new WeatherDisplay();

        // Register observer
        weatherData.addObserver(display);

        // Set weather measurements
        weatherData.setMeasurements(30.5f, 65.0f, 1012.5f);

        weatherData.setMeasurements(28.0f, 70.0f, 1010.0f);
    }
}