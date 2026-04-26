import java.util.Scanner;

public class ReverseDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        System.out.println(Product(n, rev));
    }
    private static int Product(int n, int rev) {
        if (n == 0){
            return rev;
        }
        int digit = n%10;
        return Product(n/10, rev*10+digit);
    }
}
