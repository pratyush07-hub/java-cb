public class Prefix_Sum_Exc_index {
    public static void main(String[] args) {
        int[] arr = {3, 5, 6, 2, 4, 16, 7, 8, 9};
        Prefix_Sum(arr);
//        for (int i = 0; i < left.length; i++) {
//            System.out.print(left[i] + " ");
//        }
    }
    public static void Prefix_Sum(int[] arr){
        // Prefix sum excluding Index
        int[] left = new int[arr.length];
        left[0] = 0;
        int sum = 0;
        for (int i = 1; i < arr.length; i++) {
//            sum = sum + arr[i-1];
//            left[i] = sum;
            left[i] = left[i-1] + arr[i-1];
        }
        // Suffix sum excluding Index
        int[] right = new int[arr.length];
        right[right.length-1] = 0;
        for (int i = right.length-2; i >= 0; i--) {
            right[i] = right[i+1] + arr[i+1];
        }
    }
}
