package agluzhin.interfaces.services;

import java.net.http.HttpResponse;

import agluzhin.readers.JsonReader;

public interface WeatherService {
    HttpResponse<String> getWeatherByCoordinates(float lat, float lon);
    HttpResponse<String> getWeatherByCoordinates(float lat, float lon, int limit);

    int getTemperatureFromFile(JsonReader JR, String filePath);
    int getMeanTemperatureFromFile(JsonReader JR, String filePath);
}
