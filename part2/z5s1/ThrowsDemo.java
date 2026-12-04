public class ThrowsDemo {
    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException( "null key in getDetails" );
        }
        // do something with the key
    }
    public static void main(String[] args) {
        new ThrowsDemo().getDetails(null);
    }
}
