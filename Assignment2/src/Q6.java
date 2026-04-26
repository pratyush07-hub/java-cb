import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int a = 0;
        int b = 1;
        if (N == 1){
            System.out.println(a);
            return;
        }
        if (N == 2){
            System.out.println(b);
            return;
        }
        int fib =  0;
        for (int i = 2; i <= N; i++) {
            fib = a + b;
            a = b;
            b = fib;
        }
        System.out.println(fib);
    }
}
