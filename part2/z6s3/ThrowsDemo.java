public class ThrowsDemo {
    public void printMessage(String key) {
        try {
            String message = getDetails(key);
            System.out.println( message );
        } catch ( NullPointerException e ) {
            System.out.println("Ошибка в printMessage: " + e.getMessage());
        }
    }
    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException( "null key in getDetails" );
        }
        return "data for " + key;
    }
    public static void main(String[] args) {
        ThrowsDemo d = new ThrowsDemo();
        d.printMessage("abc");
        d.printMessage(null);
        d.printMessage("xyz");   // программа не упала и работает дальше
    }
}
