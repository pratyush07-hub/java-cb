import java.util.Scanner;

public class Difference_in_Ascii_Codes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Difference(s);
    }
    private static void Difference(String s) {
        int i = 1;
        for (; i < s.length(); i++) {
            System.out.print(s.charAt(i-1));
            int dif = s.charAt(i)-s.charAt(i-1);
            System.out.print(dif);
        }
        System.out.println(s.charAt(i-1));
    }
}
