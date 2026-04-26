import java.util.Scanner;

public class Split_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println("\n" + Split(s,"", 0));
    }
    private static int Split(String s, String ans, int count) {
        if (s.length() == 0){
            System.out.print(ans + " ");
            return 1;
        }
        char ch = s.charAt(0);
        int num = (int)ch;
        int x = Split(s.substring(1), ans, count);
        int y = Split(s.substring(1), ans+ch, count);
        int z = Split(s.substring(1), ans+num, count);
        return x+y+z;
    }
}
