import java.util.Scanner;

public class Obedient_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(isObedientString(s, 0));
    }
    private static boolean isObedientString(String s, int i) {
        if (i == s.length()){
            return true;
        }
        if (s.charAt(i) != 'a'){
            return false;
        }
        if (i+1 < s.length() && s.charAt(i+1) == 'a'){
            return isObedientString(s, i+1);
        }
        if (i+2 < s.length() && s.charAt(i+1) == 'b' && s.charAt(i+2) == 'b'){
            return isObedientString(s, i+3);
        }
        if (i+1 == s.length()){
            return true;
        }
        return false;
    }
}
