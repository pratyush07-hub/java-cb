import java.util.Scanner;

public class OddEvenRecursiom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        OddEven(N);
    }
    private static void OddEven(int n) {
        if (n == 0){
            return;
        }
        if (n % 2 != 0){
            System.out.println(n);
        }
        OddEven(n-1);
        if (n % 2 == 0){
            System.out.println(n);
        }
    }
}