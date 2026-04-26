import java.util.Scanner;

public class Remove_Characterx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String ns = "";
        System.out.println(Remove_x(s, 0, ns));
    }
    private static String Remove_x(String s, int i, String ns) {
        if (i == s.length()){
            return ns;
        }
        if (s.charAt(i) != 'x'){
            ns = ns + s.charAt(i);
        }
        return Remove_x(s, i+1, ns);
    }
}
