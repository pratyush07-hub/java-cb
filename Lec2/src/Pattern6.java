public class Pattern6 {
    public static void main(String[] args) {
        int row=1;
        int n=5;
        int star=1;
        int space=n-1;
        while(row <= n){
            int col = 1;
            while(col <= space){
                System.out.print("  ");
                col++;
            }
            col = 1;
            while(col <= star){
                if(col%2 == 0){
                    System.out.print("! ");
                }
                else{
                    System.out.print("* ");
                }
                col++;
            }
            System.out.println();
            star+=2;
            space--;
            row++;
        }
    }
}
