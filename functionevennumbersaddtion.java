import java.util.Scanner;
public class functionevennumbersaddtion {
 public static int EvenNumber(int a){
    int sum = 0;
    for(int i=1;i<=a;i++){
        if(i%2==0){
      System.out.println(" ");
        }
        else{
           System.out.println(i);
            sum = sum+i;
        }
    }
    System.out.println(sum);
    return 0;
 }  
 public static void main(String[] args) {
    System.out.println("enter a number:");
 Scanner sc =new Scanner(System.in);
 int a =sc.nextInt();
EvenNumber(a);
 sc.close();

 } 
}
