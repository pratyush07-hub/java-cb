public class Wave_Print {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3,4},{4,2,5,1},{2,6,9,8}};
        Wave(arr);
    }
    private static void Wave(int[][] arr) {
        for (int col = 0; col < arr[0].length; col++) {
            if(col % 2 == 0){
                for (int row = 0; row < arr.length; row++) {
                    System.out.print(arr[row][col] + " ");
                }
            } else{
                for (int row = arr.length-1; row >= 0; row--) {
                    System.out.print(arr[row][col] + " ");
                }
            }
        }
    }
}
