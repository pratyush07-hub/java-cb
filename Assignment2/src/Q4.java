import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();
        long sum = 0;
        long i = 0;
        while (N>0){
            long digit = N % 10;
            if (digit == 1){
                sum = (long)(sum + Math.pow(2,i));
            }
            i++;
            N = N/10;
        }
        System.out.println(sum);
    }
}
