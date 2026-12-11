/** Задание 6. Распространение исключения по стеку вызовов. */
public class ThrowsDemo6 {

    public void printMessage(String key) {
        String message = getDetails(key);
        System.out.println(message);
    }

    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo6 d = new ThrowsDemo6();
        System.out.println("--- шаг 1: ключ \"abc\" ---");
        d.printMessage("abc");
        System.out.println("--- шаг 1: ключ null (в исключении ловим, чтобы показать стек) ---");
        try {
            d.printMessage(null);
        } catch (NullPointerException e) {
            e.printStackTrace(System.out);
        }
        System.out.println("--- шаг 3: try-catch вокруг printMessage ---");
        try {
            d.printMessage(null);
        } catch (NullPointerException e) {
            System.out.println("Обработано в main: " + e.getMessage());
        }
        System.out.println("Программа не прервалась");
    }
}
