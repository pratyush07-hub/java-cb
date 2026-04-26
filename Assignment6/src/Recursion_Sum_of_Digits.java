import java.util.Scanner;

public class Recursion_Sum_of_Digits {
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
        int digit = n%10;
        sum = sum + digit;
        n = n/10;
        return Sum(n, sum);
    }
}
