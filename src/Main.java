import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    public void run() {
        while (true) {
            System.out.println("Для выбора действия введите цифру:");
            System.out.println("1. Кодирование");
            System.out.println("2. Декодирование");
            System.out.println("3. Bruteforce");
            System.out.println("4. Statistical Analyzer");
            System.out.println("0. Выход");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    Coder.textCoder(scanner);
                    break;
                case 2:
                    Decoder.textDecoder(scanner);
                    break;
                case 3:
                    BruteForce.run(scanner);
                    break;
                case 4:
                    System.out.println("В разработке!");
                    break;
                case 0:
                    System.out.println("Работа программы завершена");
                    return;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }
}