import java.util.Scanner;

public class Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N1 = sc.nextInt();
        long N2 = sc.nextInt();
        int k = 1;
        for (int i = 1; i <= N1; ) {
            int sum = 3*k+2;
            if(sum % N2 != 0){
            System.out.println(sum);
            i++;
            }
            k++;
        }
    }
}
