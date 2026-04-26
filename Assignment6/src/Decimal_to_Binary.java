import java.util.Scanner;

public class Decimal_to_Binary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n == 0){
            System.out.println(0);
        }
        else{
            DtB(n);
        }
    }
    private static void DtB(int n) {
        if (n == 0){
            return;
        }
        DtB(n/2);
        System.out.print(n%2);
    }
}
