import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        boolean k = isPalindrome(s);
        System.out.println(k);
    }
    private static boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length()-1;
        while (start <= end){
            if (s.charAt(start) == s.charAt(end)){
                start++;
                end--;
            }
            else {
                return false;
            }
        }
        return true;
    }
}
