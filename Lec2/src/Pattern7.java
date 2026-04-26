public class Pattern7 {
    public static void main(String[] args) {
        int row=1;
        int n=5;
        int star=1;
        int space=2*n-3;
        while(row <= n){
            int col = 1;
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            col = 1;
            if(row == n){
                col=2;
            }
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            System.out.println();
            star++;
            space-=2;
            row++;
        }
    }
}
