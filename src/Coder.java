import java.io.IOException;
import java.util.Scanner;

public class Coder {

    public static void textCoder(Scanner scanner) {
        System.out.println("Введите путь чтения незакодированного файла");
        String src = scanner.next();

        System.out.println("Введите путь записи закодированного файла");
        String dest = scanner.next();

        System.out.println("Введите ключ");
        int key = scanner.nextInt();

        try {
            CipherService.encodeFile(src, dest, key);
            System.out.println("Текст зашифрован");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}