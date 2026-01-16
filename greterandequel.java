import java.util.Scanner;
public class greterandequel {
    public static void main(String[]args){
        Scanner number = new Scanner(System.in);
        System.out.println("enter the number frist");
        int num = number.nextInt();
        System.out.println("enter the second number");
        int num2 =number.nextInt();
        if(num==num2){
            System.out.println("equel");
        }
        else if(num>num2){
                System.out.println("num is gerter then num2");

            }
            else{
                System.out.println("num2 is gerter the num");
            }
        
        number.close();
    }
}
