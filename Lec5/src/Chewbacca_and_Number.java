import java.util.Scanner;

public class Chewbacca_and_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long x = sc.nextLong();
        long sum = 0;
        long mul = 1;
        while(x>9){
            long rem = x % 10;
            if(rem >= 5){
                rem = 9-rem;
            }
            sum = sum + rem * mul;
            mul = mul * 10;
            x = x / 10;
        }
        if(x <= 4 || x == 9){
            sum = sum + x * mul;
        }
        else{
            sum = sum + (9-x) * mul;
        }
        System.out.println(sum);
    }
}
