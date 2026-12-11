import java.util.Scanner;

/** Задание 2. Какие исключения возникают при вводе Qwerty, 0, 1.2, 1 (без обработки). */
public class Exception2 {

    public void exceptionDemo(String intString) {
        int i = Integer.parseInt(intString);
        System.out.println(2 / i);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Exception2 d = new Exception2();
        while (sc.hasNext()) {
            String s = sc.next();
            System.out.print("Ввод \"" + s + "\" -> ");
            try {
                d.exceptionDemo(s);
            } catch (Exception e) {            // здесь только фиксируем, КАКОЕ исключение вылетело
                System.out.println(e.getClass().getName() + ": " + e.getMessage());
            }
        }
    }
}
