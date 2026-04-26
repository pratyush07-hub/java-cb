import java.util.Scanner;

public class Count_Words {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int count = 1;
        System.out.println(Count(s, count, 0));;
    }
    private static int Count(String s, int count, int i) {
        if (i == s.length()){
            return count;
        }
        if (s.charAt(i) == ' '){
            count++;
        }
        return Count(s, count, i+1);
    }
}
