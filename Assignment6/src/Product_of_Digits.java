import java.util.Scanner;

public class Product_of_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int mul = 1;
        if (n == 0){
            System.out.println(0);
        } else {
            System.out.println(Product(n, mul));
        }
    }
    private static int Product(int n, int mul) {
        if (n == 0){
            return mul;
        }
        int digit = n%10;
        return Product(n/10, mul*digit);
    }
}
