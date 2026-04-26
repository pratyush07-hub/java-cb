//public class First_Bad_Version {
//    public static void main(String[] args) {
//        int n = 100;
//        System.out.println(Search(n));
//    }
//
//    private static int Search(int n) {
//        int start = 1;
//        int end = n-1;
//        int ans = 0;
//        while (start<=end){
//            int mid = (start+end)/2;
//            if (isBadVErsion(mid)){
//                ans = mid;
//                end = mid - 1;
//            } else {
//                start = mid + 1;
//            }
//        }
//        return ans;
//    }
//}
