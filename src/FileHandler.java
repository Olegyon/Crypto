import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandler {

    public static String readAll(String path) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (FileReader reader = new FileReader(path)) {
            char[] buffer = new char[65536];
            int real;
            while ((real = reader.read(buffer)) != -1) {
                sb.append(buffer, 0, real);
            }
        }
        return sb.toString();
    }

    public static void writeAll(String path, String text) throws IOException {
        try (FileWriter writer = new FileWriter(path)) {
            writer.write(text);
        }
    }
}