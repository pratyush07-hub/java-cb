import java.util.Scanner;

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N1 = sc.nextInt();
        int N2 = sc.nextInt();
        for (int i = N1; i <= N2; i++) {
            if ()
        }
        System.out.println(is_Armstrong(n));
    }
    public static int count_of_digit(int n){
        int c = 0;
        while (n > 0){
            c++;
            n = n/10;
        }
        return c;
    }
    public static boolean is_Armstrong(int n){
        int cod = count_of_digit(n);
        int k = n;
        int sum = 0;
        while(n > 0){
            int digit = n % 10;
            sum = (int)(sum + Math.pow(digit, cod));
            n = n / 10;
        }
        if(sum == k){
            return true;
        }
        return false;
    }
}
