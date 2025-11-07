package agluzhin.interfaces.services;

import java.util.Scanner;

public interface InputService {
    int getIntNumber(Scanner sc, String prompt);
    float getFloatNumber(Scanner sc, String prompt);

    float getFloatNumber(Scanner sc, String prompt, String parameter);
    int getIntNumber(Scanner sc, String prompt, String parameter);
}
