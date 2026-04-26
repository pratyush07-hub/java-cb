import java.util.Scanner;

public class Odd_Even_Character {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Odd_Even(s);
    }
    private static void Odd_Even(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0){
                char ch = s.charAt(i);
                System.out.print(++ch);
            }else{
                char ch = s.charAt(i);
                System.out.print(--ch);
            }
        }
    }
}
