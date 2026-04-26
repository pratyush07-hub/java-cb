import java.util.Scanner;

public class Mazepath_D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        System.out.println("\n" + Mazepatcr(N-1, 0, 0, ""));
    }
    private static int Mazepatcr(int n, int cr, int cc, String ans) {
        if (cr == n && cc == n){
            System.out.print(ans + " ");
            return 1;
        }
        if (cr > n || cc > n){
            return 0;
        }
        int x = Mazepatcr(n, cr+1, cc, ans + "V");
        int y = Mazepatcr(n, cr, cc+1, ans + "H");
        int z = 0;
        if (cc == cr || cc + cr == n){
            z = Mazepatcr(n, cr+1, cc+1, ans + "D");
        }
        return x+y+z;
    }
}
