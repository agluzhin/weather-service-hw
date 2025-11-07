package agluzhin.interfaces.readers;

public interface Reader<T> {
    T readFromFile(String filePath);
}
