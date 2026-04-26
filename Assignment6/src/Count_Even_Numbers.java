import java.util.Scanner;

public class Count_Even_Numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int count = 0;
        int i = 0;
        System.out.println(CountEven(count, arr, i));;
    }
    private static int CountEven(int count, int[] arr, int i) {
        if (i == arr.length){
            return count;
        }
        if (arr[i] % 2 == 0){
            count++;
        }
        return CountEven(count, arr, i+1);
    }
}
