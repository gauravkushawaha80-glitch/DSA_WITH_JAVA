import java.util.Scanner;
public class switch1{
public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("enter a name:");
      int var2 = var1.nextInt();
      switch (var2) {
         case 1:
            System.out.println("hello my friend:");
            break;
         default:
            System.out.println("invalid buttion");
      }

      var1.close();
   }
}

