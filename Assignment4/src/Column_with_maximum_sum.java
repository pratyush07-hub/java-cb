import java.util.Scanner;

public class Column_with_maximum_sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        Display(arr);
    }
    private static void Display(int[][] arr) {
        int maxSum = Integer.MIN_VALUE;
        int k = 0;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[0].length; j++) {
                sum += arr[j][i];
            }
            if(sum>maxSum){
                maxSum = sum;
                k = i+1;
            }
        }
        System.out.println(k + " " + maxSum);
    }
}
