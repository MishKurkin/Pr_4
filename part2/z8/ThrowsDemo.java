import java.util.Scanner;

/** Задание 8: getKey() без throws, сам обрабатывает исключение и даёт повторную попытку. */
public class ThrowsDemo {
    public void getKey() {
        Scanner myScanner = new Scanner( System.in );
        while (true) {                                  // цикл повторного ввода
            System.out.print("Введите ключ: ");
            if (!myScanner.hasNextLine()) {             // ввод закончился — выходим
                System.out.println("\nВвод завершён");
                return;
            }
            String key = myScanner.nextLine();
            try {
                printDetails( key );
                return;                                 // успех — выходим из цикла
            } catch ( Exception e ) {
                System.out.println("Ошибка: " + e.getMessage() + ". Попробуйте ещё раз.");
            }
        }
    }
    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println( message );
    }
    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception( "Key set to empty string" );
        }
        return "data for " + key;
    }
    public static void main(String[] args) {
        new ThrowsDemo().getKey();
    }
}
