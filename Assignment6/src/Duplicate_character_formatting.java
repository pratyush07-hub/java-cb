import java.util.Scanner;

public class Duplicate_character_formatting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String ns = "";
        System.out.println(Duplicate(s, 0, ns));
    }
    private static String Duplicate(String s, int i, String ns) {
        if (i == s.length()){
            return ns;
        }
        if (i < s.length()-1 && s.charAt(i) == s.charAt(i+1)){
            ns = ns + s.charAt(i) + "*";
        } else{
            ns = ns + s.charAt(i);
        }
        return Duplicate(s,i+1,ns);
    }
}
