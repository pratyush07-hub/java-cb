import java.util.Scanner;

public class Replace_all_0s_with_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int val = Replace0with5(N, 0);
        Reverse(val, 0);
    }
    private static int Replace0with5(int n, int val) {
        if (n == 0){
            return val;
        }
        int digit = n % 10;
        if (digit == 0){
            digit = 5;
        }
        val = val*10 + digit;
        return Replace0with5(n/10, val);
    }
    public static void Reverse(int val, int sum){
        if (val == 0){
            System.out.println(sum);
            return;
        }
        int digit = val % 10;
        sum = sum*10 + digit;
        Reverse(val/10, sum);
    }
}
