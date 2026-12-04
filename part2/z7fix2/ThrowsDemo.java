import java.util.Scanner;

/** Способ 2: try-catch только в одном методе (getKey), остальные объявляют throws. */
public class ThrowsDemo {
    public void getKey() {
        Scanner myScanner = new Scanner( System.in );
        String key = myScanner.nextLine();
        try {
            printDetails( key );
        } catch ( Exception e ) {
            System.out.println("Обработано в getKey: " + e.getMessage());
        }
    }
    public void printDetails(String key) throws Exception {
        String message = getDetails(key);               // без try-catch, исключение "пролетает"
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
