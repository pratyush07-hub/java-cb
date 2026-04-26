import java.util.Scanner;

public class Count_Palindromic_Substrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int ans = SubString(s);
        System.out.println(ans);
    }
    public static int SubString(String s){
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i+1; j <= s.length(); j++) {
                String k = s.substring(i,j);
                if (isPalindrome(k)){
                    count++;
                }
            }
        }
        return count;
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
