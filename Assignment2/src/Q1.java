import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextInt();
        long i = 1;
        long evenSum = 0;
        long oddSum = 0;
        while(N > 0){
            long digit = N % 10;
            if(i % 2 != 0){
                oddSum = oddSum + digit;
            }
            else{
                evenSum = evenSum + digit;
            }
            N = N/10;
            i++;
        }
        System.out.println(oddSum);
        System.out.println(evenSum);
    }
}
