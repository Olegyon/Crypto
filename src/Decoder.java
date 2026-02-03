import java.io.IOException;
import java.util.Scanner;

public class Decoder {

    public static void textDecoder(Scanner scanner) {
        System.out.println("Введите путь чтения закодированного файла");
        String src = scanner.next();

        System.out.println("Введите путь записи раскодированного файла");
        String dest = scanner.next();

        System.out.println("Введите ключ");
        int key = scanner.nextInt();

        try {
            CipherService.decodeFile(src, dest, key);
            System.out.println("Текст успешно расшифрован");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}