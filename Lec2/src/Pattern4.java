public class Pattern4 {
    public static void main(String[] args) {
        int row = 1;
        int n = 5;
        int star = n;
        int space = 0;
        while(row <= n){
            int col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            col = 1;
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            System.out.println();
            star--;
            space-=2;
            row++;
        }
    }
}
