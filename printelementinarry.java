import java.util.Scanner;
public class printelementinarry {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a lenght of ARRY:");
        int size =sc.nextInt();
        int number[]=new int[size];
        for(int i=0;i<size;i++){
            System.out.println("enter a ARRY"+ " "+i+" "+ "ELEMENT:");
            number[i] =sc.nextInt();       
         }
         System.out.println("thises are all element of arry: ");
         for(int i=0;i<number.length;i++){
            System.out.println(number[i]+" ");
         }
         sc.close();
    }
}
