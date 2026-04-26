public class Spiral_Viral {
    public static void main(String[] args) {
        int [][] arr = {{1,4,7,11,15},
                {2,5,8,12,19},
                {3,6,9,16,22},
                {10,13,14,17,24}};
        Print(arr);
    }
    public static void Print(int[][] arr){
        int minRow = 0, minCol = 0, maxRow = arr.length-1, maxCol = arr[0].length-1;
        while (minRow<=maxRow && minCol<=maxCol){
            for (int i = minCol; i <= maxCol; i++) {
                System.out.print(arr[minRow][i] + " ");
            }
            minRow++;
            for (int i = minRow; i <= maxRow; i++) {
                System.out.print(arr[i][maxCol] + " ");
            }
            maxCol--;
            for (int i = maxCol; i >= minCol; i--) {
                System.out.print(arr[maxRow][i] + " ");
            }
            maxRow--;
            for (int i = maxRow; i >= minRow; i--) {
                System.out.print(arr[i][minCol] + " ");
            }
            minCol++;
        }
    }
}
