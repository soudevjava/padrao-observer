package weather.observer;

public class Main {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        Display display1 = new Display("Display 1");
        Display display2 = new Display("Display 2");

        weatherData.addObserver(display1);
        weatherData.addObserver(display2);

        System.out.println("Alterando temperatura para 25.0°C");
        weatherData.setTemperatura(25.0f);

        System.out.println("\nRemovendo Display 1 e alterando temperatura para 30.5°C");
        weatherData.removeObserver(display1);
        weatherData.setTemperatura(30.5f);
    }
}

