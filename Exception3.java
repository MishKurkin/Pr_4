import java.util.NoSuchElementException;
import java.util.Scanner;

/** Задание 3. Несколько блоков catch: от частных исключений к общему. */
public class Exception3 {

    public void exceptionDemo(Scanner sc) {
        try {
            System.out.print("Enter an integer ");
            String intString = sc.next();
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {            // нечисловой ввод: Qwerty, 1.2
            System.out.println("Incorrect format: " + e.getMessage());
        } catch (ArithmeticException e) {              // деление на ноль
            System.out.println("Attempted division by zero");
        } catch (Exception e) {                        // всё остальное (общий класс - ПОСЛЕДНИМ)
            System.out.println("Other exception: " + e.getClass().getName());
        }
        /*
         * Если поставить catch (Exception e) ПЕРВЫМ, код не скомпилируется:
         * "exception NumberFormatException has already been caught" -
         * подкласс уже перехвачен родителем, блок недостижим.
         */
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Exception3 d = new Exception3();
        for (int k = 0; k < 6; k++) {     // 5 значений + один вызов при пустом вводе
            d.exceptionDemo(sc);
        }
    }
}
