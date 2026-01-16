import java.util.Scanner;
public class coutpostivenagetivenumvers {
    public static void main(String[] args) {
        int negative = 0, positive = 0,zero =0; 
         Scanner sc = new Scanner(System.in); 
 
   while(true){
         System.out.println("Enter a number :");
        int  a = sc.nextInt();
     
     
    if (a==0){
        break;
    }
    else if(a<1){
        negative++;
    }
    else if(a>1){
        positive++;
    }
    else{
        zero++;
    }
    }
    System.out.println("negative:"+negative);
    System.out.println("positive:"+positive);
    System.out.println("zero:"+zero);
    sc.close();
    
           
    }
}
 