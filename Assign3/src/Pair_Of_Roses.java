import java.util.Scanner;

public class Pair_Of_Roses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while(q-->0){
            int N = sc.nextInt();
            int[] arr = new int[N];
            for (int i = 0; i < N; i++) {
                arr[i] = sc.nextInt();
            }
            int target = sc.nextInt();
            targetPairSumArray(arr, target);
        }
    }

    private static void targetPairSumArray(int[] arr, int target) {
        int n = arr.length;
        int k = 0;
        int l = 0;
        int diff = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if(arr[i] + arr[j] == target){
                    if(Math.abs(arr[i]-arr[j]) < diff){
                        diff = Math.abs(arr[i]-arr[j]);
                        k = arr[i];
                        l = arr[j];
                    }
                }
            }
        }
        System.out.println("Deepak should buy roses whose prices are " + k+ " and " + l+ ".");
    }
}
