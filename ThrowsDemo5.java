/** Задание 5. Собственная генерация исключения: throw new NullPointerException("..."). */
public class ThrowsDemo5 {

    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        // do something with the key
    }

    public static void main(String[] args) {
        ThrowsDemo5 d = new ThrowsDemo5();
        // Шаг 1: вызов с null без обработки - см. отдельный запуск ниже (stack trace)
        // Шаг 2: перехват и разбор внутри метода, откуда он вызван
        try {
            d.getDetails(null);
        } catch (NullPointerException e) {
            System.out.println("Caught: " + e.getMessage());
            e.printStackTrace(System.out);
        }
        d.getDetails("key");
        System.out.println("getDetails(\"key\") отработал без ошибок");
        d.getDetails(null);   // без обработки: программа аварийно завершается
    }
}
