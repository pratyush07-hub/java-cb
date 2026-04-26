import java.util.Scanner;

public class Arrays_Target_Sum_Triplets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        SortArray(arr);
        targetTripletSumArray(arr, target);
    }

    private static void targetTripletSumArray(int[] arr, int target) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int start = i+1;
            int end = n-1;
            while (start<end){
                if(arr[i] + arr[start] + arr[end] == target){
                    System.out.println(arr[i] + ", "+ arr[start] + " and "+ arr[end]);
                    start++;
                    end--;
                }else if(arr[i] + arr[start] + arr[end] < target){
                    start++;
                } else{
                    end--;
                }
            }
        }
    }

    private static void SortArray(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int smallest = i;
            for (int j = i+1; j < n; j++) {
                if(arr[smallest] > arr[j]){
                    smallest = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;
        }
    }
}


