import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CipherService {

    public static void encodeFile(String src, String dest, int key) throws IOException {
        processFile(src, dest, key, true);
    }

    public static void decodeFile(String src, String dest, int key) throws IOException {
        processFile(src, dest, key, false);
    }

    public static String encodeText(String text, int key) {
        return processText(text, key, true);
    }

    public static String decodeText(String text, int key) {
        return processText(text, key, false);
    }

    private static void processFile(String src, String dest, int key, boolean encode) throws IOException {
        int k = TextUtils.normalizeKey(key);
        int shift = encode ? k : -k;

        try (FileReader reader = new FileReader(src);
             FileWriter writer = new FileWriter(dest)) {

            char[] buffer = new char[65536];
            int real;

            while ((real = reader.read(buffer)) != -1) {
                for (int i = 0; i < real; i++) {
                    buffer[i] = TextUtils.shiftChar(buffer[i], shift);
                }
                writer.write(buffer, 0, real);
            }
        }
    }

    private static String processText(String text, int key, boolean encode) {
        int k = TextUtils.normalizeKey(key);
        int shift = encode ? k : -k;

        char[] arr = text.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = TextUtils.shiftChar(arr[i], shift);
        }
        return new String(arr);
    }
}