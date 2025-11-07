package agluzhin.config;

import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Проверка работы класса \"Config\":")
class ConfigTest {

    @DisplayName("Получение \"api.secret.key\".")
    @org.junit.jupiter.api.Test
    void getApiSecretKey() {
        String apiKey = Config.getApiSecretKey();
        assertNotNull(apiKey);
    }

    @DisplayName("Получение \"base.url\".")
    @org.junit.jupiter.api.Test
    void getBaseUrl() {
        String baseUrl = Config.getBaseUrl();
        assertNotNull(baseUrl);
    }
}