import java.util.Scanner;

public class Remove_Zeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int sum = 0;
        N = RemoveZeros(N, sum);
        int rev = 0;
        System.out.println(ReverseNumber(N,rev));
    }

    private static int ReverseNumber(int n, int rev) {
        if (n == 0){
            return rev;
        }
        int digit = n%10;
        rev = 10*rev + digit;
        return ReverseNumber(n/10, rev);
    }

    public static int RemoveZeros(int n, int sum){
        if (n == 0){
            return sum;
        }
        int digit = n%10;
        if (digit != 0){
            sum = 10*sum + digit;
        }
        return RemoveZeros(n/10, sum);
    }
}
