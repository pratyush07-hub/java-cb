import java.util.Scanner;

public class Count_Element_Occurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        int i = 0;
        int count = 0;
        System.out.println(CountArray(arr, target , i, count));;
    }
    private static int CountArray(int[] arr, int target, int i, int count) {
        if (i == arr.length){
            return count;
        }
        if (arr[i] == target){
            count++;
        }
        return CountArray(arr, target, i+1, count);
    }
}
