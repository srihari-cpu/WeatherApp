package weatherApp;

import service.WeatherService;
import model.Weather;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    WeatherService service = new WeatherService();

    System.out.print("Enter city name: ");
    String city = scanner.nextLine();

    try {
      weatherApp.model.Weather weather = service.getWeather(city);
      System.out.println(weather);
    } catch (Exception e) {
      System.out.println("Error: " + e.getMessage());
    }

    scanner.close();
  }

}
