package agluzhin.writers;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

import agluzhin.interfaces.writers.Writer;

public class JsonWriter implements Writer {
    @Override
    public void writeStringToFile(String filePath, String data) {
        try (FileWriter fw = new FileWriter(filePath)) {
            fw.write(data);
        } catch (FileNotFoundException ex) {
            System.err.printf("\nОшибка: файл по пути \"%s\" не найден.\n", filePath);
        } catch (IOException ex) {
            System.err.printf("\nОшибка: проблемы с вводом-выводом, связанные с файлом \"%s.\"\n", filePath);
        }
    }
}
