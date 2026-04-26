import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        int k = n;
        System.out.println(isPalindrome(k, n, rev));
    }
    private static boolean isPalindrome(int k, int n, int rev) {
        if (k == rev){
            return true;
        }
        if (n == 0){
            return false;
        }
        int digit = n%10;
        return isPalindrome(k, n/10, rev*10+digit);
    }
}
