public class Binary_Search {
    public static void main(String[] args) {
        int[] arr = {2,3,4,7,8,9,11,13,14,15,19,21};
        int target = 11;
        System.out.println(Search(arr, target));
    }

    private static int Search(int[] arr, int target) {
        int start = 0;
        int n = arr.length;
        int end = n-1;
        while (start<=end){
            int mid = (start+end)/2;
            if (arr[mid] == target){
                return mid;
            } else if (arr[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }
}
