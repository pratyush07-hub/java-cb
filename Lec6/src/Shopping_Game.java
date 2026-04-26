import java.util.Scanner;

public class Shopping_Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0){
            int M = sc.nextInt();
            int N = sc.nextInt();
            Game(M,N);
            t--;
        }
    }
    public static void Game(int M, int N){
        int a=0, h=0;
        int phone = 1;
        while (true){
            a += phone;
            if (a>M){
                System.out.println("Harshit");
                break;
            }
            phone++;
            h +=phone;
            if (h>N){
                System.out.println("Aayush");
                break;
            }
            phone++;
        }
    }
}
