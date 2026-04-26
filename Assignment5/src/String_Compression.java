import java.util.Scanner;

public class String_Compression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Compression(s);
    }
    private static void Compression(String s) {
        int count  = 1;
        int i = 1;
        for (; i < s.length(); i++) {
            if(s.charAt(i) == s.charAt(i-1)){
                count++;
            }
            else{
                System.out.print(s.charAt(i-1));
                System.out.print(count);
                count = 1;
            }
        }
        System.out.print(s.charAt(i-1));
        System.out.print(count);
    }
}
