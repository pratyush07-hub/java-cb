import java.util.ArrayList;
import java.util.Scanner;

public class Arrays_Sum_Of_Two_Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr1 = new int[N];
        for (int i = 0; i < N; i++) {
            arr1[i] = sc.nextInt();
        }
        int M = sc.nextInt();
        int[] arr2 = new int[M];
        for (int i = 0; i < M; i++) {
            arr2[i] = sc.nextInt();
        }
        SumOfTwoArrays(arr1, arr2);
    }
    public static void SumOfTwoArrays(int[] arr1, int[] arr2){
        ArrayList<Integer> ll = new ArrayList<>();
        int carry = 0, i = arr1.length-1, j = arr2.length-1;
        while (i>=0 && j>=0){
            int sum = carry + arr1[i] + arr2[j];
            ll.add(sum % 10);
            carry = sum/10;
            i--;
            j--;
        }
        while (i >= 0){
            int sum = carry + arr1[i];
            ll.add(sum % 10);
            carry = sum/10;
            i--;
        }
        while (j >= 0){
            int sum = carry + arr2[j];
            ll.add(sum % 10);
            carry = sum/10;
            j--;
        }
        if(carry>0){
            ll.add(carry);
        }
        for (int k = ll.size()-1; k >= 0; k--) {
            System.out.print(ll.get(k) + ", ");
        }
        System.out.println("END");
    }
}
