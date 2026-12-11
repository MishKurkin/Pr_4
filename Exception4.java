import java.util.Scanner;

/** Задание 4. Блок finally выполняется всегда. */
public class Exception4 {

    public void exceptionDemo(Scanner sc) {
        try {
            System.out.print("Enter an integer ");
            int i = Integer.parseInt(sc.next());
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Incorrect format");
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        } catch (Exception e) {
            System.out.println("Other exception: " + e.getClass().getName());
        } finally {
            System.out.println("finally: блок выполнен");
        }
    }

    /** finally срабатывает даже при return внутри try. */
    static int withReturn() {
        try {
            return 1;
        } finally {
            System.out.println("finally после return в try");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Exception4 d = new Exception4();
        for (int k = 0; k < 4; k++) d.exceptionDemo(sc);   // Qwerty, 0, 1.2, 1
        System.out.println("withReturn() = " + withReturn());
    }
}
