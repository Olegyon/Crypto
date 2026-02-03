import java.io.IOException;
import java.util.Scanner;

public class BruteForce {

    public static void run(Scanner scanner) {
        System.out.println("Введите путь чтения закодированного файла");
        String src = scanner.next();

        System.out.println("Введите путь записи раскодированного файла");
        String dest = scanner.next();

        try {
            String encrypted = FileHandler.readAll(src);

            int bestKey = 0;
            int bestScore = Integer.MIN_VALUE;
            String bestText = "";

            for (int key = 0; key < Constants.ALPHABET.length; key++) {
                String attempt = CipherService.decodeText(encrypted, key);
                int score = scoreText(attempt);

                if (score > bestScore) {
                    bestScore = score;
                    bestKey = key;
                    bestText = attempt;
                }
            }

            FileHandler.writeAll(dest, bestText);
            System.out.println("BruteForce завершен. Найден ключ: " + bestKey);

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static int scoreText(String text) {
        int score = 0;

        score += count(text, " и ") * 5;
        score += count(text, " в ") * 5;
        score += count(text, " не ") * 5;

        score += count(text, ". ") * 2;
        score += count(text, ", ") * 2;

        // пробелы (очень по-студенчески)
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') score += 1;
        }

        return score;
    }

    private static int count(String text, String sub) {
        int count = 0;
        int idx = 0;
        while ((idx = text.indexOf(sub, idx)) != -1) {
            count++;
            idx += sub.length();
        }
        return count;
    }
}