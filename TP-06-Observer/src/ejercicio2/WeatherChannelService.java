package ejercicio2;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherChannelService implements ClimaOnline {
    private static final String apiKey = "5c63b7a7f8727ffc105a469544eda97f";
    private static final String city = "Viedma,Argentina";
    private static final String urlStr = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&units=metric&APPID=" + apiKey;

    @Override
    public String temperatura() {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlStr))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            ObjectMapper mapper = new ObjectMapper();
            ClimaResponse clima = mapper.readValue(response.body(), ClimaResponse.class);
            return String.valueOf(clima.main.temp);
        } catch (Exception e) {
            throw new RuntimeException(e);

        }

    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ClimaResponse {
        public Main main;
        public Weather[] weather;
        public String name;

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Main {
            public double temp;
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Weather {
            public String main;
            public String description;
        }
    }


}


