import java.util.*;
public class array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER A SIZE OF ARRAY :");
        int size = sc.nextInt();
        System.out.println("enter a element of array:");
        int number[] = new int[size];
        for(int i=0;i<size;i++){
            number[i] = sc.nextInt();
        }
        System.out.println("THESE ARE ELEMENT OF ARRAY:");
        for(int i=0;i<size;i++){
            System.out.println(number[i] + " ");
        }
        sc.close();
        
    }
}
