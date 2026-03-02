package weatherApp.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiClient {

  public static String sendGetRequest(String urlString) throws Exception {

    URL url = new URL(urlString);
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    connection.setRequestMethod("GET");

    int responseCode = connection.getResponseCode();

    if (responseCode != 200) {
      throw new RuntimeException("Failed : HTTP error code : " + responseCode);
    }

    BufferedReader reader = new BufferedReader(
        new InputStreamReader(connection.getInputStream()));

    StringBuilder response = new StringBuilder();
    String line;

    while ((line = reader.readLine()) != null) {
      response.append(line);
    }

    reader.close();
    connection.disconnect();

    return response.toString();
  }

}
