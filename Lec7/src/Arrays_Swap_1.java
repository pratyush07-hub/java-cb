public class Arrays_Swap_1 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 9, 5};
        System.out.println(arr[0] + " " + arr[1]);
        Swap(arr[0], arr[1]);
        System.out.println(arr[0] + " " + arr[1]);
    }
    public static void Swap(int a, int b){
        int t = a;
        a = b;
        b = t;
    }
}
