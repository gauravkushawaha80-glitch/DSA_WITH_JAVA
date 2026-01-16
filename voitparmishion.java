import java.util.Scanner;
public class voitparmishion {
    public static int eligivalforvoiton(int age){
        if(age>18){
            System.out.println(" this persion is eligible for voting");
        }
        else{
            System.out.println("this persion is not eligible for voting");
        }
        return 0;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a age:");
        int age = sc.nextInt();
        eligivalforvoiton(age);
        sc.close();
    }
}
