public class Prefix_Suffix_Inc_Index {
    public static void main(String[] args) {
        int[] arr = {3, 5, 6, 2, 4, 16, 7, 8, 9};
        Prefix_Sum(arr);
//        for (int i = 0; i < left.length; i++) {
//            System.out.print(left[i] + " ");
//        }
    }
    public static void Prefix_Sum(int[] arr){
        // Prefix sum including Index
        int[] left = new int[arr.length];
        left[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            left[i] = left[i-1] + arr[i];
        }
        // Suffix sum including Index
        int[] right = new int[arr.length];
        right[right.length-1] = arr[arr.length-1];
        for (int i = right.length-2; i >= 0; i--) {
            right[i] = right[i+1] + arr[i];
        }
    }
}
