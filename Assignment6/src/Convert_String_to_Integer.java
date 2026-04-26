import java.util.Scanner;

public class Convert_String_to_Integer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Convert(s, 0, 0, 0);
    }
    private static void Convert(String s, int i, int digit, int sum) {
        if (i == s.length()){
            System.out.println(sum);
            return;
        }
        digit = s.charAt(i) - '0';
        Convert(s, i+1, digit, sum*10 + digit);
    }
}
