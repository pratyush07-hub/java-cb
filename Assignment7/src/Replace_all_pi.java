import java.util.Scanner;

public class Replace_all_pi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < N; i++) {
            String s = sc.nextLine();
            Replace(s, 0, "");
        }
    }
    private static void Replace(String s, int i, String news) {
        if (i >= s.length()){
            System.out.println(news);
            return;
        }
        if (i + 1 < s.length() && s.substring(i, i+2).equals("pi")){
            Replace(s, i+2, news + "3.14");
        } else{
            Replace(s, i+1, news + s.charAt(i));
        }
    }
}
