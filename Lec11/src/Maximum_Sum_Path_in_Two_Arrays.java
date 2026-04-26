import java.util.Scanner;

public class Maximum_Sum_Path_in_Two_Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while (q-->0){
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[] arr1 = new int[n];
            int[] arr2 = new int[m];
            for (int i = 0; i < n; i++) arr1[i] = sc.nextInt();
            for (int i = 0; i < m; i++) arr2[i] = sc.nextInt();
            System.out.println(Maximum_Score(arr1, arr2));
        }
    }
    public static int Maximum_Score(int[] arr1, int[] arr2){
        int s1=0,s2=0,i=0,j=0;
        long sum = 0;
        int mod = 1000_000_007;
        while (i < arr1.length && j<arr2.length){
             if(arr1[i]<arr2[j]){
                 i++;
             }
             else if(arr1[i]>arr2[j]){
                 j++;
             }
             else{
                 // s1 to i
                 long sum1 = sum_of_array(arr1, s1, i);
                 // s2 to j
                 long sum2 = sum_of_array(arr2, s2, j);
                 sum += Math.max(sum1, sum2) + arr1[i];
                 i++;
                 j++;
                 s1 = i;
                 s2 = j;
             }
        }
        long sum1 = sum_of_array(arr1, s1, arr1.length);
        // s2 to j
        long sum2 = sum_of_array(arr2, s2, arr2.length);
        sum += Math.max(sum1, sum2);
        sum = sum % mod;
        return (int) sum;
    }
    public static long sum_of_array(int[] arr, int s, int e){
        long sum = 0;
        for (int i = s; i < e; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
