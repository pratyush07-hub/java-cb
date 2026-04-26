import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(pow(a, b));
    }
    private static int pow(int a, int n) {
        if (n == 0) {
            return 1;
        }
        int p = pow(a, n-1);
        return p * a;
    }
}
