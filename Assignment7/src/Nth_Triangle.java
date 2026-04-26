import java.util.Scanner;

public class Nth_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Triangle(N, 0, 1);
    }
    private static void Triangle(int n, int sum, int i) {
        if (i > n){
            System.out.println(sum);
            return;
        }
        Triangle(n, sum+i, i+1);
    }
}
