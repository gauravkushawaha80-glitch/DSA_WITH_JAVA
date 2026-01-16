import java.util.Scanner;
public class functionsum {
    public static  int TwoNumber(int num1,int num2){
        int sum = num1+num2;
        return sum;


    }
    public static void main(String[] args) {
        System.out.println("enter a number:");
        Scanner sc=new Scanner(System.in);
        int num1 = sc.nextInt();
        System.out.println("ENTER A SECOND NUMBER:");
        int num2 = sc.nextInt();
        int sum = TwoNumber(num1, num2);
        System.out.println(sum);
        sc.close();
    }

}
