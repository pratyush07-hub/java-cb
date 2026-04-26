import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();
        long reverse = 0;
        while (N>0){
            long digit = N % 10;
            reverse = reverse*10 + digit;
            N = N/10;
        }
        System.out.println(reverse);
    }
}
