public class String_Demo {
    public static void main(String[] args) {
        String s1 = "Hello";  // pool ke andar
        String s2 = "Hello";  // pool ke andar
        String s3 = new String("Hello"); // pool ke bahar
        String s4 = new String("Hello"); // pool ke bahar
        s1 = s1 + "bye"; // pool ke bahar
        String s5 = "Hey" + "Okay"; // pool ke andar
        String s6 = "Hey" + "Okay"; // pool ke andar
        System.out.println(s2.equals(s3));
        System.out.println("Bye" + 10 + 20 + "Hello");
        System.out.println("Bye" + (10 + 20) + "Hello");
        System.out.println(10 + 20 + "Hello");
    }
}
