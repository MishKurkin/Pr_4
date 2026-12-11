import java.util.Scanner;

/** Задание 7 (исправленный вариант): исключение объявлено через throws по всей цепочке вызовов. */
public class ThrowsDemo7 {

    public void getKey() throws Exception {
        Scanner myScanner = new Scanner(System.in);
        String key = myScanner.nextLine();
        printDetails(key);
    }

    public void printDetails(String key) throws Exception {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception e) {
            throw e;                      // повторный выброс - вызывающий метод обязан обработать/объявить
        }
    }

    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {              // сравнение строк: isEmpty()/equals, а не ==
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) throws Exception {
        new ThrowsDemo7().getKey();
    }
}
