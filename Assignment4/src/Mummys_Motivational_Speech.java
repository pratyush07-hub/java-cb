import java.util.Scanner;

public class Mummys_Motivational_Speech {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        Display(arr);
    }
    private static void Display(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if(j>i && arr[i][j] != 0){
                    System.out.print("false");
                    return;
                }
            }
            System.out.println();
        }
        System.out.println("true");
    }
}
