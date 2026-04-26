public class Pattern0 {
    public static void main(String[] args) {
        int row = 1;
        int n = 5;
        while(row <= n){
            int star = n;
            int col = 1;
            while(col <= star){
                System.out.print("* ");
                col++;
            }
            System.out.println();
            row++;
        }
    }
}
