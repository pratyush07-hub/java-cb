public class Transpose {
    public static void main(String[] args) {   // row to col and vice versa
        int[][] arr = {{1,2,3,4},
                        {4,2,5,1},
                        {2,6,9,8},
                        {4,2,5,1}};
        Transpose(arr);
        Display(arr);
    }
    public static void Transpose(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
    }
    private static void Display(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
