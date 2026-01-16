
import java.util.Scanner;
public class finethepowerof_n {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number: ");
        int  b=sc.nextInt();
        System.out.println("who may power do you want enter:");
        int a =sc.nextInt();
    
  
    long power1=1;

    for(int i=1;i<=a;i++){
    System.out.println(b+"  ");

    power1 = power1*b;
    }
    System.out.println("multipication is: "+power1);
    sc.close();
    return ;
  }
}
