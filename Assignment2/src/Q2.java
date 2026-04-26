import javax.swing.plaf.IconUIResource;
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();
        int count = 0;
        long Digit = sc.nextLong();
        while (N > 0){
            long lastDigit = N % 10;
            if (lastDigit == Digit){
                count++;
            }
            N = N/10;
        }
        System.out.println(count);
    }
}
