import java.util.Locale;
import java.util.Scanner;

public class Strings_Toggle_Case {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringsToggle(s);
    }
    private static void StringsToggle(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (Character.isUpperCase(s.charAt(i))){
                System.out.print(Character.toLowerCase(s.charAt(i)));;
            }
            if (Character.isLowerCase(s.charAt(i))){
                System.out.print(Character.toUpperCase(s.charAt(i)));;
            }
        }
    }
}
