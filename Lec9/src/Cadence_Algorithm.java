public class Cadence_Algorithm {
    public static void main(String[] args) {
        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(Maximum(arr));
    }
    // only 0th index
    public static int Maximum(int[] arr){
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
