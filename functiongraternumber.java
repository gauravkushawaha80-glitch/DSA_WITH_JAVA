import java.util.Scanner;
public class functiongraternumber {
    public static int graternumber(int a ,int b){
   if(a<b){
    System.out.println(a+"is a less then "+b);
    }
    else{
    System.out.println(b+"IS A GRATER THEN"+a);
     }
    return 0;
 }
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter a frist number:");
    int a = sc.nextInt();
    System.out.println("Eneter a second number:");
    int b = sc.nextInt();
    graternumber(a, b);
    sc.close();

 }
    
}
