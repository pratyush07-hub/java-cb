import java.util.Scanner;

public class Prime_Number_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Check(n, 2);
    }
    private static void Check(int n, int i) {
        int value = (int) Math.sqrt(n);
        if (n <= 1){
            System.out.println("False");
            return;
        }
        if (i == value+1){
            System.out.println("True");
            return;
        }
        if (n % i == 0){
            System.out.println("False");
            return;
        }
        Check(n, i+1);
    }
}
