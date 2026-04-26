import java.util.Scanner;

public class Inverse_A_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(Inverse(n));
    }
    public static int Inverse(int n){
        int sum = 0;
        int place = 1;
        while(n > 0){
            int digit = n % 10;
            sum = (int) (sum + place * Math.pow(10, digit-1));
            place++;
            n = n / 10;
        }
        return sum;
    }
}
