import java.util.Arrays;
import java.util.Scanner;

public class Aggresive_Cow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int ans = largest_minimum(arr, c);
        System.out.println(ans);
    }

    private static int largest_minimum(int[] arr, int noc) {
        int start = 1;
        int end = arr[arr.length-1] - arr[0];
        int ans = 0;
        while(start <= end){
            int mid = (end-start)/2 + start;
            if (isItPossible(arr,noc,mid)){
                ans = mid;
                start = mid + 1;
            }
            else{
                end = mid-1;
            }
        }
        return ans;
    }
    private static boolean isItPossible(int[] arr, int noc, int mid) {
        int cow = 1;
        int pos = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] - pos >= mid){
                pos = arr[i];
                cow++;
            }
            if (cow == noc){
                return true;
            }
        }
        return false;
    }
}
