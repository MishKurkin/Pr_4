public class ThrowsDemo {
    public void printMessage(String key) {
        String message = getDetails(key);
        System.out.println( message );
    }
    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException( "null key in getDetails" );
        }
        return "data for " + key;
    }
    public static void main(String[] args) {
        ThrowsDemo d = new ThrowsDemo();
        d.printMessage("abc");   // правильное значение ключа
        d.printMessage(null);    // null вместо ключа
    }
}
