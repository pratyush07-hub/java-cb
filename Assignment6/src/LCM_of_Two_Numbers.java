import java.util.Scanner;

public class LCM_of_Two_Numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int rem = 0;
        int gcd = GCD(rem, a, b);
        int lcm = (a*b)/gcd;
        System.out.println(lcm);

    }
    private static int GCD(int rem, int dividend, int divisor) {
        if (divisor % dividend != 0){
            rem = divisor % dividend;
        }
        if (divisor % dividend == 0){
            return dividend;
        }
        return GCD(rem, rem, dividend);
    }
}