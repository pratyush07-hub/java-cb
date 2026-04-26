import java.util.Scanner;

public class Finding_CB_Numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        LengthSubString(s);
    }
    public static void LengthSubString(String s){
        int c = 0;
        boolean[] visited = new boolean[s.length()];
        for (int len = 1; len<s.length(); len++){
            for(int j=len; j<=s.length(); j++){
                int i = j-len;
                String str = s.substring(i,j);
                long num = Long.parseLong(str);
                if (IsCbNumber(num) && isVisited(visited, i, j-1)){
                    c++;
                    // marked i to j-1
                    for (int k = 0; k < j; k++) {
                        visited[k] = true;
                    }
                }
            }
        }
        System.out.println(c);
    }

    private static boolean isVisited(boolean[] visited, int si, int ei) {
        for (int i = si; i <= ei; i++) {
            if (visited[i] == true){
                return false;
            }
        }
        return true;
    }

    private static boolean IsCbNumber(long num) {
        if(num==0||num==1){
            return false;
        }
        int[] arr={2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        for(int i=0;i<arr.length;i++){
            if(num==arr[i]){
                return true;
            }
        }
        for(int i=0;i<arr.length;i++){
            if(num%arr[i]==0){
                return false;
            }
        }
        return true;
    }
}
