import java.util.Scanner;

public class Boardpath {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        System.out.println("\n" + Board(N, 0, "", M));
    }
    private static int Board(int n, int i, String s, int m) {
        if (i == n){
            System.out.print(s + " ");
            return 1;
        }
        if (i > n){
            return 0;
        }
        int x = 0;
        for (int dice = 1; dice <= m; dice++) {
            x = x + Board(n, i+dice, s + dice, m);
        }
        return x;
    }
}
