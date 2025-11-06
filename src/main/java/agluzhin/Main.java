package agluzhin;

import java.util.Scanner;
import agluzhin.services.YandexWeatherService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        YandexWeatherService yandexWS = new YandexWeatherService();

        label:
        while(true) {
            try {
                System.out.println("Выберете действие:\n1 - получить погоду по координатам;\n2 - выйти из сервиса.\n");
                var userChoice = Integer.parseInt(sc.next());
                switch (userChoice) {
                    case 1:
                        //TODO: реализовать логику обработки пользовательского ввода и отправки запроса к API.
                        break;
                    case 2:
                        break label;
                    default:
                        System.out.printf("Ошибка: неизвестная команда \"%s\".\n", userChoice);
                }
            } catch (NumberFormatException ex) {
                System.out.println("\nОшибка: использован неверный формат команды.\n");
            }
        }
    }
}