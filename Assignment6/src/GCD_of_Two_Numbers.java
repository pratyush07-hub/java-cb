import java.util.Scanner;

public class GCD_of_Two_Numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int rem = 0;
        GCD(rem, a, b);
    }
    private static void GCD(int rem, int dividend, int divisor) {
        if (divisor % dividend != 0){
            rem = divisor % dividend;
        }
        if (divisor % dividend == 0){
            System.out.println(dividend);
            return;
        }
        GCD(rem, rem, dividend);
    }
}
