import java.util.Scanner;
public class evenandodd {
    public static void main(String [] args)
    {
        Scanner GYM= new Scanner(System.in);
        System.out.println("enter a number:");
         int name = GYM.nextInt();
        if(name%2==0){
            System.out.println("it is even number:");
        }
        else{
            System.out.println("it is odd number:");
        }

        GYM.close();

    }
    
}
