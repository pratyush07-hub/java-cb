import java.util.Scanner;

public class Length_of_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int count = 0;
        System.out.println(Length(s, count));
    }
    private static int Length(String s, int count) {
        if (s.equals("")){
            return count;
        }
        count++;
        return Length(s.substring(1), count);
    }
}
