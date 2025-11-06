package agluzhin.interfaces;

import java.net.http.HttpResponse;

public interface WeatherService {
    HttpResponse<String> getWeatherByCoordinates(float lat, float lon);
}
