package agluzhin.services;

import java.net.http.*;
import java.net.URI;
import java.util.Locale;

import agluzhin.interfaces.WeatherService;
import agluzhin.config.Config;

public class YandexWeatherService implements WeatherService {
    private final HttpClient client;

    public YandexWeatherService() {
        client = HttpClient.newHttpClient();
    }

    @Override
    public HttpResponse<String> getWeatherByCoordinates(float lat, float lon) {
        try {
            String baseUrl = Config.getBaseUrl();
            String distUrlWithParams = String.format(Locale.US, "%s?lat=%.6f&lon=%.6f", baseUrl, lat, lon);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(distUrlWithParams))
                    .header("X-Yandex-Weather-Key", Config.getApiSecretKey())
                    .GET()
                    .build();

            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            System.out.printf("Ошибка: \"%s\".\nТип: %s.\n", e.getMessage(), e.getClass());
        }
        return null;
    }
}
