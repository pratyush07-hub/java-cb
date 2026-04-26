import java.util.Scanner;

public class Remove_Duplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Remove(s);
    }
    private static void Remove(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (i == s.length()-1){
                System.out.println(s.charAt(i));
                return;
            }
            if (s.charAt(i) == s.charAt(i+1)){
                continue;
            }
            else {
                System.out.print(s.charAt(i));
            }
        }
    }
}
