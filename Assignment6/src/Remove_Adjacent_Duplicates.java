import java.util.Scanner;

public class Remove_Adjacent_Duplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        RemoveDuplicates(s, 0);
    }
    private static void RemoveDuplicates(String s, int i) {
        if (i == s.length()-1){
            System.out.print(s.charAt(i));
            return;
        }
        if (s.charAt(i) != s.charAt(i + 1)) {
            System.out.print(s.charAt(i));
        }
        RemoveDuplicates(s, i+1);
    }
}
