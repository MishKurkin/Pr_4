public class ThrowsDemo {
    public void getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException( "null key in getDetails" );
            }
            // do something with the key
        } catch ( NullPointerException e ) {
            System.out.println("Поймано внутри getDetails: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        new ThrowsDemo().getDetails(null);
        System.out.println("Программа продолжает работу");
    }
}
