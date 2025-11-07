package agluzhin.readers;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;

import agluzhin.interfaces.readers.Reader;

public class JsonReader implements Reader<JsonObject> {
    @Override
    public JsonObject readFromFile(String filePath) {
        try (FileReader fr = new FileReader(filePath)) {
            return JsonParser.parseReader(fr).getAsJsonObject();
        }catch (FileNotFoundException ex) {
            System.err.printf("\nОшибка: файл по пути \"%s\" не найден.\n", filePath);
        } catch (JsonSyntaxException ex) {
            System.err.printf("\nОшибка: проблемный синтаксис JSON-файла \"%s\".\n", filePath);
        } catch (IllegalStateException ex) {
            System.err.printf("\nОшибка: некорректная структура JSON-файла \"%s\".\n", filePath);
        } catch (IOException ex) {
            System.err.printf("\nОшибка: проблемы с вводом-выводом, связанные с файлом \"%s.\"\n", filePath);
        }
        return null;
    }
}
