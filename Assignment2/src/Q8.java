import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int i = 1;
        int inverse = 0;
        while (N>0){
            int digit = N%10;
            inverse = (int)(inverse + i*Math.pow(10,digit-1));
            N = N/10;
            i++;
        }
        System.out.println(inverse);
    }
}
