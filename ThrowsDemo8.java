import java.util.Scanner;

/**
 * Задание 8. getKey() без throws, с try-catch и повторной попыткой ввода.
 */
public class ThrowsDemo8 {

    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        boolean done = false;
        while (!done) {                                   // цикл: даём пользователю ещё один шанс
            System.out.print("Введите ключ: ");
            String key = myScanner.nextLine();
            try {
                printDetails(key);
                done = true;                              // успех - выходим из цикла
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Попробуйте ещё раз.");
            }
        }
    }

    public void printDetails(String key) throws Exception {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception e) {
            throw e;
        }
    }

    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        new ThrowsDemo8().getKey();
    }
}
