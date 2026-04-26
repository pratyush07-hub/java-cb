import java.util.Scanner;

public class String_Contains_Only_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        OnlyDigits(s, 0);
    }
    private static void OnlyDigits(String s, int i) {
        if (i == s.length()){
            System.out.println("True");
            return;
        }
        int digit = s.charAt(i) - '0';
        if (digit < 0 || digit > 9){
            System.out.println("False");
            return;
        }
        OnlyDigits(s, i+1);
    }
}
