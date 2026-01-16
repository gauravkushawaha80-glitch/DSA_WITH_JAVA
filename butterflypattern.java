public class butterflypattern {
    public static void main(String []args){
        int n= 12;
        for(int i=1;i<=n;i++){
            //FRIST PART
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //SPACE PRINT
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");

            }
            //secon half star print
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
         for(int i=n;i>=1;i--){
            //FRIST PART
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //SPACE PRINT
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");

            }
            //secon half star print
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
