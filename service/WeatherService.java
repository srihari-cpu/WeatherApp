package weatherApp.service;
import model.Weather;
import util.ApiClient;
import org.json.JSONObject;
public class WeatherService {

    private static final String API_KEY = "Paste_your_API_Key_Here";

    public Weather getWeather(String city) throws Exception {

        String apiUrl = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + API_KEY + "&units=metric";

        String response = ApiClient.sendGetRequest(apiUrl);

        JSONObject json = new JSONObject(response);

        String cityName = json.getString("name");
        JSONObject main = json.getJSONObject("main");
        double temp = main.getDouble("temp");
        int humidity = main.getInt("humidity");
        String description = json.getJSONArray("weather")
                .getJSONObject(0)
                .getString("description");

        return new Weather(cityName, temp, humidity, description);
    }
}
