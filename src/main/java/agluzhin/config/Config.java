package agluzhin.config;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;


public final class Config {
    /**
     * Переменная предназначена для хранения пар "ключ-значение", переданных в файл с расширением ".properties".
     */
    private static final Properties PROPERTIES = new Properties();
    /**
     * Переменная предназначена для хранения абсолютного пути к файлу с расширением ".properties".
     */
    private static final String PROPERTIES_FILE_PATH = "src/main/java/agluzhin/config/.properties";

    static {
        try {
            FileReader fr = new FileReader(PROPERTIES_FILE_PATH);
            PROPERTIES.load(fr);
            fr.close();
        } catch (IOException ex) {
            System.err.printf("Ошибка: %s.", ex.getMessage());
        }
    }

    /**
     * Метод предназначен для получения секретного API ключа из файла ".properties".
     * @return значение ключа API Яндекс Погоды.
     */
    public static String getApiSecretKey() {
        return PROPERTIES.getProperty("api.secret.key");
    }

    /**
     * Метод предназначен для получения необходимого при выполнении ДЗ URL-адреса.
     * @return значение базового URL-адреса.
     */
    public static String getBaseUrl() {
        return PROPERTIES.getProperty("base.url");
    }
}
