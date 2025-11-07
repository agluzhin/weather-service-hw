package agluzhin;

import java.util.Scanner;

import agluzhin.services.YandexWeatherService;
import agluzhin.services.ConsoleInputService;
import agluzhin.writers.JsonWriter;
import agluzhin.readers.JsonReader;

public class Main {
    public static void main(String[] args) {
        final Scanner sc = new Scanner(System.in);
        final YandexWeatherService YWS = new YandexWeatherService();
        final ConsoleInputService CIS = new ConsoleInputService();

        final JsonWriter JW = new JsonWriter();
        final JsonReader JR = new JsonReader();

        final String responseFilePath = "src/main/java/agluzhin/results/ApiResponse.json";
        final String responseWithLimitFilePath = "src/main/java/agluzhin/results/ApiResponseWithLimit.json";

        float lat;
        float lon;
        int limit;

        String responseBody;
        int temperature;
        float averageTemperature;

        label:
        while(true) {
            System.out.println(
            """
            
            Выберете действие:
            1 - получить погоду по координатам;
            2 - получить погоду по координатам с указанием срока прогноза (кол-во дней);
            3 - выйти из сервиса.
            """);
            try {
                String input = sc.nextLine().trim();

                if(input.isEmpty()) {
                    continue;
                }

                var command = Integer.parseInt(input);
                switch (command) {
                    case 1:
                        lat = CIS.getFloatNumber(sc, "\nВведите значение широты:", "lat");
                        lon = CIS.getFloatNumber(sc, "\nВведите значение долготы:", "lon");

                        responseBody = YWS.getWeatherByCoordinates(lat, lon).body();
                        JW.writeStringToFile(responseFilePath, responseBody);
                        temperature = YWS.getTemperatureFromFile(JR, responseFilePath);

                        printResult(responseBody, temperature);
                        break;
                    case 2:
                        lat = CIS.getFloatNumber(sc, "\nВведите значение широты:", "lat");
                        lon = CIS.getFloatNumber(sc, "\nВведите значение долготы:", "lon");
                        limit = CIS.getIntNumber(sc, "\nВведите срок прогноза (кол-во дней):", "limit");

                        responseBody = YWS.getWeatherByCoordinates(lat, lon, limit).body();
                        JW.writeStringToFile(responseWithLimitFilePath, responseBody);
                        temperature = YWS.getTemperatureFromFile(JR, responseWithLimitFilePath);
                        averageTemperature = YWS.getMeanTemperatureFromFile(JR, responseWithLimitFilePath);

                        printResult(responseBody, temperature, averageTemperature);
                        break;
                    case 3:
                        System.out.println("\nРабота сервиса завершена. До свидания!\n");
                        break label;
                    default:
                        System.err.printf("\nОшибка: неизвестная команда \"%s\".\n", command);
                }
            } catch (NumberFormatException ex) {
                System.err.println("\nОшибка: использован неверный формат команды.");
            }
        }
    }

    private static void printResult(String responseBody, int temperature) {
        String result = String.format(
                "\nОтвет сервиса \"как есть\": %s\nФактическая температура: %d °C.",
                responseBody,
                temperature
        );
        System.out.println(result);
    }

    private static void printResult(String responseBody, int temperature, float averageTemperature) {
        String result = String.format(
                """
                Ответ сервиса "как есть": %s
                Фактическая температура: %d °C.
                Средняя температура: %.0f °C.
                """,
                responseBody,
                temperature,
                averageTemperature
        );
        System.out.println(result);
    }
}