public class Pattern2 {
    public static void main(String[] args) {
        int row=1;
        int n=5;
        int star = n;
        while(row<=n){
            int col = 1;
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            System.out.println();
            star--;
            row++;
        }
    }
}
