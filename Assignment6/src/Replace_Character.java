import java.util.Scanner;

public class Replace_Character {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char target = sc.next().charAt(0);
        char ch = sc.next().charAt(0);
        int i = 0;
        String ns = "";
        System.out.println(ReplaceCharacter(s, target, ch, i, ns));
    }
    private static String ReplaceCharacter(String s, char target, char ch, int i, String ns) {
        if (i == s.length()){
            return ns;
        }
        if (s.charAt(i) == target){
            ns = ns + ch;
        } else{
            ns = ns + s.charAt(i);
        }
        return ReplaceCharacter(s, target, ch, i+1, ns);
    }
}

