import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int row = 1;
        int star = 1;
        int val = 1;
        while(row <= N){
            //star
            int col = 1;
            while(col <= star){
                if(star >= 3){
                    if(col == 1 || col == star){
                        System.out.print(val + "\t");
                        col++;
                    }
                    else{
                        System.out.print("0\t");
                        col++;
                    }
                }
                else{
                    System.out.print(val + "\t");
                    col++;
                }
            }
            star++;
            //next line in prep
            System.out.println();
            row++;
            val++;
        }
    }
}
