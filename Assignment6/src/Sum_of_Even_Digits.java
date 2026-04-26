import java.util.Scanner;

public class Sum_of_Even_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        System.out.println(Sum(n, sum));
    }
    private static int Sum(int n, int sum) {
        if (n == 0){
            return sum;
        }
        int digit = n % 10;
        if (digit % 2 == 0){
            sum = sum + digit;
        }
        return Sum(n/10, sum);
    }
}
