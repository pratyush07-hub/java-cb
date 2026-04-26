import java.util.Arrays;

public class Murthal_Paratha {
    public static void main(String[] args) {
        int paratha = 10;
        int[] rank = {1, 2, 3, 4};
        minimum_time(rank, paratha);
    }
    public static int minimum_time(int[] rank, int paratha){
        int low = 0;
        int max = Arrays.stream(rank).max().getAsInt();
        int high = max* (paratha * (paratha + 1)/2);
        int ans = 0;
        while(low <= high){
            int mid = (low+high)/2;
            if(isItPossible(rank, paratha,mid)){
                ans = mid;
                high = mid -1;
            } else{
                low = mid + 1;
            }
        }
        return ans;
    }

    private static boolean isItPossible(int[] rank, int paratha, int mid) {
        int count = 0;
        for (int i = 0; i < rank.length; i++) {
            count += Number_of_Paratha(rank[i], mid);
            if(count >= paratha){
                return true;
            }
        }
        return false;
    }

    public static int Number_of_Paratha(int rank, int time){
        int tt = 0;
        int p = 1;
        while (tt+p*rank <= time){
            tt += p * rank;
            p++;
        }
        return p-1;
    }
}
