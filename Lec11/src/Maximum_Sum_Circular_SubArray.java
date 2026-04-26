public class Maximum_Sum_Circular_SubArray {
    public static void main(String[] args) {
        int[] nums = {5, -3, 5};
        System.out.println(Circular_Subarray(nums));
    }
    public static int Circular_Subarray(int[] nums){
        int linear_sum = MaximumSumLinear(nums);
        int total_Sum = 0;
        for (int i = 0; i < nums.length; i++) {
            total_Sum += nums[i];
            nums[i] = -1*nums[i];
        }
        int middle_Sum = MaximumSumLinear(nums);
        int circular_sum = total_Sum + middle_Sum;
        if(circular_sum == 0){
            return linear_sum;
        }
        return Math.max(linear_sum, circular_sum);
    }
    public static int MaximumSumLinear(int[] arr){ // Kadanes Algorithm
        int ans = Integer.MIN_VALUE;
        int sum = 0;
        for (int j = 0; j < arr.length; j++) {
            sum = sum + arr[j];
            ans = Math.max(ans, sum);
            if(sum < 0){
                sum = 0;
            }
        }
        return ans;
    }
}
