import java.util.Scanner;

public class Smallest_Digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();
        long smallest = Integer.MAX_VALUE;
        if (N == 0){
            System.out.println(0);
        }
        else{
            System.out.println(SmallestDigit(N, smallest));
        }
    }
    private static long SmallestDigit(long n, long smallest) {
        if (n == 0){
            return smallest;
        }
        long digit = n % 10;
        if (digit < smallest){
            smallest = digit;
        }
        return SmallestDigit(n/10, smallest);
    }
}
