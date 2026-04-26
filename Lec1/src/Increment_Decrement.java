public class Increment_Decrement {
    public static void main(String[] args) {
        int a = 7;
        int x = a++ - --a + --a + a-- - ++a;
        System.out.println(x);

    }
}
