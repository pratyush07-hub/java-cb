import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long divisor = sc.nextInt();
        long dividend = sc.nextInt();
        if(divisor == 0){
            System.out.println(dividend);
            return;
        }
        if(dividend == 0){
            System.out.println(divisor);
            return;
        }
        while(dividend%divisor != 0){
            long rem = dividend%divisor;
            divisor = dividend;
            dividend = rem;
        }
        System.out.println(divisor);
    }
}
