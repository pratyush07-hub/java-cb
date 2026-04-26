public class Wrapper_Class_Demo {
    public static void main(String[] args) {
        int a = 9;
        Integer a1 = 10;
        System.out.println(a);
        System.out.println(a1);
        long l = 5;
        Long ll = 567L;  // ye class hai isiliye isme L lagana parega
        System.out.println(ll);
        a1 = a; // Autoboxing
        l = ll;  // Unboxing
        System.out.println(l);

        // -128 to 127  --> IntegerCache
        Integer c1 = 19;
        Integer c2 = 19;
        Integer c3 = 191;
        Integer c4 = 191;
        System.out.println(c1 == c2);
        System.out.println(c3 == c4);

    }
}
