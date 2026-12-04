import java.util.Scanner;

/** Способ 1: try-catch в нескольких методах, но окончательно обрабатывает один — getKey(). */
public class ThrowsDemo {
    public void getKey() {
        Scanner myScanner = new Scanner( System.in );
        String key = myScanner.nextLine();
        try {
            printDetails( key );
        } catch ( Exception e ) {                       // окончательная обработка
            System.out.println("Обработано в getKey: " + e.getMessage());
        }
    }
    public void printDetails(String key) throws Exception {
        try {
            String message = getDetails(key);
            System.out.println( message );
        } catch ( Exception e ) {
            System.out.println("printDetails: перехватил и пробрасываю дальше");
            throw e;                                    // повторный выброс
        }
    }
    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {                            // вместо key == ""
            throw new Exception( "Key set to empty string" );
        }
        return "data for " + key;
    }
    public static void main(String[] args) {
        new ThrowsDemo().getKey();
    }
}
