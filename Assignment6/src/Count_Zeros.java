import java.util.Scanner;

public class Count_Zeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();
        long count = 0;
        System.out.println(CountZeros(N, count));
    }
    private static long CountZeros(long n, long count) {
        if (n == 0) {
            return count;
        }
        long digit = n % 10;
        if (digit == 0){
            count++;
        }
        return CountZeros(n/10, count);
    }
}
