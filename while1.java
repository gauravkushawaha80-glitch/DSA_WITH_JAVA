import java.util.Scanner;
public class while1 {
    public static void main(String[]args){
        //Scanner user1=new Scanner(System.in);
       // System.out.println("press butter 3 for exit:");
         int a=0 ;
         //int b=a; //= user1.nextInt();
          Scanner user1=new Scanner(System.in);
            System.out.println("press butter 3 for start:");
             a = user1.nextInt();
        while(a==3){
           // System.out.println(a);
            //a++;
           
            for(int z=1;z<=2;z++){
                System.out.println("hello god:");
            }
             //user1.close();
            
              System.out.println("press 4 butten for exit:");
              int z = user1.nextInt();
              if(z==4){
               a=1;
               }
              else{
                //System.out.println("press any butten for exit:");
                //a = user1.nextInt();
                a=3;
              }

            //a = user1.nextInt();

        }
         user1.close();
       
    }
}
