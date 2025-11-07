package agluzhin.services;

import java.util.Scanner;
import agluzhin.interfaces.services.InputService;

public class ConsoleInputService implements InputService {
    @Override
    public float getFloatNumber(Scanner sc, String prompt) {
        while(true) {
            System.out.println(prompt);
            try {
                return Float.parseFloat(sc.nextLine());
            } catch (NumberFormatException ex) {
                System.err.println("\nОшибка: выбран неверный формат. Используйте число с десятичной дробью.");
            }
        }
    }

    @Override
    public int getIntNumber(Scanner sc, String prompt) {
        while(true) {
            System.out.println(prompt);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException ex) {
                System.err.println("\nОшибка: выбран неверный формат. Используйте число с десятичной дробью.");
            }
        }
    }

    @Override
    public float getFloatNumber(Scanner sc, String prompt, String parameter) {
        float number = 0.0f;
        while (number == 0.0f) {
            System.out.println(prompt);
            try {
                var input = Float.parseFloat(sc.nextLine());
                switch (parameter) {
                    case "lat":
                        if (input > 90 | input < -90) {
                            throw new IllegalArgumentException("значение широты не может выходить за пределы диапазона (-90; 90)");
                        } else {
                            number = input;
                            break;
                        }
                    case "lon":
                        if (input > 180 | input < -180) {
                            throw new IllegalArgumentException("значение долготы не может выходить за пределы диапазона (-180; 180)");
                        } else {
                            number = input;
                            break;
                        }
                    default:
                        System.err.printf("Ошибка: параметр \"%s\" не поддерживается.", parameter);
                }
            } catch (NumberFormatException ex) {
                System.err.println("\nОшибка: выбран неверный формат. Используйте число с десятичной дробью.");
            } catch (IllegalArgumentException ex) {
                System.err.printf("\nОшибка: %s.\n", ex.getMessage());
            }
        }
        return number;
    }

    @Override
    public int getIntNumber(Scanner sc, String prompt, String parameter) {
        int number = 0;
        while (number == 0) {
            System.out.println(prompt);
            try {
                var input = Integer.parseInt(sc.nextLine());
                switch (parameter) {
                    case "limit":
                        if (input < 1 | input > 11) {
                            throw new IllegalArgumentException("значение срока прогноза не может выходить за пределы диапазона (1; 11)");
                        } else {
                            number = input;
                            break;
                        }
                    default:
                        System.err.printf("Ошибка: параметр \"%s\" не поддерживается.", parameter);
                }
            } catch (NumberFormatException ex) {
                System.err.println("\nОшибка: выбран неверный формат. Используйте число с десятичной дробью.");
            } catch (IllegalArgumentException ex) {
                System.err.printf("\nОшибка: %s.\n", ex.getMessage());
            }
        }
        return number;
    }
}
