/** Задание 1. Исключение при делении на ноль и обработка try-catch. */
public class Exception1 {

    /** Шаг 1: без обработки - программа аварийно завершается. */
    public void exceptionDemoRaw() {
        System.out.println(2 / 0);
    }

    /** Шаг 2: деление вещественных чисел - исключения нет, результат Infinity. */
    public void exceptionDemoDouble() {
        System.out.println(2.0 / 0.0);
    }

    /** Шаг 3: перехват ArithmeticException (листинг 18.3). */
    public void exceptionDemo() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }

    public static void main(String[] args) {
        Exception1 d = new Exception1();
        System.out.println("--- шаг 2: 2.0 / 0.0 ---");
        d.exceptionDemoDouble();
        System.out.println("--- шаг 3: try-catch ---");
        d.exceptionDemo();
        System.out.println("--- шаг 1: без обработки (аварийное завершение) ---");
        d.exceptionDemoRaw();   // выбросит ArithmeticException: / by zero
        System.out.println("эта строка не будет выведена");
    }
}
