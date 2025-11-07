package agluzhin.services;

import java.net.http.*;
import java.net.URI;
import java.util.Locale;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import agluzhin.interfaces.services.WeatherService;
import agluzhin.config.Config;
import agluzhin.readers.JsonReader;

public class YandexWeatherService implements WeatherService {
    private final HttpClient client;
    private final String baseUrl;

    public YandexWeatherService() {
        client = HttpClient.newHttpClient();
        baseUrl = Config.getBaseUrl();
    }

    @Override
    public HttpResponse<String> getWeatherByCoordinates(float lat, float lon) {
        String url = String.format(Locale.US, "%s?lat=%.6f&lon=%.6f", baseUrl, lat, lon);
        return getApiRequest(url);
    }

    @Override
    public HttpResponse<String> getWeatherByCoordinates(float lat, float lon, int limit) {
        String url = String.format(Locale.US, "%s?lat=%.6f&lon=%.6f&limit=%d", baseUrl, lat, lon, limit);
        return getApiRequest(url);
    }

    @Override
    public int getTemperatureFromFile(JsonReader JR, String filePath) {
        JsonObject fact = JR.readFromFile(filePath).getAsJsonObject("fact");
        return fact.get("temp").getAsInt();
    }

    @Override
    public int getMeanTemperatureFromFile(JsonReader JR, String filePath) {
        int temperatureSum = 0;
        int limit = 0;
        try {
            JsonArray forecasts = JR.readFromFile(filePath).getAsJsonArray("forecasts");

            for (var element : forecasts) {
                JsonElement tempElement = element.getAsJsonObject()
                        .getAsJsonObject("parts")
                        .getAsJsonObject("day")
                        .get("temp_avg");

                if (tempElement != null && tempElement.isJsonPrimitive() &&
                        tempElement.getAsJsonPrimitive().isNumber()) {
                    temperatureSum += tempElement.getAsInt();
                    limit++;
                }
            }

            if (limit == 0) {
                throw new IllegalStateException("нет допустимых данных о температуре.");
            }

            return temperatureSum / limit;
        } catch (Exception e) {
            System.err.printf("\nОшибка: %s.\n", e.getMessage());
        }
        return temperatureSum / limit;
    }

    private HttpResponse<String> getApiRequest(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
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
