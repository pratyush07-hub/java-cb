public class Search_a_2D_Matrix_II {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3,4},
                {4,2,5,1},
                {2,6,9,8},
                {4,2,5,1}};
    }
    public static boolean Search(int[][] arr, int target){
        int row =0,col=arr[0].length-1;
        while (row<arr.length && col >=0){
            if(arr[row][col] == target){
                return true;
            } else if(arr[row][col] > target){
                col--;
            } else{
                row++;
            }
        }
        return false;
    }
}
