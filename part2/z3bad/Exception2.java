import java.util.Scanner;

public class Exception2 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner( System.in );
        System.out.print( "Enter an integer " );
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println( 2 / i );
        } catch ( Exception e ) {              // общий catch поставлен ПЕРВЫМ
            System.out.println("Общее исключение: " + e);
        } catch ( NumberFormatException e ) {
            System.out.println("Ошибка: не целое число");
        } catch ( ArithmeticException e ) {
            System.out.println("Ошибка: деление на ноль");
        }
    }
    public static void main(String[] args) {
        new Exception2().exceptionDemo();
    }
}
