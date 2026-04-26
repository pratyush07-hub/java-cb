import java.util.Scanner;

public class Digital_root {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int sum  = 0;
        DigitalRoot(N, sum);
    }
    private static void DigitalRoot(int n, int sum) {
        if (n == 0){
            if (Math.abs(sum) < 10){
                System.out.println(sum);
                return;
            }
            DigitalRoot(sum, 0);
            return;
        }
        int digit = n % 10;
        DigitalRoot(n/10, sum + digit);
    }
}
