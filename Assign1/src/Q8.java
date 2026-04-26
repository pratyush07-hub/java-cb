import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = 1;
        int val1 = 0;
        int val2 = 1;
        while(row <= N){
            //star
            int col = 1;
            while(col <= star){
                System.out.print(val1 + "\t");
                int temp = val1;
                val1 = val1 + val2;
                val2 = temp;
                col++;
            }
            //next line in prep
            System.out.println();
            row++;
            star++;
        }
    }
}
