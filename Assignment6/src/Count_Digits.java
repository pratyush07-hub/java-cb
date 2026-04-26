import java.util.Scanner;

public class Count_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        System.out.println(Count(n, count));;
    }
    private static int Count(int n, int count) {
        if (n == 0){
            return count;
        }
        return Count(n/10, count+1);
    }
}
