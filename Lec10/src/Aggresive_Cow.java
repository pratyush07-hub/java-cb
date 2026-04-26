import java.util.Arrays;
import java.util.Scanner;

public class Aggresive_Cow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nos = sc.nextInt(); //number of stalls
        int noc = sc.nextInt(); //number of cows
        int[] stall = new int[nos];
        for (int i = 0; i < stall.length; i++) {
            stall[i] = sc.nextInt();
        }
        Arrays.sort(stall);
        System.out.println(largest_minimum(stall, noc));
    }
    public static int largest_minimum(int[] stall, int noc){
        int start = 1;
        int end = stall[stall.length-1]-stall[0];
        int ans = 0;
        while (start <= end){
            int mid = end-start/2 + start;
            if(isItPossible(stall, noc, mid)){
                ans = mid;
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return ans;
    }

    private static boolean isItPossible(int[] stall, int noc, int mid) {
        int cow = 1;
        int pos = stall[0];
        for (int i = 1; i < stall.length; i++) {
            if (stall[i] - pos >= mid){
                cow++;
                pos = stall[i];
            }
            if (cow == noc){
                return true;
            }
        }
        return false;
    }
}
