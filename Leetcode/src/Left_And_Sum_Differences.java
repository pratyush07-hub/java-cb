public class Left_And_Sum_Differences {
    public static void main(String[] args) {
        int[] nums = {1,7,3,6,5,6};

    }
    public static int[] Pivot(int[] nums){
        int n = nums.length;
        // Prefix
        int[] left = new int[n];
        left[0] = 0;
        for (int i = 1; i < n; i++) {
            left[i] = left[i-1] + nums[i-1];
        }
        // Suffix
        int[] right = new int[n];
        right[n-1] = 0;
        for (int i = n-2; i >= 0; i--) {
            right[i] = right[i+1] + nums[i+1];
        }
        // Calculation
        for (int i = 0; i < n; i++) {
            left[i] = Math.abs(left[i]-right[i]);
        }
        return left;
    }
}
