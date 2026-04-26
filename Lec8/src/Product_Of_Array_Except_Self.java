public class Product_Of_Array_Except_Self {
    public static void main(String[] args) {
        int[] nums = {-1,1,0,-3,3};
        int[] a = productExceptSelf(nums);
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
    public static int[] productExceptSelf(int[] nums){
        int n = nums.length;
        // Prefix
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = left[i-1] * nums[i-1];
        }
        // Suffix
        int[] right = new int[n];
        right[n-1] = 1;
        for (int i = n-2; i >= 0; i--) {
            right[i] = right[i+1] * nums[i+1];
        }
        // Calculation
        for (int i = 0; i < n; i++) {
            nums[i] = left[i]*right[i];
        }
        return nums;
    }
}
