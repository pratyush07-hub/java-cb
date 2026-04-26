import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int mul = 1;
        while (n>0){
            int digit = n%10;
            if (digit == 0){
                digit = 5;
            }
            sum = sum + digit * mul;
            mul = mul * 10;
            n = n/10;
        }
        System.out.println();
    }
}
