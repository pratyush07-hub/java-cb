import java.util.Scanner;

public class Count_Remove_and_Replace_hi_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        hi(s, 0, "", "", 0);
    }
    private static void hi(String s, int i, String rens, String news, int count) {
        if (i >= s.length()){
            System.out.println(count);
            System.out.print(rens + " ");
            System.out.println();
            System.out.print(news + " ");
            return;
        }
        if (i+2 < s.length() && s.substring(i,i+3).equals("hit")){
            hi(s, i+1, rens+ s.charAt(i), news+ s.charAt(i), count);
        }
        else if (i+1 < s.length() && s.substring(i,i+2).equals("hi")){
            hi(s, i+2, rens, news + "bye", count+1);
        }
        else{
            hi(s, i+1, rens + s.charAt(i), news + s.charAt(i), count);
        }
    }
}
