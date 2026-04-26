import java.util.Scanner;

public class Recursion_Twins {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Twins(str, 0, 0);
    }
    private static void Twins(String str, int i, int count) {
        if (i >= str.length()){
            System.out.println(count);
            return;
        }
        if (i+2 < str.length() && str.substring(i,i+1).equals(str.substring(i+2,i+3)) && !str.substring(i,i+1).equals(str.substring(i+1,i+2))){
            count++;
        }
        Twins(str, i+1, count);
    }
}
