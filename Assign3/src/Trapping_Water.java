import java.util.*;
public class Trapping_Water {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while(q-->0){
            int N = sc.nextInt();
            int[] arr = new int[N];
            for(int i=0; i<N; i++){
                arr[i] = sc.nextInt();
            }
            System.out.println(WaterTrapping(arr));
        }
    }
    public static int WaterTrapping(int[] arr){
        int n = arr.length;
        if(n == 0) return 0;
        int sum = 0;
        // prefix
        int[] left = new int[n];
        left[0] = arr[0];
        for(int i=1; i<n; i++){
            left[i] = Math.max(left[i-1], arr[i]);
        }
        // suffix
        int[] right = new int[n];
        right[n-1] = arr[n-1];
        for(int i=n-2; i>=0; i++){
            right[i] = Math.max(right[i+1], arr[i]);
        }
        // calculation
        for(int i=0; i<n; i++){
            sum += Math.max(0,(Math.min(left[i], right[i]) - arr[i]));
        }
        return sum;
    }
}
