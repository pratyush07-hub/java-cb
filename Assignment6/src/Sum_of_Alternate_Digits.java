import java.util.Scanner;

public class Sum_of_Alternate_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        String s = String.valueOf(N);
        SumofAlternateDigits(s, 0, 0);
    }
    private static void SumofAlternateDigits(String s, int sum, int i) {
        if (i == s.length()){
            System.out.println(sum);
            return;
        }
        int digit = s.charAt(i) - '0';
        if (i % 2 == 0){
            sum = sum + digit;
        }
        SumofAlternateDigits(s, sum, i+1);
    }
}
