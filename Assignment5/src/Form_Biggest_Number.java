import java.util.Scanner;

public class Form_Biggest_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0){
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            Biggest(arr);
        }
    }
    private static void Biggest(int[] arr) {
        int i = 1;
        String value = arr[i-1] + "";
        for (; i < arr.length; i++) {
            String k = arr[i] + "";
            if (value.concat(k).compareTo(k.concat(value)) > 0){
                value = value.concat(k);
            }
            else {
                value = k.concat(value);
            }
        }
        System.out.println(value);
    }
}
