public class Maximum_in_Array {
    public static void main(String[] args) {
        int[] arr = {3, 5, 6, 2, 4, 16, 7, 8, 9};
        System.out.println(Maximum(arr));
    }
    public static int Maximum(int[] arr){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                max = arr[i];
            }
//            max = Math.max(arr[i], max);
        }
        return max;
    }
}
