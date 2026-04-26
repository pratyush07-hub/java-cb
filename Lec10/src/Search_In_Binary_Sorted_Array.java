public class Search_In_Binary_Sorted_Array {
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,0,1,2};
        int item = 0;
        System.out.println(Search(arr, item));
    }
    public static int Search(int[] arr, int item){
        int start = 0;
        int end =  arr.length -1;
        while (start <= end) {
            int mid = end-start / 2 + start;
            if (arr[start] <= arr[mid]) {
                if (arr[start] <= item && arr[mid] > item) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
            else{
                if (arr[mid] < item && arr[end] >= item) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
            if (arr[mid] == item){
                return mid;
            }
        }
        return -1;
    }
}
