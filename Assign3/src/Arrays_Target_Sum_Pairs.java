import java.util.Arrays;
import java.util.Scanner;

public class Arrays_Target_Sum_Pairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        targetPairSumArray(arr, target);
    }

    private static void targetPairSumArray(int[] arr, int target) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if(arr[i] + arr[j] == target){
                    if(arr[i] > arr[j]){
                        System.out.println(arr[j]+ " and " + arr[i]);
                    }
                    else{
                        System.out.println(arr[i]+ " and " + arr[j]);
                    }
                }
            }
        }
    }
}
