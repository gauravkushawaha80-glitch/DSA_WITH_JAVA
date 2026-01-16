import java.util.Scanner;
public class table {
        public static void main(String [] args)
    {
        System.out.println("ENTER A NAME");
        Scanner CD =new Scanner(System.in);
        String n =CD.nextLine();
        System.out.println("ENTER A NUMBER FOR  PRINT  HOW MANY TIMES");
        int y = CD.nextInt();
         for(int i=1 ;i<=y;i++){
       System.out.println(n);

       }  
       System.out.println("TABLE OF PRINTING TIME NUMBER");
      for(int num=1;num<=10;num++){
        int m;
        m=y*num;
        System.out.println(m);
      }

        CD.close();
    
   }
}

