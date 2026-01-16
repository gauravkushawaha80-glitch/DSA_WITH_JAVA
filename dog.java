import java.util.Scanner;
public class dog 
{ 
public static void main(String args[])
{
  System.out.println("welcome");
 Scanner tv = new Scanner(System.in);
 
   System.out.println("ENTER A NUMBER FOR TABLE");
   int n= tv.nextInt();
   for(int a=1;a<=10;a++)
    {
    System.out.println(n*a);
    }
    tv.close();
 
}
}
