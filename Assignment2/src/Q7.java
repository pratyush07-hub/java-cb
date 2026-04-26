import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Min = sc.nextInt();
        int Max = sc.nextInt();
        int Step = sc.nextInt();
        int C = 0;
        for (int i = Min; i <= Max; i=i+Step) {
            C = (int)((5.0/9)*(i - 32));
            System.out.println(i+"\t"+C);
        }
    }
}
